package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.OrderTaskPermission;
import com.jfeat.am.module.cinema.services.biz.dto.OrderTaskRejectDTO;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.domain.service.TaskOperateLogService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * Created on 2020/9/12 11:36 上午.
 *
 * @author Wen Hao
 */
@RestController

@Api("OrderTask")
@RequestMapping("/api/crud/orderTask/orderTasks")
public class OrderTaskActionEndpoint {

    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    TaskOperateLogService taskOperateLogService;

    @Permission(value = OrderTaskPermission.ORDERTASK_DELIVER)
    @ApiOperation(value = "商务助理下发订单")
    @GetMapping("/{id}/action/deliver")
    public Tip deliverOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.deliverOrderTask(id));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_CONFIRM)
    @ApiOperation(value = "确认查收子订单")
    @GetMapping("/{id}/action/confirm")
    public Tip confirmOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.confirmOrderTask(id));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_PROVIDE)
    @ApiOperation(value = "影院方上传子订单结案")
    @PostMapping("/{id}/action/provide")
    public Tip completeOrderTask(@PathVariable Long id, @Validated @RequestBody ReportFileUploadDTO reportFileDTO) {
        return SuccessTip.create(orderTaskService.cinemaUploadReportFile(id, reportFileDTO));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_PROVIDE)
    @ApiOperation(value = "影院方上传多个子订单结案")
    @PostMapping("/{id}/action/provides")
    public Tip completeOrderTasks(@PathVariable Long id, @RequestBody RreportFileUploadListDTO reportFileUploadListDTO) {
        return SuccessTip.create(orderTaskService.cinemaUploadReportFileList(id, reportFileUploadListDTO));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_VERIFY)
    @ApiOperation(value = "商务人员拒绝子订单")
    @PostMapping("/{id}/action/reject")
    public Tip rejectOrderTask(@PathVariable Long id, @Validated @RequestBody OrderTaskRejectDTO orderTaskRejectDTO) {
        return SuccessTip.create(orderTaskService.rejectCinemaReportFile(id, orderTaskRejectDTO.getReason()));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_VERIFY)
    @ApiOperation(value = "商务人员确认子订单结案文件")
    @GetMapping("/{id}/action/verify")
    public Tip settleOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.approveCinemaReportFile(id));
    }

    // @ApiModelProperty(value = "商务人员撤回结案文件，将状态改回待结案")
    @GetMapping("/{id}/action/withdraw")
    public Tip withdrawOrderTask (@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.withdrawReportFile(id));
    }

    @Permission(value = OrderTaskPermission.ORDERTASK_CANCEL)
    @ApiOperation(value = "取消订单")
    @GetMapping("/{id}/action/cancel")
    public Tip cancelOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.cancelOrderTask(id));
    }

    @ApiModelProperty(value = "获取子订单状态记录日志")
    @GetMapping("/{id}/operateLog")
    public Tip getOperateLog(@PathVariable Long id) {
        return SuccessTip.create(taskOperateLogService.listOperateLogByTaskId(id));
    }
}
