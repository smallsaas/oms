package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.core.jwt.JWTKit;
import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.PlanStatusEnum;
import com.jfeat.am.module.cinema.services.biz.exception.CalculateBudgetException;
import com.jfeat.am.module.cinema.services.biz.vo.PlanCountVO;
import com.jfeat.am.module.cinema.services.domain.dao.QueryAdvertingPlanDao;
import com.jfeat.am.module.cinema.services.domain.service.*;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDAdvertingPlanOverModelServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanCinemaMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanningOrderMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
import com.jfeat.am.module.cinema.util.IdNumberUtil;
import com.jfeat.am.module.cinema.util.SmsBizUtil;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Slf4j
@Service("AdvertingPlanOverModelService")
public class AdvertingPlanOverModelServiceImpl extends CRUDAdvertingPlanOverModelServiceImpl implements AdvertingPlanOverModelService {

    @Resource
    QueryAdvertingPlanDao queryAdvertingPlanDao;

    @Resource
    PlanningOrderOverModelService orderService;

    @Resource
    PlanningOrderMapper orderMapper;

    @Resource
    AdvertiserQueryService advertiserQueryService;

    @Resource
    OrderTaskQueryService orderTaskQueryService;

    @Resource
    PlanCinemaService planCinemaService;

    @Resource
    CinemaQueryService cinemaQueryService;

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    BillingStrategyService billingStrategyService;

    @Resource
    PlanOperateLogService planOperateLogService;

    @Resource
    OrderOperateLogService orderOperateLogService;

    @Resource
    TaskOperateLogService taskOperateLogService;

    @Resource
    PlanCinemaMapper planCinemaMapper;

    @Resource
    AssistantQueryService assistantQueryService;


    @Resource
    PlanMaterialService planMaterialService;

    @Resource
    PlanMaterialMapper planMaterialMapper;

    @Resource
    AdvertingMaterialService materialService;



    @Override
    public PlanCountVO getPlanCounts() {
        return queryAdvertingPlanDao.queryPlanCountVO();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO) {
        Integer affect = 0;
        LocalDateTime now = LocalDateTime.now();
        // 获取当前广告主
        Advertiser advertiser = Optional.ofNullable(advertiserQueryService.getByOrgId(JWTKit.getTenantOrgId()))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告主信息异常!"));
        Long advertiserId = advertiser.getId();
        Long assistantId = advertiser.getAssistantId();
        // 创建广告计划
        AdvertingPlan plan = createAdvertingPlanByAdvertiserId(advertiserId, advertisingPlanDTO);
        Long planId = plan.getId();

        // 状态转换日志
        String note = planOperateLogService.getCreateNote(now);
        PlanOperateLog operateLog = new PlanOperateLog(planId, advertiserId,
                PlanStatusEnum.TO_BE_REVIEWED.getValue(), note);
        planOperateLogService.createMaster(operateLog);
        // 发送短信
        AssistantUser assistant = assistantQueryService.getById(assistantId);
        SmsBizUtil.createPlanSendSms(assistant.getPhone(), advertiser.getCompanyName(), plan.getPlanNumber());
        return affect;
    }

    @Override
    public Boolean assistantCreateAdvertingPlan(Long advertiserId, AdvertisingPlanDTO advertisingPlanDTO) {
        LocalDateTime now = LocalDateTime.now();
        AdvertingPlan plan = createAdvertingPlanByAdvertiserId(advertiserId, advertisingPlanDTO);
        Long planId = plan.getId();
        // 记录日志
        String note = planOperateLogService.getCreateNote(now);
        PlanOperateLog log = new PlanOperateLog(planId, advertiserId,
                PlanStatusEnum.TO_BE_REVIEWED.getValue(), note);
        planOperateLogService.createMaster(log);
        // 发送短信
        // 获取广告主
        Advertiser advertiser = Optional.ofNullable(advertiserQueryService.getById(advertiserId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告主信息异常!"));
        Long assistantId = advertiser.getAssistantId();
        AssistantUser assistant = assistantQueryService.getById(assistantId);
        SmsBizUtil.createPlanSendSms(assistant.getPhone(), advertiser.getCompanyName(), plan.getPlanNumber());
        return true;
    }

    @Override
    public AdvertingPlan createAdvertingPlanByAdvertiserId(Long advertiserId, AdvertisingPlanDTO advertisingPlanDTO) {
        Advertiser advertiser = Optional.ofNullable(advertiserQueryService.getById(advertiserId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告主信息异常！"));
        AdvertingPlan advertingPlan = new AdvertingPlan();
        BeanUtils.copyProperties(advertisingPlanDTO, advertingPlan);
        // TODO 计划编号
        advertingPlan.setPlanNumber(IdNumberUtil.generateIdNumber());
        advertingPlan.setAdvertiserId(advertiserId);
        advertingPlan.setAssistantId(advertiser.getAssistantId());
        advertingPlan.setOrgId(advertiser.getOrgId());
        advertingPlan.setStatus(PlanStatusEnum.TO_BE_REVIEWED.getValue());
        getMasterMapper().insert(advertingPlan);
        Long planId = advertingPlan.getId();

        // 计划和影院的关联
        List<Long> cinemaIds = advertisingPlanDTO.getCinemaIds();
        List<PlanCinema> planCinemas = cinemaIds.stream()
                .map(id -> new PlanCinema(planId, id)).collect(Collectors.toList());
        planCinemaService.bulkAppendMasterList(planCinemas);

        // 计划和素材的关联
        List<Long> materialIds = advertisingPlanDTO.getMaterialIds();
        if (!CollectionUtil.isEmpty(materialIds)) {
            List<PlanMaterial> planMaterials = materialIds.stream()
                    .map(id -> new PlanMaterial(planId, id)).collect(Collectors.toList());
            planMaterialService.bulkAppendMasterList(planMaterials);
        }

        return advertingPlan;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer updateAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO,Long planId) {
        Integer affect = 0;

        AdvertingPlan plan = new AdvertingPlan();
        plan.setId(planId);
        BeanUtil.copyProperties(advertisingPlanDTO, plan);
        if (getMasterMapper().updateById(plan) == 0) {
            throw new BusinessException(BusinessCode.CodeBase,"更新广告计划异常！");
        }
//        Long planId = advertingPlan.getId();

        //删除计划关联的影院
        LambdaQueryWrapper<PlanCinema> queryPlanCinema = Wrappers.<PlanCinema>lambdaQuery()
                .eq(PlanCinema::getPlanId,planId);
         planCinemaMapper.delete(queryPlanCinema);

        // 计划和影院的关联
        // 计划和影院的关联
        List<PlanCinema> planCinemas = Optional.ofNullable(advertisingPlanDTO.getCinemaIds())
                .stream().flatMap(Collection::stream)
                .map(id -> new PlanCinema(planId, id)).collect(Collectors.toList());
        planCinemaService.bulkAppendMasterList(planCinemas);

        //删除计划关联的素材
        LambdaQueryWrapper<PlanMaterial> queryPlanMaterial = Wrappers.<PlanMaterial>lambdaQuery()
                .eq(PlanMaterial::getPlanId,planId);
        planMaterialMapper.delete(queryPlanMaterial);

        List<Long> materialIds = advertisingPlanDTO.getMaterialIds();
        if(materialIds!=null) {
            List<PlanMaterial> planMaterials = materialIds.stream()
                    .map(id -> new PlanMaterial(planId, id))
                    .collect(Collectors.toList());
            planMaterialService.bulkAppendMasterList(planMaterials);
        }

        return affect;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createOrderByPlanId(Long id) {
        Integer affect = 0;
        LocalDateTime now = LocalDateTime.now();
        AdvertingPlan advertingPlan = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));
        // 构建订单下子订单
        List<OrderTask> orderTaskList = createOrderTask(advertingPlan);

        Supplier<BigDecimal> budgetElse = () -> {
            // TODO 计算总预算异常则设为0
            log.error("计算总预算异常！ planId: {}", id);
            return new BigDecimal(0);
        };
        // 计算总预算
        BigDecimal totalBudget = orderTaskList.stream()
                .map(OrderTask::getBudget).reduce(BigDecimal::add)
                .orElseGet(budgetElse);

        // 如果订单已经存在，抛异常
        if(orderService.getByPlanId(id) != null){
            throw new BusinessException(BusinessCode.CodeBase, "订单已存在！");
        }

        // 创建订单
        PlanningOrder order = new PlanningOrder();
        // TODO 订单编号
        order.setOrderNumber(IdNumberUtil.generateIdNumber());
        order.setPlanId(advertingPlan.getId());
        order.setOrgId(advertingPlan.getOrgId());
        order.setFee(totalBudget);
        order.setAdvertiserId(advertingPlan.getAdvertiserId());
        order.setAssistantId(advertingPlan.getAssistantId());
        // TODO 根据时间控制状态
        order.setStatus(OrderStatusEnum.EXECUTING.getValue());
        /* order.setOrderNumber(OrderStatusEnum.TO_BE_VERIFY.getValue()); */
        order.setReleaseStartTime(advertingPlan.getReleaseStartTime());
        order.setReleaseEndTime(advertingPlan.getReleaseEndTime());
        orderMapper.insert(order);

        // 记录订单状态日志
        String orderNote = orderOperateLogService.getCreateOperateNote(now);
        OrderOperateLog orderLog = new OrderOperateLog(order.getId(), advertingPlan.getAssistantId(),
                OrderStatusEnum.EXECUTING.getValue(), orderNote);
        orderOperateLogService.createMaster(orderLog);

        // 更新广告计划状态为已下单
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.ORDER_PLACED.getValue())
                .eq(AdvertingPlan::getStatus, PlanStatusEnum.REVIEW_APPROVED.getValue())
                .eq(AdvertingPlan::getId, id);
        if (getMasterMapper().update(null, luw) == 0) {
            throw new BusinessException(BusinessCode.CodeBase, "广告计划创建订单异常！");
        }

        // 记录计划状态操作日志
        String note = planOperateLogService.getOrderNote(now);
        PlanOperateLog planLog = new PlanOperateLog(id, advertingPlan.getAdvertiserId(),
                PlanStatusEnum.ORDER_PLACED.getValue(), note);
        planOperateLogService.createMaster(planLog);

        // 创建子订单
        orderTaskList.forEach(v -> v.setPlanningOrderId(order.getId()));
        affect += orderTaskQueryService.saveBatch(orderTaskList) ? 1 :0;

        // 发送短信给商务人员
        orderTaskList.forEach(task -> {
            try {
                orderTaskCreateSendSms(task);
            } catch (Exception e) {
                log.error("发送子订单创建计划短信错误！taskId : {}", task.getId());
                e.printStackTrace();
            }
        });

        // 记录子订单状态日志
        String taskNote = taskOperateLogService.getCreateOperateNote(now);
        Function<OrderTask, TaskOperateLog> taskLogMap = t -> new TaskOperateLog(t.getId(), null,
                OrderTaskStatusEnum.TO_BE_DELIVER.getValue(), taskNote);
        List<TaskOperateLog> taskLogList = orderTaskList.stream()
                .map(taskLogMap).collect(Collectors.toList());
        taskOperateLogService.bulkAppendMasterList(taskLogList);

        return affect;
    }

    private Boolean orderTaskCreateSendSms(OrderTask orderTask) {
        Long cinemaId = orderTask.getCinemaId();
        Long advertiserId = orderTask.getAdvertiserId();
        Advertiser advertiser = Optional.ofNullable(advertiserQueryService.getById(advertiserId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告主信息异常！"));
        Cinema cinema = Optional.ofNullable(cinemaQueryService.getById(cinemaId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取影院信息异常！"));
        Long assistantId = cinema.getAssistantId();
        AssistantUser assistant = Optional.ofNullable(assistantQueryService.getById(assistantId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取商务人员信息异常！"));
        return SmsBizUtil.createTaskSendSms(assistant.getPhone(), advertiser.getCompanyName(), orderTask.getTaskNumber());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean advertisingPlanApprove(Long id) {
        LocalDateTime now = LocalDateTime.now();
        AdvertingPlan advertingPlan = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "无法获取广告计划！"));

        // 提示未提交素材
        if (CollectionUtil.isEmpty(materialService.queryMaterialByPlanId(id))) {
            log.error("广告计划素材不能为空！ planId", id);
            throw new BusinessException(BusinessCode.CodeBase, "广告计划素材不能为空!");
        }

        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.REVIEW_APPROVED.getValue())
                .set(AdvertingPlan::getApplyTime, now)
                .eq(AdvertingPlan::getId, id);
        if(getMasterMapper().update(null, luw) == 0) {
            throw new BusinessException(BusinessCode.CodeBase,"审核通过异常！");
        }

        // 记录计划状态操作日志
        String note = planOperateLogService.getReviewPassNote(now);
        PlanOperateLog log = new PlanOperateLog(id, advertingPlan.getAssistantId(),
                PlanStatusEnum.REVIEW_APPROVED.getValue(), note);
        planOperateLogService.createMaster(log);
        return true;
    }

    @Override
    public Boolean advertisingPlanReject(Long id, String reason) {
        LocalDateTime now = LocalDateTime.now();
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.REVIEW_REJECTED.getValue())
                .set(AdvertingPlan::getReason, reason)
                .eq(AdvertingPlan::getId, id);
        if (getMasterMapper().update(null, luw) != 1) {
            throw new BusinessException(BusinessCode.CodeBase, "审核计划异常！");
        }
        // 记录日志
        String note = planOperateLogService.getReviewRejectNote(now, reason);
        PlanOperateLog log = new PlanOperateLog(id, null,
                PlanStatusEnum.REVIEW_REJECTED.getValue(), note);
        planOperateLogService.createMaster(log);
        return true;
    }

    @Override
    public Boolean advertingPlanClose(Long id) {
        LocalDateTime now = LocalDateTime.now();
        LambdaUpdateWrapper<AdvertingPlan> luw = Wrappers.<AdvertingPlan>lambdaUpdate()
                .set(AdvertingPlan::getStatus, PlanStatusEnum.ABOLISHED.getValue())
                .eq(AdvertingPlan::getId, id);
        if (getMasterMapper().update(null, luw) == 0) {
            throw new BusinessException(BusinessCode.CodeBase, "关闭计划异常！");
        }

        // 记录日志
        String note = planOperateLogService.getCloseNote(now);
        PlanOperateLog log = new PlanOperateLog(id, null,
                PlanStatusEnum.ABOLISHED.getValue(), note);
        planOperateLogService.createMaster(log);

        return true;
    }

    @Override
    public Boolean advertingPlanReReview(Long id, AdvertisingPlanDTO advertisingPlanDTO) {

        LocalDateTime now = LocalDateTime.now();
        AdvertingPlan oldPlan = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告计划异常！"));

        // 提示未提交素材
//        if (CollectionUtil.isEmpty(materialService.queryMaterialByPlanId(id))) {
//            log.error("广告计划素材不能为空！ planId", id);
//            throw new BusinessException(BusinessCode.CodeBase, "广告计划素材不能为空!");
//        }

        // 更新计划，并将状态设置后待审核
        AdvertingPlan plan = BeanUtil.copyProperties(advertisingPlanDTO, AdvertingPlan.class);
        plan.setId(id);
        plan.setStatus(PlanStatusEnum.TO_BE_REVIEWED.getValue());
        if (getMasterMapper().updateById(plan) == 0) {
            throw new BusinessException(BusinessCode.CodeBase, "审核广告计划异常！");
        }

        // 删除旧的计划和影院关联
        LambdaQueryWrapper<PlanCinema> lqw = Wrappers.<PlanCinema>lambdaQuery()
                .eq(PlanCinema::getPlanId, id);
        planCinemaMapper.delete(lqw);

        // 更新计划和影院的关联
        List<Long> cinemaIds = advertisingPlanDTO.getCinemaIds();
        List<PlanCinema> planCinemas = cinemaIds.stream()
                .map(cinemaId -> new PlanCinema(id, cinemaId)).collect(Collectors.toList());
        planCinemaService.bulkAppendMasterList(planCinemas);

        //删除计划关联的素材
        Long planId = oldPlan.getId();
        LambdaQueryWrapper<PlanMaterial> queryPlanMaterial = Wrappers.<PlanMaterial>lambdaQuery()
                .eq(PlanMaterial::getPlanId, planId);
        planMaterialMapper.delete(queryPlanMaterial);

        List<Long> materialIds = advertisingPlanDTO.getMaterialIds();
        if(materialIds!=null) {
            List<PlanMaterial> planMaterials = materialIds.stream()
                    .map(materialId -> new PlanMaterial(planId, materialId))
                    .collect(Collectors.toList());
            planMaterialService.bulkAppendMasterList(planMaterials);
        }

        // 记录日志
        String note = planOperateLogService.getReReviewNote(now);
        PlanOperateLog log = new PlanOperateLog(id, null,
                PlanStatusEnum.TO_BE_REVIEWED.getValue(), note);
        planOperateLogService.createMaster(log);
        return true;
    }

    /**
     * 创建计划订单下的子订单，并计算预算
     * @param advertingPlan - 计划
     * @return
     */
    private List<OrderTask> createOrderTask(AdvertingPlan advertingPlan) {
        Long planId = advertingPlan.getId();
        // 获取广告计划下影院
        List<Cinema> cinemas = cinemaQueryService.listCinemaByPlanId(planId);
        if (CollectionUtil.isEmpty(cinemas)) {
            throw new BusinessException(BusinessCode.CodeBase, "广告计划下影院不能为空！");
        }

        List<OrderTask> orderTaskList = new ArrayList<>();
        for (Cinema cinema : cinemas) {
            if (cinema.getAssistantId() == null) {
                throw new BusinessException(BusinessCode.CodeBase, "获取商务人员信息异常！");
            }
            OrderTask orderTask = new OrderTask();
            // TODO 子订单编号
            orderTask.setPlanId(planId);
            orderTask.setTaskNumber(IdNumberUtil.generateIdNumber());
            orderTask.setAdvertiserId(advertingPlan.getAdvertiserId());
            orderTask.setAssistantId(cinema.getAssistantId());
            orderTask.setTimeSlot(advertingPlan.getTimeSlot());
            orderTask.setRoomNumber(cinema.getRoomNumber());
            orderTask.setReleaseType(advertingPlan.getReleaseType());
            orderTask.setRound(CommonConstant.DEFAULT_ROUNDS);
            orderTask.setOrgId(cinema.getOrgId());
            orderTask.setCinemaId(cinema.getId());
            orderTask.setStatus(OrderTaskStatusEnum.TO_BE_DELIVER.getValue());
            orderTask.setFilmId(advertingPlan.getFilmId());
            orderTask.setFilmStartDate(advertingPlan.getReleaseStartTime());
            orderTask.setFilmEndDate(advertingPlan.getReleaseEndTime());
            /*----------------------计算子订单预算 -------------------------*/
            try {
                orderTask.setBudget(billingStrategyService.calculateOrderTaskBudget(orderTask));
            } catch (CalculateBudgetException e) {
                throw new BusinessException(BusinessCode.CodeBase, e.getMessage());
            }
            /*-----------------------------------------------------------*/
            orderTaskList.add(orderTask);
        }
        return orderTaskList;
    }

}
