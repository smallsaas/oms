package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanningOrderService;

/**
 * Created by vincent on 2017/10/19.
 */
public interface PlanningOrderOverModelService extends CRUDPlanningOrderService {

    /**
     * 取消订单
     * @param id    - 订单id
     * @return
     */
    Boolean cancelPlanningOrder(Long id);
}