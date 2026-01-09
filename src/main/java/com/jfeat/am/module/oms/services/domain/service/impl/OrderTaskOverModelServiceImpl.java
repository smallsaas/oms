package com.jfeat.am.module.oms.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.oms.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.oms.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.oms.services.biz.enums.OrderTaskStatusEnum;

import com.jfeat.am.module.oms.services.gen.crud.model.OrderTaskModel;
import com.jfeat.am.module.oms.services.gen.crud.service.impl.CRUDOrderTaskServiceImpl;

import com.jfeat.am.module.oms.services.gen.persistence.dao.TaskFileMapper;

import com.jfeat.am.module.oms.services.domain.service.*;

import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.oms.services.gen.persistence.model.TaskFile;
import com.jfeat.am.module.oms.services.gen.persistence.model.TaskOperateLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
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
@Service("orderTaskService")
public class OrderTaskOverModelServiceImpl extends CRUDOrderTaskServiceImpl implements OrderTaskOverModelService {

        // 常量定义
        private static final Integer ALARMED = 1;
        private static final Integer TO_BE_ALARMED = 0;

        @Resource
        TaskOperateLogService taskOperateLogService;

        @Resource
        PlanningOrderOverModelService planningOrderOverModelService;

        @Resource
        TaskFileService taskFileService;

        @Resource
        TaskFileMapper taskFileMapper;

        @Override
        public List<OrderTask> listExecutingTaskByOrderId(Long orderId) {
                // 过滤作废状态
                LambdaQueryWrapper<OrderTask> lqw = Wrappers.<OrderTask>lambdaQuery()
                                .eq(OrderTask::getPlanningOrderId, orderId)
                                .ne(OrderTask::getStatus, OrderTaskStatusEnum.ABOLISHED.getValue());
                return getMasterMapper().selectList(lqw);
        }

        @Override
        public Integer finishOrderTaskByOrderId(Long orderId) {
                int affect = 0;
                LocalDateTime now = LocalDateTime.now();
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.FINISHED.getValue())
                                .eq(OrderTask::getPlanningOrderId, orderId)
                                .ne(OrderTask::getStatus, OrderTaskStatusEnum.ABOLISHED.getValue());
                if ((affect = orderTaskMapper.update(null, luw)) == 0) {
                        throw new BusinessException(BusinessCode.CodeBase, "订单结算异常！");
                }

                // 记录子订单日志
                List<OrderTask> orderTaskList = listExecutingTaskByOrderId(orderId);
                String taskNote = taskOperateLogService.getFinishOperateNote(now);
                List<TaskOperateLog> taskOperateLogs = orderTaskList.stream()
                                .map(task -> new TaskOperateLog(task.getId(), null,
                                                OrderTaskStatusEnum.FINISHED.getValue(), taskNote))
                                .collect(Collectors.toList());
                taskOperateLogService.bulkAppendMasterList(taskOperateLogs);

                return affect;
        }

        @Override
        public Boolean deliverOrderTask(Long id) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                // 更新状态
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_CONFIRM.getValue())
                                .eq(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_DELIVER.getValue())
                                .eq(OrderTask::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "下发订单异常！");
                }
                // TODO 记录日志
                String note = taskOperateLogService.getDeliverOperateNote(now);
                TaskOperateLog operateLog = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.TO_BE_CONFIRM.getValue(), note);
                taskOperateLogService.createMaster(operateLog);

                return true;
        }

        @Override
        public Boolean confirmOrderTask(Long id) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                // 更新状态
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue())
                                .eq(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_CONFIRM.getValue())
                                .eq(OrderTask::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "确认子订单异常！");
                }
                // TODO 记录日志
                String note = taskOperateLogService.getConfirmOperateNote(now);
                TaskOperateLog operateLog = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.DELIVERED.getValue(), note);
                taskOperateLogService.createMaster(operateLog);

                return true;
        }

        @Override
        public Boolean cinemaUploadReportFile(Long id, ReportFileUploadDTO reportFileDTO) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                Long orderId = orderTask.getPlanningOrderId();
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getReportFileName, reportFileDTO.getFileName())
                                .set(OrderTask::getReportFileUrl, reportFileDTO.getFileUrl())
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(OrderTask::getId, id)
                                .in(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue(),
                                                OrderTaskStatusEnum.TO_BE_VERIFY,
                                                OrderTaskStatusEnum.REJECTED.getValue());
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "上传结案文件异常！");
                }

                // 检查主订单下子订单是否已全部结案 如果是则设置主订单为待结案
                /*
                 * if (planningOrderOverModelService.checkOrderTasksVerified(orderId)) {
                 * planningOrderOverModelService.updateStatusToBeVerify(orderId);
                 * }
                 */

                // TODO 记录日志
                String note = taskOperateLogService.getProviderOperateNote(reportFileDTO.getFileName(), now);
                TaskOperateLog log = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.TO_BE_VERIFY.getValue(), note);
                taskOperateLogService.createMaster(log);
                return true;
        }

        @Override
        public Boolean cinemaUploadReportFileList(Long id, RreportFileUploadListDTO reportFileListDTO) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));

                // 判断订单是否可以上传结案文件
                String status = orderTask.getStatus();
                if (OrderTaskStatusEnum.DELIVERED.getValue().equals(status)
                                || OrderTaskStatusEnum.TO_BE_VERIFY.getValue().equals(status)
                                || OrderTaskStatusEnum.REJECTED.getValue().equals(status)) {
                } else {
                        throw new BusinessException(BusinessCode.CodeBase, "订单待确认或已结案，无法上传！");
                }

                // 删除之前的结案文件
                LambdaQueryWrapper<TaskFile> queryTaskFile = Wrappers.<TaskFile>lambdaQuery()
                                .eq(TaskFile::getTaskId, id);
                List<TaskFile> taskFiles = taskFileMapper.selectList(queryTaskFile);
                List<Long> taskFileIdList = taskFiles.stream().map(TaskFile::getId).collect(Collectors.toList());
                if (taskFiles.size() != 0) {
                        taskFileMapper.deleteBatchIds(taskFileIdList);
                }

                List<ReportFileUploadDTO> reportFileUploadDTOList = reportFileListDTO.getFiles();

                List<TaskFile> taskFileList = reportFileUploadDTOList
                                .stream().map(v -> {
                                        TaskFile taskFile = new TaskFile();
                                        taskFile.setTaskId(id);
                                        taskFile.setFileUrl(v.getFileUrl());
                                        taskFile.setFileName(v.getFileName());
                                        return taskFile;
                                }).collect(Collectors.toList());
                if (taskFileService.bulkAppendMasterList(taskFileList) == 0) {
                        throw new BusinessException(BusinessCode.CodeBase, "上传多个结案文件异常！");
                }

                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(OrderTask::getId, id)
                                .in(OrderTask::getStatus, OrderTaskStatusEnum.DELIVERED.getValue(),
                                                OrderTaskStatusEnum.TO_BE_VERIFY,
                                                OrderTaskStatusEnum.REJECTED.getValue());
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "更新子订单状态异常！");
                }

                // TODO 记录日志
                List<String> fileNameList = reportFileUploadDTOList
                                .stream().map(ReportFileUploadDTO::getFileName).collect(Collectors.toList());
                String note = taskOperateLogService.getProvidersOperateNote(fileNameList, now);
                TaskOperateLog log = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.TO_BE_VERIFY.getValue(), note);
                taskOperateLogService.createMaster(log);

                return true;
        }

        @Override
        public Boolean approveCinemaReportFile(Long id) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(orderTaskMapper.selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                // 更新子订单状态为待结算
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.VERIFIED.getValue())
                                .eq(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(OrderTask::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "审核订单异常！");
                }

                // 检查主订单下子订单是否已全部结案 如果是则设置主订单为待结案
                Long orderId = orderTask.getPlanningOrderId();
                if (planningOrderOverModelService.checkOrderTasksVerified(orderId)) {
                        planningOrderOverModelService.updateStatusToBeVerify(orderId);
                }

                // TODO 记录日志
                String note = taskOperateLogService.getVerifyOperateNote(now);
                TaskOperateLog log = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.VERIFIED.getValue(), note);
                taskOperateLogService.createMaster(log);

                return true;
        }

        @Override
        public Boolean rejectCinemaReportFile(Long id, String reason) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(orderTaskMapper.selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常"));
                // 更新子订单状态为待结算
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.REJECTED.getValue())
                                .set(OrderTask::getReason, reason)
                                .in(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_VERIFY.getValue(),
                                                OrderTaskStatusEnum.REJECTED.getValue())
                                .eq(OrderTask::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "审核订单异常！");
                }
                // TODO 记录日志
                String note = taskOperateLogService.getRejectOperateNote(now, reason);
                TaskOperateLog operateLog = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.REJECTED.getValue(), note);
                taskOperateLogService.createMaster(operateLog);

                return true;
        }

        @Override
        public Boolean withdrawReportFile(Long id) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "获取订单信息异常！"));
                log.info("orderTask info : {}", orderTask);

                // 更新子订单状态为待结算
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.TO_BE_VERIFY.getValue())
                                .eq(OrderTask::getStatus, OrderTaskStatusEnum.VERIFIED.getValue())
                                .eq(OrderTask::getId, id);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "订单结案异常！");
                }

                // TODO 记录日志
                // String note = taskOperateLogService.getVerifyOperateNote(now);
                String note = "撤销结案";
                TaskOperateLog log = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.VERIFIED.getValue(), note);
                taskOperateLogService.createMaster(log);
                return true;
        }

        @Override
        public Boolean cancelOrderTask(Long id) {
                LocalDateTime now = LocalDateTime.now();
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(id))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CodeBase, "获取订单信息异常！"));
                // 可取消的子订单状态
                List<String> avaliableStatusList = Arrays.asList(
                                OrderTaskStatusEnum.TO_BE_DELIVER.getValue()/*
                                                                             * ,
                                                                             * OrderTaskStatusEnum.CONFIRMED.getValue(),
                                                                             * OrderTaskStatusEnum.DELIVERED.getValue()
                                                                             */);
                // 更新子订单状态为已废除
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStatus, OrderTaskStatusEnum.ABOLISHED.getValue())
                                .eq(OrderTask::getId, id)
                                .in(OrderTask::getStatus, avaliableStatusList);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "取消订单异常！");
                }

                // 检查主订单下子订单是否已全部取消 如果是则设置主订单为已取消
                Long orderId = orderTask.getPlanningOrderId();
                if (planningOrderOverModelService.checkOrderTaskAllCanceled(orderId)) {
                        planningOrderOverModelService.updateStatusCancel(orderId);
                }
                // 检查主订单下子订单是否已全部结案 如果是则设置主订单为已取消
                if (planningOrderOverModelService.checkOrderTasksVerified(orderId)) {
                        planningOrderOverModelService.updateStatusToBeVerify(orderId);
                }

                // TODO 记录日志
                String note = taskOperateLogService.getCancelOperateNote(now);
                TaskOperateLog operateLog = new TaskOperateLog(id, null,
                                OrderTaskStatusEnum.ABOLISHED.getValue(), note);
                taskOperateLogService.createMaster(operateLog);

                return true;
        }

        @Override
        @Transactional(rollbackFor = Exception.class)
        public Boolean alarmOrderTaskById(Long taskId) {
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(taskId))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "无法获取订单信息！"));

                Long cinemaId = orderTask.getCinemaId();

                // 标记为已提醒
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getStartAlarm, ALARMED)
                                .eq(OrderTask::getStartAlarm, TO_BE_ALARMED)
                                .eq(OrderTask::getId, taskId);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "无法更新订单提醒标记！");
                }

                return true;
        }

        @Override
        @Transactional(rollbackFor = Exception.class)
        public Boolean alarmOrderTaskUploadById(Long taskId) {
                OrderTask orderTask = Optional.ofNullable(getMasterMapper().selectById(taskId))
                                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS,
                                                "无法获取订单信息！"));

                Long cinemaId = orderTask.getCinemaId();

                // 标记为已提醒
                LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                                .set(OrderTask::getEndAlarm, ALARMED)
                                .eq(OrderTask::getEndAlarm, TO_BE_ALARMED)
                                .eq(OrderTask::getId, taskId);
                if (getMasterMapper().update(null, luw) != 1) {
                        throw new BusinessException(BusinessCode.CodeBase, "无法更新订单提醒标记！");
                }

                return true;
        }

        @Override
        public Boolean updateOrderAndOrderTask(OrderTaskModel entity) {
                // entity.setBudget(billingStrategyService.calculateOrderTaskBudget(entity));
                int result = orderTaskMapper.updateById(entity);
                if (result == 0) {
                        throw new BusinessException(BusinessCode.CodeBase, "更新子订单异常！");
                }
                ;

                return true;

        }
}
