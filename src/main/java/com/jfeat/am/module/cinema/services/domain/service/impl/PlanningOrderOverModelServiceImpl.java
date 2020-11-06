package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.*;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDPlanningOrderOverModelServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingPlanMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderFileMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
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
public class PlanningOrderOverModelServiceImpl extends CRUDPlanningOrderOverModelServiceImpl implements PlanningOrderOverModelService {

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    OrderOperateLogService orderOperateLogService;

    @Resource
    TaskOperateLogService taskOperateLogService;

    @Resource
    OrderMaterialRelationService orderMaterialRelationService;

    @Resource
    AdvertingMaterialMapper advertingMaterialMapper;

    @Resource
    AdvertingPlanMapper advertingPlanMapper;

    @Resource
    OrderFileService orderFileService;

    @Resource
    OrderFileMapper orderFileMapper;

    @Override
    public PlanningOrder getByPlanId(Long planId) {
        LambdaQueryWrapper<PlanningOrder> lqw = Wrappers.<PlanningOrder>lambdaQuery()
                .eq(PlanningOrder::getPlanId, planId);
        return getMasterMapper().selectOne(lqw);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateMaterials(Long id, List<Long> materialIds) {
        // 删除之前关联的素材
        LambdaQueryWrapper<OrderMaterialRelation> lqw = Wrappers.<OrderMaterialRelation>lambdaQuery()
                .eq(OrderMaterialRelation::getOrderId, id);
        orderMaterialRelationService.remove(lqw);

        // 添加素材关联关系
        List<OrderMaterialRelation> relations = Optional.ofNullable(materialIds).stream()
                .flatMap(Collection::stream)
                .map(materialId -> new OrderMaterialRelation(id, materialId))
                .collect(Collectors.toList());
        if (!orderMaterialRelationService.saveBatch(relations)) {
            throw new BusinessException(BusinessCode.CodeBase, "更新订单广告素材异常！");
        }
        return true;
    }

    @Override
    public List<AdvertingMaterial> getMaterials(Long id) {
        LambdaQueryWrapper<OrderMaterialRelation> lqw = Wrappers.<OrderMaterialRelation>lambdaQuery()
                .eq(OrderMaterialRelation::getOrderId, id);

        List<Long> materialIds = orderMaterialRelationService.list(lqw)
                .stream().map(OrderMaterialRelation::getMaterialId)
                .collect(Collectors.toList());

        return CollectionUtil.isEmpty(materialIds) ? null
                : advertingMaterialMapper.selectBatchIds(materialIds);

    }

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
        PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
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
        PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 检查订单所有子订单是否为已结案状态
        /*if (!checkOrderTasksVerified(id)) {
            throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
        }*/
        // 更新订单状态为待确认
        /*planningOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getValue());*/

        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getReportFileName, reportFileUpDTO.getFileName())
                .set(PlanningOrder::getReportFileUrl, reportFileUpDTO.getFileUrl())
                .eq(PlanningOrder::getStatus, OrderStatusEnum.TO_BE_VERIFY.getValue())
                .eq(PlanningOrder::getId, id);
        if (getMasterMapper().update(null, luw) != 1) {
            throw new BusinessException(BusinessCode.CodeBase, "上传结案文件异常！");
        }

        // 检查子订单状态
        /* String orderStatus = planningOrder.getStatus();
        if (!OrderStatusEnum.TO_BE_VERIFY.getValue().equals(orderStatus)) {
            throw new BusinessException(BusinessCode.CodeBase, "上传结案文件异常！");
        }*/

        // 上传多个结案文件


        // TODO 记录日志
        return true;
    }

    @Override
    public Boolean assistantUploadFinalReports(Long id, RreportFileUploadListDTO reportFileUpListDTO) {
        PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        //判断订单是否可以上传结案文件
        String status = planningOrder.getStatus();
        if( OrderStatusEnum.TO_BE_VERIFY.getValue().equals(status)
                || OrderStatusEnum.TO_BE_CONFIRM.getValue().equals(status) ){

        }else {
            throw new BusinessException(BusinessCode.CodeBase, "订单执行中或已结案，无法上传！");
        }
        //删除之前的结案文件
        LambdaQueryWrapper<OrderFile> queryOrderFile = Wrappers.<OrderFile>lambdaQuery()
                .eq(OrderFile::getOrderId, id);
        List<OrderFile> orderFiles = orderFileMapper.selectList(queryOrderFile);
        List<Long> orderFileIdList = orderFiles.stream().map(OrderFile::getId).collect(Collectors.toList());
        if(orderFiles.size() != 0){
            orderFileMapper.deleteBatchIds(orderFileIdList);
        }

        //上传多个总订单结案文件
        List<ReportFileUploadDTO> reportFileUploadDTOList = reportFileUpListDTO.getFiles();

        List<OrderFile> orderFileList = reportFileUploadDTOList
                .stream().map( v -> {
                    OrderFile orderFile = new OrderFile();
                    orderFile.setOrderId(id);
                    orderFile.setFileUrl(v.getFileUrl());
                    orderFile.setFileName(v.getFileName());
                    return  orderFile;
                }).collect(Collectors.toList());
        if ( orderFileService.bulkAppendMasterList(orderFileList) == 0) {
            throw new BusinessException(BusinessCode.CodeBase, "上传多个结案文件异常！");
        }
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
    public Boolean provideOrderFiles(Long id) {
        LocalDateTime now = LocalDateTime.now();
        PlanningOrder planningOrder = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, null));

        // 检查订单所有子订单是否为已结案状态
        if (!checkOrderTasksVerified(id)) {
            throw new BusinessException(BusinessCode.CodeBase, "存在订单下的子订单是未结案状态！");
        }
        // 检查是否上传订单结案文件
        LambdaQueryWrapper<OrderFile> queryOrderFile = Wrappers.<OrderFile>lambdaQuery()
                .eq(OrderFile::getOrderId, id);
        List<OrderFile> files = orderFileMapper.selectList(queryOrderFile);
        if (files.size() == 0 ) {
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
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取订单信息异常！"));
        Long planId = planningOrder.getPlanId();
        AdvertingPlan plan = Optional.ofNullable(advertingPlanMapper.selectById(planId))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取广告计划信息异常！"));
        // 主订单更新状态为已结算
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.FINISHED.getValue())
                .eq(PlanningOrder::getStatus, OrderStatusEnum.VERIFIED.getValue())
                .eq(PlanningOrder::getId, id);
        if (getMasterMapper().update(null, luw) != 1) {
            throw new BusinessException(BusinessCode.CodeBase, "结算订单异常！");
        }

        // 广告计划更新状态为已结算
//        LambdaUpdateWrapper<AdvertingPlan> pLuw = Wrappers.<AdvertingPlan>lambdaUpdate()
//                .set(AdvertingPlan::getStatus, PlanStatusEnum.FINISHED.getValue())
//                .eq(AdvertingPlan::getStatus, PlanStatusEnum.ORDER_PLACED.getValue())
//                .eq(AdvertingPlan::getId, plan);
//        if (advertingPlanMapper.update(null, pLuw) != 1) {
//            throw new BusinessException(BusinessCode.CodeBase, "结算订单异常！");
//        }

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
     * @param orderId
     * @return
     */
    public Boolean checkOrderTasksVerified(Long orderId) {
        List<OrderTask> orderTaskList = orderTaskService.listExecutingTaskByOrderId(orderId);
        // 是否已结案
        Predicate<OrderTask> verify = task ->
                Objects.equals(task.getStatus(), OrderTaskStatusEnum.VERIFIED.getValue());
        return orderTaskList.stream().allMatch(verify);
    }

    /**
     * 检查订单下所有子订单是否都为取消状态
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
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取订单信息异常！"));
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
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取订单信息异常！"));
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
