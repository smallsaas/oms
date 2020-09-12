package com.jfeat.am.module.cinema.api;

import com.jfeat.am.module.cinema.services.domain.service.AdvertingPlanOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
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

    @PostMapping("/{planId}/action/auditPass")
    public Tip advertisingPlanAuditPass(@PathVariable Long planId) {
        return SuccessTip.create();
    }

    @PostMapping("/{planId}/action/auditReject")
    public Tip advertisingPlanAuditReject(@PathVariable Long planId, @RequestBody String result) {
        return SuccessTip.create();
    }

    @PostMapping("{planId}/action/createOrder")
    public Tip advertisingPlanCreateOrder(@PathVariable Long planId) {
        return SuccessTip.create();
    }


}
