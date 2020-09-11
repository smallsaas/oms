package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.PlanFilmRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanFilm;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanFilmModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryPlanFilmDao extends QueryMasterDao<PlanFilm> {
   /*
    * Query entity list by page
    */
    List<PlanFilmRecord> findPlanFilmPage(Page<PlanFilmRecord> page, @Param("record") PlanFilmRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    PlanFilmModel queryMasterModel(@Param("id") Long id);
}