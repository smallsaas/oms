package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.AdvertingPlanPermission;
import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.biz.dto.PlanReviewRejectDTO;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingPlanOverModelService;
import com.jfeat.am.module.cinema.services.domain.service.PlanOperateLogService;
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
@RequestMapping("/api/crud/advertingPlan/advertingPlans")
public class AdvertisingPlanActionEndpoint {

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
    public Tip advertisingPlanApprove(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.advertisingPlanApprove(id));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_REVIEW)
    @ApiOperation(value = "广告计划审核拒绝")
    @PostMapping("/{id}/action/reject")
    public Tip advertisingPlanReject(@PathVariable Long id, @Validated @RequestBody PlanReviewRejectDTO dto) {
        return SuccessTip.create(advertingPlanService.advertisingPlanReject(id, dto.getReason()));
    }

    @ApiOperation(value = "关闭广告计划")
    @GetMapping("/{id}/action/close")
    public Tip advertisingPlanClose(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.advertingPlanClose(id));
    }

    @ApiModelProperty(value = "再次提交审核广告计划")
    @PostMapping("/{id}/action/reReview")
    public Tip advertingPlanReReview(@PathVariable Long id, @Validated @RequestBody AdvertisingPlanDTO advertisingPlanDTO) {
        return SuccessTip.create(advertingPlanService.advertingPlanReReview(id, advertisingPlanDTO));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @ApiOperation(value = "广告主创建广告计划")
    @PostMapping("/action/create")
    public Tip createAdvertisingPlan(@Validated @RequestBody AdvertisingPlanDTO advertisingPlanDTO) {
        return SuccessTip.create(advertingPlanService.createAdvertisingPlan(advertisingPlanDTO));
    }

    // @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @ApiOperation(value = "店小二为广告主创建广告计划")
    @PostMapping("/action/advertiser/{advertiserId}/create")
    public Tip assistantCreateAdvertingPlan(@PathVariable Long advertiserId, @Validated @RequestBody AdvertisingPlanDTO advertisingPlanDTO) {
        return SuccessTip.create(advertingPlanService.assistantCreateAdvertingPlan(advertiserId, advertisingPlanDTO));
    }

    @Permission(value = AdvertingPlanPermission.ADVERTINGPLAN_ORDER)
    @ApiOperation(value = "广告计划下创建订单")
    @PostMapping("/{id}/action/confirm")
    public Tip advertisingPlanCreateOrder(@PathVariable Long id) {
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
    public Tip updateAdvertisingPlan(@Validated @RequestBody AdvertisingPlanDTO advertisingPlanDTO, @PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.updateAdvertisingPlan(advertisingPlanDTO,id));
    }


}
