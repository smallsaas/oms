package com.jfeat.am.module.cinema.services.domain.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.biz.query.AdvertiserFilmQuery;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDFilmService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;

/**
 * Created by vincent on 2017/10/19.
 */
public interface FilmService extends CRUDFilmService {

    /**
     * 获取正在上映或即将上映的影片
     * @param page  - 分页器
     * @param query - 查询参数
     * @return
     */
    IPage<Film> listAtCinema(Page<Film> page, AdvertiserFilmQuery query);
}