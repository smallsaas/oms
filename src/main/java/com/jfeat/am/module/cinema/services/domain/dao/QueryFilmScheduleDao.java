package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.FilmScheduleRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.FilmSchedule;
import com.jfeat.am.module.cinema.services.gen.crud.model.FilmScheduleModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryFilmScheduleDao extends QueryMasterDao<FilmSchedule> {
    /*
     * Query entity list by page
     */
    List<FilmScheduleRecord> findFilmSchedulePage(Page<FilmScheduleRecord> page, @Param("record") FilmScheduleRecord record,
                                                  @Param("search") String search, @Param("orderBy") String orderBy,
                                                  @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    FilmScheduleModel queryMasterModel(@Param("id") Long id);

//    String queryDefaultImage();
}