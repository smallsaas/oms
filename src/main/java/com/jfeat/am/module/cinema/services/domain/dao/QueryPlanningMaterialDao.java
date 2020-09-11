package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.PlanningMaterialRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanningMaterialModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningMaterial;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-11
 */
public interface QueryPlanningMaterialDao extends QueryMasterDao<PlanningMaterial> {
   /*
    * Query entity list by page
    */
    List<PlanningMaterialRecord> findPlanningMaterialPage(Page<PlanningMaterialRecord> page, @Param("record") PlanningMaterialRecord record,
                                                          @Param("search") String search, @Param("orderBy") String orderBy,
                                                          @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    PlanningMaterialModel queryMasterModel(@Param("id") Long id);
}