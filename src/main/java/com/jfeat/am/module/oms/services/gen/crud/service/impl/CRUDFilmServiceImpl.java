package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.persistence.model.Film;
import com.jfeat.am.module.oms.services.gen.persistence.dao.FilmMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDFilmService;
import org.springframework.stereotype.Service;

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


