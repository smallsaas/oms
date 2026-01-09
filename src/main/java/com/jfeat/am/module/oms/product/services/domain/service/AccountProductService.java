package com.jfeat.am.module.oms.product.services.domain.service;


import com.jfeat.am.module.oms.product.services.gen.crud.service.CRUDAccountProductService;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountProduct;

/**
 * Created by vincent on 2017/10/19.
 */
public interface AccountProductService extends CRUDAccountProductService {
    AccountProduct getProductByGoodsId(Long goodsId);
}