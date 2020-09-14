package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.PlanStatusEnum;
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanCinemaDao;
import com.jfeat.am.module.cinema.services.domain.service.*;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDAdvertingPlanServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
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
    AdvertiserService advertiserService;

    @Resource
    PlanMaterialService planMaterialService;

    @Resource
    QueryPlanCinemaDao queryPlanCinemaDao;

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    OrderTaskScheduleService orderTaskScheduleService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO) {
        Integer affect = 0;
        // TODO 获取当前广告主
        Long advertiserId = 1L;
        Advertiser advertiser = Optional.ofNullable(advertiserService.retrieveMaster(advertiserId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 拷贝
        AdvertingPlan advertingPlan = BeanUtil.copyProperties(advertisingPlanDTO, AdvertingPlan.class);
        // TODO 计划编号
        advertingPlan.setPlanNumber(null);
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
        // 创建订单
        PlanningOrder order = new PlanningOrder();
        order.setPlanId(advertingPlan.getId());
        order.setFee(advertingPlan.getBudget());
        order.setAdvertiserId(advertingPlan.getAdvertiserId());
        order.setAssistantId(advertingPlan.getAssistantId());
        order.setStatus(OrderStatusEnum.EXECUTING.getValue());
        order.setReleaseStartTime(advertingPlan.getReleaseStartTime());
        order.setReleaseEndTime(advertingPlan.getReleaseEndTime());
        orderService.createMaster(order);


        // 获取广告计划下影院
        List<Cinema> cinemas = queryPlanCinemaDao.queryCinemaByPlanId(id);
        if (cinemas == null) {
            throw new RuntimeException("广告计划下影院不能为空！");
        }
        // TODO 获取广告计划下选择影片排期
        List<Long> filmScheduleIdList = null;
        // 广告时长
        Integer duration = advertingPlan.getDuration();
        // 创建子订单
        for (Cinema cinema : cinemas) {
            OrderTask orderTask = new OrderTask();
            orderTask.setPlanningOrderId(order.getId());
            orderTask.setCinemaId(cinema.getId());
            orderTask.setStatus(OrderTaskStatusEnum.TO_BE_CONFIRM.getValue());
            orderTaskService.createMaster(orderTask);
            // TODO 保存子订单下影片排期
            List<OrderTaskSchedule> orderTaskSchedules = null;
            orderTaskScheduleService.bulkAppendMasterList(orderTaskSchedules);
        }

        return 1;
    }

    @Override
    public Boolean advertisingPlanAuditPass(Long id) {
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.AUDIT_PASS.getValue())
                .eq(AdvertingPlan::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean advertisingPlanAuditReject(Long id, String reason) {
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.ABOLISHED.getValue())
                .set(AdvertingPlan::getReason, reason)
                .eq(AdvertingPlan::getId, id);
        // TODO 记录日志
        return  getMasterMapper().update(null, luw) > 0;
    }

    private List<OrderTaskSchedule> createTaskSchedule(Long orderTaskId, List<FilmSchedule> filmSchedules) {
        return null;
    }
}
