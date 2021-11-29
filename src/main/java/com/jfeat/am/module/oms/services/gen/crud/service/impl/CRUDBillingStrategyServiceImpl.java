package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDBillingStrategyService;
import com.jfeat.am.module.oms.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.oms.services.gen.persistence.dao.BillingStrategyMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDBillingStrategyService
 * @author Code generator
 * @since 2020-09-16
 */

@Service
public class CRUDBillingStrategyServiceImpl  extends CRUDServiceOnlyImpl<BillingStrategy> implements CRUDBillingStrategyService {





        @Resource
        protected BillingStrategyMapper billingStrategyMapper;

        @Override
        protected BaseMapper<BillingStrategy> getMasterMapper() {
                return billingStrategyMapper;
        }







}


