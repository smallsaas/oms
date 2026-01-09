package com.jfeat.am.module.oms.services.domain.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.oms.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.oms.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.oms.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.oms.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.oms.services.gen.crud.service.impl.CRUDPlanningOrderOverModelServiceImpl;

import com.jfeat.am.module.oms.services.domain.service.*;
import com.jfeat.am.module.oms.services.gen.persistence.model.*;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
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

@Slf4j
@Service("planningOrderService")
public class PlanningOrderOverModelServiceImpl extends CRUDPlanningOrderOverModelServiceImpl
                implements PlanningOrderOverModelService {

        @Resource
        OrderTaskOverModelService orderTaskService;

        @Resource
        OrderOperateLogService orderOperateLogService;

        @Resource
        TaskOperateLogService taskOperateLogService;

        @Resource
        OrderFileService orderFileService;

        @Override
        public Boolean cancelPlanningOrder(Long id) {
                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getStatus, OrderStatusEnum.ABOLISHED.getValue())
                                .eq(PlanningOrder::getId, id);
                // TODO 判断子订单状态

                // TODO 记录日志
                return getMasterMapper().update(null, luw) > 0;
        }

        @Override
        public Boolean advertiserConfirmOrder(Long id) {
                int affect;
                LocalDateTime now = LocalDateTime.now();
                PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getStatus, OrderStatusEnum.VERIFIED.getValue())
                                .eq(PlanningOrder::getId, id);
                if ((affect = getMasterMapper().update(null, luw)) == 0) {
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
                PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

                // 检查订单所有子订单是否为已结案状态
                /*
                 * if (!checkOrderTasksVerified(id)) {
                 * throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
                 * }
                 */
                // 更新订单状态为待确认
                /* planningOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getValue()); */

                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getReportFileName, reportFileUpDTO.getFileName())
                                .set(PlanningOrder::getReportFileUrl, reportFileUpDTO.getFileUrl())
                                .eq(PlanningOrder::getStatus, OrderStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(PlanningOrder::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "上传结案文件异常！");
                }

                // 检查子订单状态
                /*
                 * String orderStatus = planningOrder.getStatus();
                 * if (!OrderStatusEnum.TO_BE_VERIFY.getValue().equals(orderStatus)) {
                 * throw new BusinessException(BusinessCode.CodeBase, "上传结案文件异常！");
                 * }
                 */

                // 上传多个结案文件

                // TODO 记录日志
                return true;
        }

        @Override
        public Boolean provideOrder(Long id) {
                LocalDateTime now = LocalDateTime.now();
                PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

                // 检查订单所有子订单是否为已结案状态
                if (!checkOrderTasksVerified(id)) {
                        throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
                }
                // 检查是否上传订单结案文件
                if (planningOrder.getReportFileUrl() == null) {
                        throw new BusinessException(BusinessCode.CodeBase, "订单未上传结案文件！");
                }

                // 更新订单状态为待确认
                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getStatus, OrderStatusEnum.TO_BE_CONFIRM.getValue())
                                .eq(PlanningOrder::getStatus, OrderStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(PlanningOrder::getId, id);

                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "订单提交结案异常！");
                }

                // 记录日志
                String note = orderOperateLogService.getProvideOperateNote(now);
                OrderOperateLog log = new OrderOperateLog(id, planningOrder.getAdvertiserId(),
                                OrderStatusEnum.TO_BE_CONFIRM.getValue(), note);
                orderOperateLogService.createMaster(log);
                return true;
        }

        @Override
        @Transactional(rollbackFor = Exception.class)
        public Boolean advertiserFinishOrder(Long id) {
                LocalDateTime now = LocalDateTime.now();
                PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));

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

                return affect > 0;
        }

        /**
         * 检查订单下所有子订单是否为已结案状态
         * 
         * @param orderId
         * @return
         */
        public Boolean checkOrderTasksVerified(Long orderId) {
                List<OrderTask> orderTaskList = orderTaskService.listExecutingTaskByOrderId(orderId);
                // 是否已结案
                Predicate<OrderTask> verify = task -> Objects.equals(task.getStatus(),
                                OrderTaskStatusEnum.VERIFIED.getValue());
                return orderTaskList.stream().allMatch(verify);
        }

        /**
         * 检查订单下所有子订单是否都为取消状态
         * 
         * @param orderId
         * @return
         */
        public Boolean checkOrderTaskAllCanceled(Long orderId) {
                List<OrderTask> orderTaskList = orderTaskService.listExecutingTaskByOrderId(orderId);
                return CollectionUtil.isEmpty(orderTaskList);
        }

        @Override
        public Boolean updateStatusToBeVerify(Long id) {
                LocalDateTime now = LocalDateTime.now();
                PlanningOrder order = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getStatus, OrderStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(PlanningOrder::getId, id);
                if (getMasterMapper().update(null, luw) == 0) {
                        throw new BusinessException(BusinessCode.CodeBase, "处理订单异常！");
                }
                // 记录状态日志
                String note = orderOperateLogService.getTobeVerifyNote(now);
                OrderOperateLog log = new OrderOperateLog(id, order.getAdvertiserId(),
                                OrderStatusEnum.TO_BE_VERIFY.getValue(), note);
                orderOperateLogService.createMaster(log);
                return true;
        }

        @Override
        public Boolean updateStatusCancel(Long id) {
                LocalDateTime now = LocalDateTime.now();
                PlanningOrder order = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                                .set(PlanningOrder::getStatus, OrderStatusEnum.ABOLISHED.getValue())
                                .eq(PlanningOrder::getId, id);
                if (getMasterMapper().update(null, luw) == 0) {
                        throw new BusinessException(BusinessCode.CodeBase, "处理订单异常！");
                }
                // 记录状态日志
                String note = orderOperateLogService.getCancelOperateNode(now);
                OrderOperateLog log = new OrderOperateLog(id, order.getAdvertiserId(),
                                OrderStatusEnum.ABOLISHED.getValue(), note);
                orderOperateLogService.createMaster(log);
                return true;
        }
}
