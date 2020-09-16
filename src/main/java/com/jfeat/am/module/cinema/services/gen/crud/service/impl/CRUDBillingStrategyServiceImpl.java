package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.BillingStrategyMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDBillingStrategyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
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


