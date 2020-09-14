package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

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

    // 商务助理确认订单
    @GetMapping("/{id}/action/confirm")
    public Tip confirmOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.confirmOrderTask(id));
    }

    // 影院方上传子订单结案   状态转为待结算
    @PostMapping("/{id}/action/complete")
    public Tip completeOrderTask(@PathVariable Long id, @RequestBody ReportFileUploadDTO reportFileDTO) {
        return SuccessTip.create(orderTaskService.completeOrderTask(id, reportFileDTO));
    }

    // 订单结算
    @GetMapping("/{id}/action/settle")
    public Tip settleOrderTask(@PathVariable Long id) {
        return SuccessTip.create();
    }
}
