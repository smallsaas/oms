package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.biz.query.AdvertiserFilmQuery;
import com.jfeat.am.module.cinema.services.domain.service.FilmService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDFilmServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.FilmMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("filmService")
public class FilmServiceImpl extends CRUDFilmServiceImpl implements FilmService {

    @Resource
    FilmMapper filmMapper;

    @Override
    public IPage<Film> listAtCinema(Page<Film> page, AdvertiserFilmQuery query) {
        return filmMapper.listAtCinema(page, query);
    }
}
