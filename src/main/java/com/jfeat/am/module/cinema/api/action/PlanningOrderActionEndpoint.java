package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.OrderPermission;
import com.jfeat.am.module.cinema.services.biz.dto.OrderUpdateMaterialDTO;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.cinema.services.domain.service.OrderOperateLogService;
import com.jfeat.am.module.cinema.services.domain.service.PlanningOrderOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * Created on 2020/9/12 11:29 上午.
 *
 * @author Wen Hao
 */

@RestController

@Api("Order")
@RequestMapping("/api/crud/order/orders")
public class PlanningOrderActionEndpoint {

    @Resource
    PlanningOrderOverModelService orderService;

    @Resource
    OrderOperateLogService orderOperateLogService;

    @ApiOperation(value = "取消订单")
    @PostMapping("/{id}/action/cancel")
    public Tip cancelPlanningOrder(@PathVariable Long id) {
        return SuccessTip.create(orderService.cancelPlanningOrder(id));
    }

    @Permission(value = OrderPermission.ORDER_CONFIRM)
    @ApiOperation(value = "广告主确认订单结案")
    @PostMapping("/{id}/action/confirm")
    public Tip advertiserConfirm(@PathVariable Long id) {
        return SuccessTip.create(orderService.advertiserConfirmOrder(id));
    }

    @Permission(value = OrderPermission.ORDER_PROVIDE)
    @ApiOperation(value = "助理上传总订单结案报告文件")
    @PostMapping("/{id}/action/upload")
    public Tip uploadFinalReport(@PathVariable Long id, @RequestBody ReportFileUploadDTO reportFileUpDTO) {
        return SuccessTip.create(orderService.assistantUploadFinalReport(id, reportFileUpDTO));
    }

    @Permission(value = OrderPermission.ORDER_PROVIDE)
    @ApiOperation(value = "助理上传多个总订单结案报告文件")
    @PostMapping("/{id}/action/uploadList")
    public Tip uploadFinalReportList(@PathVariable Long id, @RequestBody RreportFileUploadListDTO reportFileUpListDTO) {
        return SuccessTip.create(orderService.assistantUploadFinalReports(id, reportFileUpListDTO));
    }

    @Permission(value = OrderPermission.ORDER_PROVIDE)
    @ApiOperation(value = "助理提交结案")
    @PostMapping("/{id}/action/provide")
    public Tip provideReport(@PathVariable Long id) {
        return SuccessTip.create(orderService.provideOrder(id));
    }

    @Permission(value = OrderPermission.ORDER_PROVIDE)
    @ApiOperation(value = "助理提交结案")
    @PostMapping("/{id}/action/provides")
    public Tip provideReports(@PathVariable Long id) {
        return SuccessTip.create(orderService.provideOrderFiles(id));
    }


    @Permission(value = OrderPermission.ORDER_FINISH)
    @ApiOperation(value = "结算订单")
    @GetMapping("/{id}/action/settle")
    public Tip advertiserApproveReport(@PathVariable Long id) {
        return SuccessTip.create(orderService.advertiserFinishOrder(id));
    }

    @ApiModelProperty(value = "获取主订单状态操作日志")
    @GetMapping("/{id}/operateLog")
    public Tip getOperateLog(@PathVariable Long id) {
        return SuccessTip.create(orderOperateLogService.listOperateLogByOrderId(id));
    }

    @PostMapping("/{id}/updateMaterials")
    @ApiModelProperty(value = "广告主更新素材列表")
    public Tip updateMaterials(@PathVariable Long id, @RequestBody OrderUpdateMaterialDTO dto) {
        return SuccessTip.create(orderService.updateMaterials(id, dto.getMaterialIds()));
    }

    @ApiOperation(value = "获取订单下素材列表")
    @GetMapping("/{id}/materials")
    public Tip getOrderMaterials(@PathVariable Long id) {
        return SuccessTip.create(orderService.getMaterials(id));
    }


}
