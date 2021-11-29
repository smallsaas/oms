package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDPlanFilmService;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanFilm;
import com.jfeat.am.module.oms.services.gen.persistence.dao.PlanFilmMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDPlanFilmService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDPlanFilmServiceImpl  extends CRUDServiceOnlyImpl<PlanFilm> implements CRUDPlanFilmService {





        @Resource
        protected PlanFilmMapper planFilmMapper;

        @Override
        protected BaseMapper<PlanFilm> getMasterMapper() {
                return planFilmMapper;
        }







}


