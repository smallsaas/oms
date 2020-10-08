package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanMaterial;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDPlanMaterialService
 * @author Code generator
 * @since 2020-10-08
 */

@Service
public class CRUDPlanMaterialServiceImpl extends CRUDServiceOnlyImpl<PlanMaterial> implements CRUDPlanMaterialService {





        @Resource
        protected PlanMaterialMapper planMaterialMapper;

        @Override
        protected BaseMapper<PlanMaterial> getMasterMapper() {
                return planMaterialMapper;
        }







}


