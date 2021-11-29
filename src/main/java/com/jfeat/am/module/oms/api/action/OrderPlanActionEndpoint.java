package com.jfeat.am.module.oms.api.action;

import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.oms.api.permission.AdvertingPlanPermission;
import com.jfeat.am.module.oms.services.biz.dto.OrderPlanDTO;
import com.jfeat.am.module.oms.services.biz.dto.PlanReviewRejectDTO;
import com.jfeat.am.module.oms.services.domain.service.AdvertingPlanOverModelService;
import com.jfeat.am.module.oms.services.domain.service.PlanOperateLogService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * Created on 2020/9/12 11:18 上午.
 *
 * @author Wen Hao
 */

@RestController
@Api("AdvertingPlan")
@RequestMapping("/api/oms/advertingPlan/advertingPlans")
public class OrderPlanActionEndpoint {

    @Resource
    AdvertingPlanOverModelService advertingPlanService;

    @Resource
    PlanOperateLogService planOperateLogService;

    @ApiOperation(value = "获取不同状态下的广告计划数量")
    @GetMapping("/counts")
    public Tip getPlanCounts() {
        return SuccessTip.create(advertingPlanService.getPlanCounts());
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_REVIEW)
    @ApiOperation(value = "广告计划审核通过")
    @PostMapping("/{id}/action/approve")
    public Tip orderPlanApprove(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.orderPlanApprove(id));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_REVIEW)
    @ApiOperation(value = "广告计划审核拒绝")
    @PostMapping("/{id}/action/reject")
    public Tip orderPlanReject(@PathVariable Long id, @Validated @RequestBody PlanReviewRejectDTO dto) {
        return SuccessTip.create(advertingPlanService.orderPlanReject(id, dto.getReason()));
    }

    @ApiOperation(value = "关闭广告计划")
    @GetMapping("/{id}/action/close")
    public Tip orderPlanClose(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.advertingPlanClose(id));
    }

    @ApiModelProperty(value = "再次提交审核广告计划")
    @PostMapping("/{id}/action/reReview")
    public Tip advertingPlanReReview(@PathVariable Long id, @Validated @RequestBody OrderPlanDTO orderPlanDTO) {
        return SuccessTip.create(advertingPlanService.advertingPlanReReview(id, orderPlanDTO));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @ApiOperation(value = "广告主创建广告计划")
    @PostMapping("/action/create")
    public Tip createOrderPlan(@Validated @RequestBody OrderPlanDTO orderPlanDTO) {
        return SuccessTip.create(advertingPlanService.createOrderPlan(orderPlanDTO));
    }

    // @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @ApiOperation(value = "店小二为广告主创建广告计划")
    @PostMapping("/action/advertiser/{advertiserId}/create")
    public Tip assistantCreateAdvertingPlan(@PathVariable Long advertiserId, @Validated @RequestBody OrderPlanDTO orderPlanDTO) {
        return SuccessTip.create(advertingPlanService.assistantCreateAdvertingPlan(advertiserId, orderPlanDTO));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_ORDER)
    @ApiOperation(value = "广告计划下创建订单")
    @PostMapping("/{id}/action/confirm")
    public Tip orderPlanCreateOrder(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.createOrderByPlanId(id));
    }

    @ApiModelProperty(value = "广告计划操作日志")
    @GetMapping("/{id}/operateLog")
    public Tip getPlanOperateLog(@PathVariable Long id) {
        return SuccessTip.create(planOperateLogService.listOperateLogByPlanId(id));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @ApiOperation(value = "编辑广告计划")
    @PostMapping("/{id}/action/update")
    public Tip updateOrderPlan(@Validated @RequestBody OrderPlanDTO orderPlanDTO, @PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.updateOrderPlan(orderPlanDTO,id));
    }


}
