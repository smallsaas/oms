package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.PlanCinemaRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanCinema;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanCinemaModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryPlanCinemaDao extends QueryMasterDao<PlanCinema> {
   /*
    * Query entity list by page
    */
    List<PlanCinemaRecord> findPlanCinemaPage(Page<PlanCinemaRecord> page, @Param("record") PlanCinemaRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    PlanCinemaModel queryMasterModel(@Param("id") Long id);

    List<Cinema> queryCinemaByPlanId(@Param("planId") Long id);
}