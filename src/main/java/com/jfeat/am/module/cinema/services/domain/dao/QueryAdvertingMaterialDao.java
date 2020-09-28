package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.AdvertingMaterialRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.AdvertingMaterialModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-11
 */
public interface QueryAdvertingMaterialDao extends QueryMasterDao<AdvertingMaterial> {
   /*
    * Query entity list by page
    */
    List<AdvertingMaterialRecord> findAdvertingMaterialPage(Page<AdvertingMaterialRecord> page, @Param("record") AdvertingMaterialRecord record,
                                                           @Param("search") String search, @Param("orderBy") String orderBy,
                                                           @Param("startTime") Date startTime, @Param("endTime") Date endTime
                                                          ,@Param("userType")Integer userType,@Param("userId")Long userId
                                                          ,@Param("bUserType")String bUserType);

    /*
     * Query entity model for details
     */
    AdvertingMaterialModel queryMasterModel(@Param("id") Long id);
}