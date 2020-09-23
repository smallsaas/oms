package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.OrderOperateLogService;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.domain.service.PlanningOrderOverModelService;
import com.jfeat.am.module.cinema.services.domain.service.TaskOperateLogService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDPlanningOrderOverModelServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;
import com.jfeat.am.module.cinema.services.gen.persistence.model.TaskOperateLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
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
@Service("planningOrderService")
public class PlanningOrderOverModelServiceImpl extends CRUDPlanningOrderOverModelServiceImpl implements PlanningOrderOverModelService {

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    OrderOperateLogService orderOperateLogService;

    @Resource
    TaskOperateLogService taskOperateLogService;

    @Override
    public Boolean cancelPlanningOrder(Long id) {
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.ABOLISHED.getValue())
                .eq(PlanningOrder::getId, id);
        // TODO 判断子订单状态

        // TODO 记录日志
        return getMasterMapper().update(null,luw) > 0;
    }

    @Override
    public Boolean advertiserConfirmOrder(Long id) {
        int affect;
        LocalDateTime now = LocalDateTime.now();
        PlanningOrder planningOrder = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取订单信息异常！"));
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.VERIFIED.getValue())
                .eq(PlanningOrder::getId, id);
        if ((affect = getMasterMapper().update(null,luw)) == 0) {
            throw new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "确认订单异常！");
        }
        // 记录日志
        String note = orderOperateLogService.getConfirmOperateNote(now);
        OrderOperateLog log = new OrderOperateLog(id, planningOrder.getAdvertiserId(),
                OrderStatusEnum.VERIFIED.getValue(), note);
        orderOperateLogService.createMaster(log);
        return affect > 0;
    }



    @Override
    public Boolean assistantUploadFinalReport(Long id, ReportFileUploadDTO reportFileUpDTO) {
        PlanningOrder planningOrder = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 检查订单所有子订单是否为已结案状态
        /*if (!checkOrderTasksVerified(id)) {
            throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
        }*/
        // 更新订单状态为待确认
        /*planningOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getValue());*/
        planningOrder.setReportFileName(reportFileUpDTO.getFileName());
        planningOrder.setReportFileUrl(reportFileUpDTO.getFileUrl());
        // TODO 记录日志
        return updateMaster(planningOrder) > 0;
    }

    @Override
    public Boolean provideOrder(Long id) {
        LocalDateTime now = LocalDateTime.now();
        PlanningOrder planningOrder = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 检查订单所有子订单是否为已结案状态
        if (!checkOrderTasksVerified(id)) {
            throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
        }
        // 更新订单状态为待确认
        planningOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getValue());
        // 记录日志
        String note = orderOperateLogService.getProvideOperateNote(now);
        OrderOperateLog log = new OrderOperateLog(id, planningOrder.getAdvertiserId(),
                OrderStatusEnum.TO_BE_CONFIRM.getValue(), note);
        orderOperateLogService.createMaster(log);
        return updateMaster(planningOrder) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean advertiserFinishOrder(Long id) {
        LocalDateTime now = LocalDateTime.now();
        PlanningOrder planningOrder = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取订单信息异常！"));
        // 主订单更新状态为已结算
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.FINISHED.getValue())
                .eq(PlanningOrder::getStatus, OrderStatusEnum.VERIFIED.getValue())
                .eq(PlanningOrder::getId, id);
        getMasterMapper().update(null, luw);

        // 检查子订单是否为已结案状态
        if (!checkOrderTasksVerified(id)) {
            throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
        }
        // 更新订单下所有子订单状态为已完成
        Integer affect = orderTaskService.finishOrderTaskByOrderId(id);
        log.info("update order task count : {}", affect);
        // 记录日志
        String note = orderOperateLogService.getSettleOperateNote(now);
        OrderOperateLog log = new OrderOperateLog(id, planningOrder.getAdvertiserId(),
                OrderStatusEnum.FINISHED.getValue(), note);
        orderOperateLogService.createMaster(log);

        // 记录子订单日志
        List<OrderTask> orderTaskList = orderTaskService.listExecutingTaskByOrderId(id);
        Function<OrderTask, TaskOperateLog> logConvert = task -> {
            String taskNote = taskOperateLogService.getFinishOperateNote(now);
            return new TaskOperateLog(task.getId(), null,
                    OrderTaskStatusEnum.FINISHED.getValue(), taskNote);
        };
        List<TaskOperateLog> taskOperateLogs = orderTaskList.stream()
                .map(logConvert).collect(Collectors.toList());
        taskOperateLogService.bulkAppendMasterList(taskOperateLogs);

        return affect > 0;
    }

    /**
     * 检查订单下所有子订单是否为已结案状态
     * @param orderId
     * @return
     */
    private Boolean checkOrderTasksVerified(Long orderId) {
        List<OrderTask> orderTaskList = orderTaskService.listExecutingTaskByOrderId(orderId);
        // 是否已结案
        Predicate<OrderTask> verify = task ->
                Objects.equals(task.getStatus(), OrderTaskStatusEnum.VERIFIED.getValue());
        return orderTaskList.stream().allMatch(verify);
    }
}
