package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDFilmScheduleService;
import com.jfeat.am.module.oms.services.gen.persistence.model.FilmSchedule;
import com.jfeat.am.module.oms.services.gen.persistence.dao.FilmScheduleMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDFilmScheduleService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDFilmScheduleServiceImpl  extends CRUDServiceOnlyImpl<FilmSchedule> implements CRUDFilmScheduleService {





        @Resource
        protected FilmScheduleMapper filmScheduleMapper;

        @Override
        protected BaseMapper<FilmSchedule> getMasterMapper() {
                return filmScheduleMapper;
        }







}


