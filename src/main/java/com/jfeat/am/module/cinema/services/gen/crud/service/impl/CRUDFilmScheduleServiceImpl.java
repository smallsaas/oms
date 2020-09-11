package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.FilmSchedule;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.FilmScheduleMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDFilmScheduleService;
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


