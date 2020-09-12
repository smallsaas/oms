package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDAdvertingMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDAdvertingMaterialService
 * @author Code generator
 * @since 2020-09-11
 */

@Service
public class CRUDAdvertingMaterialServiceImpl extends CRUDServiceOnlyImpl<AdvertingMaterial> implements CRUDAdvertingMaterialService {





        @Resource
        protected AdvertingMaterialMapper advertingMaterialMapper;

        @Override
        protected BaseMapper<AdvertingMaterial> getMasterMapper() {
                return advertingMaterialMapper;
        }







}


