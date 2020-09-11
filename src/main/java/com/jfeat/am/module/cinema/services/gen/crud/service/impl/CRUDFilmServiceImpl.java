package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.FilmMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDFilmService;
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
 *CRUDFilmService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDFilmServiceImpl  extends CRUDServiceOnlyImpl<Film> implements CRUDFilmService {





        @Resource
        protected FilmMapper filmMapper;

        @Override
        protected BaseMapper<Film> getMasterMapper() {
                return filmMapper;
        }







}


