package com.jfeat.am.module.cinema.services.gen.persistence.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.biz.query.AdvertiserFilmQuery;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
public interface FilmMapper extends BaseMapper<Film> {

    IPage<Film> listAtCinema(Page<Film> page, @Param("query") AdvertiserFilmQuery query);
}
