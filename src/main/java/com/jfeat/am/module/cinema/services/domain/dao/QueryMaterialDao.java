package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.MaterialRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.crud.model.MaterialModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryMaterialDao extends QueryMasterDao<AdvertingMaterial> {
   /*
    * Query entity list by page
    */
    List<MaterialRecord> findMaterialPage(Page<MaterialRecord> page, @Param("record") MaterialRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    MaterialModel queryMasterModel(@Param("id") Long id);
}