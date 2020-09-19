package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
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

    @ApiOperation(value = "取消订单")
    @PostMapping("/{id}/action/cancel")
    public Tip cancelPlanningOrder(@PathVariable Long id) {
        return SuccessTip.create(orderService.cancelPlanningOrder(id));
    }

    @ApiOperation(value = "广告主确认订单")
    @PostMapping("/{id}/action/confirm")
    public Tip advertiserConfirm(@PathVariable Long id) {
        return SuccessTip.create(orderService.advertiserConfirmOrder(id));
    }

    @ApiOperation(value = "助理上传总订单结案报告文件")
    @PostMapping("/{id}/action/provide")
    public Tip uploadFinalReport(@PathVariable Long id, @RequestBody(required = false) ReportFileUploadDTO reportFileUpDTO) {
        // TODO 测试上传结案报告
        // return SuccessTip.create(orderService.assistantUploadFinalReport(id, reportFileUpDTO));
        return SuccessTip.create(orderService.testProvide(id));
    }


    @ApiOperation(value = "结算订单")
    @GetMapping("/{id}/action/settle")
    public Tip advertiserApproveReport(@PathVariable Long id) {
        return SuccessTip.create(orderService.advertiserFinishOrder(id));
    }

}
