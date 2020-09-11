package com.jfeat.am.module.cinema.services.domain.dao;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.domain.model.PlanMaterialRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanMaterialModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanMaterial;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-11
 */
public interface QueryPlanMaterialDao extends QueryMasterDao<PlanMaterial> {
   /*
    * Query entity list by page
    */
    List<PlanMaterialRecord> findPlanMaterialPage(Page<PlanMaterialRecord> page, @Param("record") PlanMaterialRecord record,
                                                  @Param("search") String search, @Param("orderBy") String orderBy,
                                                  @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    PlanMaterialModel queryMasterModel(@Param("id") Long id);
}