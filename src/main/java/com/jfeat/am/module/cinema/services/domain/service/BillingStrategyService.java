package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDBillingStrategyService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;

import java.math.BigDecimal;

/**
 * Created by vincent on 2017/10/19.
 */
public interface BillingStrategyService extends CRUDBillingStrategyService {


    /**
     * 模糊匹配计费策略
     * @param query - 查询参数
     * @return
     */
    BillingStrategy queryBillingStrategy(BillingStrategyQuery query);

    /**
     * 计算子订单预算
     * @param orderTask 子订单
     * @return
     */
    BigDecimal calculateOrderTaskBudget(OrderTask orderTask);

    /**
     * 计算主订单预算
     * @param order
     * @return
     */
    BigDecimal calculateOrderBudget(PlanningOrder order);

}