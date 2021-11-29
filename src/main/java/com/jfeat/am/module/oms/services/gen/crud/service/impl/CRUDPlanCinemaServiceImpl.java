package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDPlanCinemaService;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanCinema;
import com.jfeat.am.module.oms.services.gen.persistence.dao.PlanCinemaMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDPlanCinemaService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDPlanCinemaServiceImpl  extends CRUDServiceOnlyImpl<PlanCinema> implements CRUDPlanCinemaService {





        @Resource
        protected PlanCinemaMapper planCinemaMapper;

        @Override
        protected BaseMapper<PlanCinema> getMasterMapper() {
                return planCinemaMapper;
        }







}


