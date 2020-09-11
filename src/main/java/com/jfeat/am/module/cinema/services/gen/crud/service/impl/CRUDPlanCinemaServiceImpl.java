package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanCinema;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanCinemaMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanCinemaService;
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


