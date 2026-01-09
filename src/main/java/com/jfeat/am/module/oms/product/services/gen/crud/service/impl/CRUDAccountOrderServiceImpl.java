package com.jfeat.am.module.oms.product.services.gen.crud.service.impl;
            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.product.services.gen.crud.service.CRUDAccountOrderService;
import com.jfeat.am.module.oms.product.services.gen.persistence.dao.AccountOrderMapper;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountOrder;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDAccountOrderService
 * @author Code generator
 * @since 2022-01-11
 */

@Service
public class CRUDAccountOrderServiceImpl  extends CRUDServiceOnlyImpl<AccountOrder> implements CRUDAccountOrderService {





        @Resource
        protected AccountOrderMapper accountOrderMapper;

        @Override
        protected BaseMapper<AccountOrder> getMasterMapper() {
                return accountOrderMapper;
        }







}


