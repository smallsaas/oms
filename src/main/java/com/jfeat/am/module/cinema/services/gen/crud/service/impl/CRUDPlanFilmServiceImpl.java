package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanFilm;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanFilmMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanFilmService;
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


