package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.MaterialMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDMaterialService;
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
 *CRUDMaterialService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDMaterialServiceImpl  extends CRUDServiceOnlyImpl<AdvertingMaterial> implements CRUDMaterialService {





        @Resource
        protected MaterialMapper materialMapper;

        @Override
        protected BaseMapper<AdvertingMaterial> getMasterMapper() {
                return materialMapper;
        }







}


