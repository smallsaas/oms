package com.jfeat.am.module.oms.product.services.domain.service;

import com.jfeat.am.module.oms.product.services.gen.crud.service.CRUDAccountOrderService;

/**
 * Created by vincent on 2017/10/19.
 */
public interface AccountOrderService extends CRUDAccountOrderService {
    //订单同步
    Integer synchronizationOrder();
}