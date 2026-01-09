package com.jfeat.am.module.oms.product.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountProduct;
import com.jfeat.am.module.oms.product.services.gen.persistence.dao.AccountProductMapper;
import com.jfeat.am.module.oms.product.services.gen.crud.service.CRUDAccountProductService;
import org.springframework.stereotype.Service;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDAccountProductService
 * @author Code generator
 * @since 2022-07-29
 */

@Service
public class CRUDAccountProductServiceImpl  extends CRUDServiceOnlyImpl<AccountProduct> implements CRUDAccountProductService {





        @Resource
        protected AccountProductMapper accountProductMapper;

        @Override
        protected BaseMapper<AccountProduct> getMasterMapper() {
                return accountProductMapper;
        }







}


