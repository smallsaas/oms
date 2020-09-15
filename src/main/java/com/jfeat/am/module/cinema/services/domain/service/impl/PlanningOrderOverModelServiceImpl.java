package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.domain.service.PlanningOrderOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDPlanningOrderServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("planningOrderService")
public class PlanningOrderOverModelServiceImpl extends CRUDPlanningOrderServiceImpl implements PlanningOrderOverModelService {

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    OrderTaskMapper orderTaskMapper;

    @Override
    public Boolean cancelPlanningOrder(Long id) {
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.ABOLISHED.getValue())
                .eq(PlanningOrder::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null,luw) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean assistantUploadFinalReport(Long id, ReportFileUploadDTO reportFileUpDTO) {
        PlanningOrder planningOrder = Optional.ofNullable(retrieveMaster(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 更新订单状态为已结算
        planningOrder.setStatus(OrderStatusEnum.FINISHED.getValue());
        planningOrder.setReportFileName(reportFileUpDTO.getFileName());
        planningOrder.setReportFileUrl(reportFileUpDTO.getFileUrl());

        // 更新订单下所有子订单状态为已结算
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.FINISHED.getValue())
                .eq(OrderTask::getPlanningOrderId, id);
        orderTaskMapper.update(null, luw);

        // TODO 记录日志
        return updateMaster(planningOrder) > 0;
    }

}
