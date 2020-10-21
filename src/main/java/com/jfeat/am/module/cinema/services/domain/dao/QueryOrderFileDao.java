package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.OrderFileRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderFile;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderFileModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-10-21
 */
public interface QueryOrderFileDao extends QueryMasterDao<OrderFile> {
   /*
    * Query entity list by page
    */
    List<OrderFileRecord> findOrderFilePage(Page<OrderFileRecord> page, @Param("record") OrderFileRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    OrderFileModel queryMasterModel(@Param("id") Long id);
}