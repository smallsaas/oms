package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.PlanStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.*;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDAdvertingPlanServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
import com.jfeat.am.module.cinema.util.IdNumberUtil;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("AdvertingPlanOverModelService")
public class AdvertingPlanOverModelServiceImpl extends CRUDAdvertingPlanServiceImpl implements AdvertingPlanOverModelService {

    @Resource
    PlanningOrderOverModelService orderService;

    @Resource
    AdvertiserQueryService advertiserQueryService;

    @Resource
    PlanMaterialService planMaterialService;

    @Resource
    CinemaQueryService cinemaQueryService;

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    BillingStrategyService billingStrategyService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO) {
        Integer affect = 0;
        // TODO 获取当前广告主
        Advertiser advertiser = advertiserQueryService.getByOrgId(/*JWTKit.getOrgId()*/1L);
        Long advertiserId = advertiser.getId();
        // 拷贝
        AdvertingPlan advertingPlan = BeanUtil.copyProperties(advertisingPlanDTO, AdvertingPlan.class);
        // TODO 计划编号
        advertingPlan.setPlanNumber(IdNumberUtil.generateIdNumber());
        advertingPlan.setAdvertiserId(advertiserId);
        advertingPlan.setAssistantId(advertiser.getAssistantId());
        advertingPlan.setOrgId(advertiser.getOrgId());
        affect += createMaster(advertingPlan);

        // 计划和素材的关联
        Long planId = advertingPlan.getId();
        List<Long> materialIds = advertisingPlanDTO.getMaterialIds();
        List<PlanMaterial> planMaterials = materialIds.stream()
                .map(id -> PlanMaterial.builder().planId(planId).materialId(id).build())
                .collect(Collectors.toList());
        planMaterialService.bulkAppendMasterList(planMaterials);

        return affect;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createOrderByPlanId(Long id) {
        Integer affect = 0;
        AdvertingPlan advertingPlan = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));
        // 构建订单下子订单
        List<OrderTask> orderTaskList = createOrderTask(advertingPlan);

        // 创建订单
        PlanningOrder order = new PlanningOrder();
        // TODO 订单编号
        order.setOrderNumber(IdNumberUtil.generateIdNumber());
        order.setPlanId(advertingPlan.getId());
        order.setFee(advertingPlan.getBudget());
        order.setAdvertiserId(advertingPlan.getAdvertiserId());
        order.setAssistantId(advertingPlan.getAssistantId());
        order.setStatus(OrderStatusEnum.EXECUTING.getValue());
        order.setReleaseStartTime(advertingPlan.getReleaseStartTime());
        order.setReleaseEndTime(advertingPlan.getReleaseEndTime());
        orderService.createMaster(order);

        // 更新广告计划状态为已下单
        advertingPlan.setStatus(PlanStatusEnum.ORDER_PLACED.getValue());
        updateMaster(advertingPlan);

        // 创建子订单
        orderTaskList.forEach(v -> v.setPlanningOrderId(order.getId()));
        affect += orderTaskService.bulkAppendMasterList(orderTaskList);
        return affect;
    }

    @Override
    public Boolean advertisingPlanApprove(Long id) {
        LocalDateTime now = LocalDateTime.now();
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.REVIEW_APPROVED.getValue())
                .set(AdvertingPlan::getApplyTime, now)
                .eq(AdvertingPlan::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean advertisingPlanReject(Long id, String reason) {
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.ABOLISHED.getValue())
                .set(AdvertingPlan::getReason, reason)
                .eq(AdvertingPlan::getId, id);
        // TODO 记录日志
        return  getMasterMapper().update(null, luw) > 0;
    }


    private List<OrderTask> createOrderTask(AdvertingPlan advertingPlan) {
        Long planId = advertingPlan.getId();
        // 获取广告计划下影院
        List<Cinema> cinemas = Optional.ofNullable(cinemaQueryService.listCinemaByPlanId(planId))
                .orElseThrow(() -> new RuntimeException("广告计划下影院不能为空！"));
        // TODO 广告投放类型
        String releaseType = advertingPlan.getReleaseType();
        String timeSlot = advertingPlan.getTimeSlot();
        // 获取计费策略
        // releaseType, timeSlot, officeBox, cityLevel
        // 预算 = 单价 * 场次 * 天数 * 影厅数

        List<OrderTask> orderTaskList = new ArrayList<>();
        for (Cinema cinema : cinemas) {
            OrderTask orderTask = new OrderTask();
            // TODO 子订单编号
            orderTask.setTaskNumber(IdNumberUtil.generateIdNumber());
            // TODO 子订单预算
            orderTask.setBudget(null);
            orderTask.setCinemaId(cinema.getId());
            orderTask.setStatus(OrderTaskStatusEnum.TO_BE_CONFIRM.getValue());
            orderTaskList.add(orderTask);
        }
        return orderTaskList;
    }

}
