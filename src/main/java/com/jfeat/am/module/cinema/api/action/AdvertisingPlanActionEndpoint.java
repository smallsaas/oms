package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingPlanOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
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

    @PostMapping("/{id}/action/auditPass")
    public Tip advertisingPlanAuditPass(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.advertisingPlanAuditPass(id));
    }

    @PostMapping("/{id}/action/auditReject")
    public Tip advertisingPlanAuditReject(@PathVariable Long id, @RequestBody String reason) {
        return SuccessTip.create(advertingPlanService.advertisingPlanAuditReject(id, reason));
    }

    @PostMapping("/action/create")
    public Tip createAdvertisingPlan(@Validated @RequestBody AdvertisingPlanDTO advertisingPlanDTO) {
        return SuccessTip.create(advertingPlanService.createAdvertisingPlan(advertisingPlanDTO));
    }

    @PostMapping("/{id}/action/createOrder")
    public Tip advertisingPlanCreateOrder(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanService.createOrderByPlanId(id));
    }


}
