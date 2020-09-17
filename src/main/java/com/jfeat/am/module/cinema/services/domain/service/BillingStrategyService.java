package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDBillingStrategyService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;

/**
 * Created by vincent on 2017/10/19.
 */
public interface BillingStrategyService extends CRUDBillingStrategyService {


    /**
     * 精确获取计费策略
     * @param query - 查询参数
     * @return
     */
    BillingStrategy queryAccurateBillingStrategy(BillingStrategyQuery query);
}