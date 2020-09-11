package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.FilmRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.am.module.cinema.services.gen.crud.model.FilmModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryFilmDao extends QueryMasterDao<Film> {
   /*
    * Query entity list by page
    */
    List<FilmRecord> findFilmPage(Page<FilmRecord> page, @Param("record") FilmRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    FilmModel queryMasterModel(@Param("id") Long id);
}