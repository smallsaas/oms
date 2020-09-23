package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDOrderTaskServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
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

@Service("orderTaskService")
public class OrderTaskOverModelServiceImpl extends CRUDOrderTaskServiceImpl implements OrderTaskOverModelService {


    @Override
    public List<OrderTask> listExecutingTaskByOrderId(Long orderId) {
        LambdaQueryWrapper<OrderTask> lqw = Wrappers.<OrderTask>lambdaQuery()
                .eq(OrderTask::getPlanningOrderId, orderId);
        // 过滤作废状态
        Predicate<OrderTask> filterAbolished = task ->
                ! Objects.equals(task.getStatus(), OrderTaskStatusEnum.ABOLISHED.getValue());
        return getMasterMapper().selectList(lqw).stream()
                .filter(filterAbolished).collect(Collectors.toList());
    }

    @Override
    public Integer finishOrderTaskByOrderId(Long orderId) {
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.FINISHED.getValue())
                .eq(OrderTask::getPlanningOrderId, orderId);
        return orderTaskMapper.update(null, luw);
    }

    @Override
    public Boolean deliverOrderTask(Long id) {
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue())
                .eq(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_DELIVER.getValue())
                .eq(OrderTask::getId, id);

        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean cinemaUploadReportFile(Long id, ReportFileUploadDTO reportFileDTO) {
        OrderTask orderTask = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));
        orderTask.setReportFileName(reportFileDTO.getFileName());
        orderTask.setReportFileUrl(reportFileDTO.getFileUrl());
        // TODO 记录日志
        return updateMaster(orderTask) > 0;
    }

    @Override
    public Boolean approveCinemaReportFile(Long id) {
        // 更新子订单状态为待结算
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.VERIFIED.getValue())
                .eq(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue())
                .eq(OrderTask::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean withdrawReportFile(Long id) {
        // 更新子订单状态为待结算
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue())
                .eq(OrderTask::getStatus, OrderTaskStatusEnum.VERIFIED.getValue())
                .eq(OrderTask::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean cancelOrderTask(Long id) {
        // 可取消的子订单状态
        List<String> avaliableStatusList = Arrays.asList(
                OrderTaskStatusEnum.TO_BE_DELIVER.getValue(),
                /* OrderTaskStatusEnum.CONFIRMED.getValue(), */
                OrderTaskStatusEnum.DELIVERED.getValue());
        // 更新子订单状态为已废除
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.ABOLISHED.getValue())
                .eq(OrderTask::getId, id)
                .in(OrderTask::getStatus, avaliableStatusList);
        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }
}
