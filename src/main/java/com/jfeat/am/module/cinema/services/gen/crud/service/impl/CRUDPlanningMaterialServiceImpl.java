package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanningMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanningMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningMaterial;
import com.jfeat.crud.plus.FIELD;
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
 *CRUDPlanningMaterialService
 * @author Code generator
 * @since 2020-09-11
 */

@Service
public class CRUDPlanningMaterialServiceImpl  extends CRUDServiceOnlyImpl<PlanningMaterial> implements CRUDPlanningMaterialService {





        @Resource
        protected PlanningMaterialMapper planningMaterialMapper;

        @Override
        protected BaseMapper<PlanningMaterial> getMasterMapper() {
                return planningMaterialMapper;
        }







}


