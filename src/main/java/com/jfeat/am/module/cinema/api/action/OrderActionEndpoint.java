package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.module.cinema.services.domain.service.OrderOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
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
public class OrderActionEndpoint {

    @Resource
    OrderOverModelService orderService;

    @PostMapping("/{id}/action/abolish")
    public Tip abolishOrder(@PathVariable Long id) {
        return SuccessTip.create();
    }


}
