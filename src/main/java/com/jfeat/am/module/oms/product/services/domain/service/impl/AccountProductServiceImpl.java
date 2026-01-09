package com.jfeat.am.module.oms.product.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jfeat.am.module.oms.product.services.domain.service.AccountProductService;
import com.jfeat.am.module.oms.product.services.gen.crud.service.impl.CRUDAccountProductServiceImpl;
import com.jfeat.am.module.oms.product.services.gen.persistence.dao.AccountProductMapper;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountProduct;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("accountProductService")
public class AccountProductServiceImpl extends CRUDAccountProductServiceImpl implements AccountProductService {

    @Resource
    AccountProductMapper accountProductMapper;

    @Override
    public AccountProduct getProductByGoodsId(Long goodsId){
        QueryWrapper<AccountProduct> queryWrapper = new QueryWrapper();
        queryWrapper.eq("goods_id",goodsId);
        AccountProduct accountProduct = accountProductMapper.selectOne(queryWrapper);
        return accountProduct;
    }

}
