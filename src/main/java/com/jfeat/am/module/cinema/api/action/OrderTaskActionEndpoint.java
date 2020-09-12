package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    // 确认订单
    @GetMapping("/{id}/action/confirm")
    public Tip confirmOrderTask(@PathVariable Long id) {
        return SuccessTip.create();
    }

    // 小二订单结案-待结算
    @GetMapping("/{id}/action/complete")
    public Tip completeOrderTask(@PathVariable Long id) {
        return SuccessTip.create();
    }

    // 订单结算
    @GetMapping("/{id}/action/settle")
    public Tip settleOrderTask(@PathVariable Long id) {
        return SuccessTip.create();
    }
}
