package com.jfeat.am.module.oms.services.domain.dao;

import com.jfeat.am.module.oms.services.domain.model.OrderTaskHistoryRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.oms.services.gen.crud.model.OrderTaskHistoryModel;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryOrderTaskHistoryDao extends QueryMasterDao<OrderTaskHistory> {
   /*
    * Query entity list by page
    */
    List<OrderTaskHistoryRecord> findOrderTaskHistoryPage(Page<OrderTaskHistoryRecord> page, @Param("record") OrderTaskHistoryRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    OrderTaskHistoryModel queryMasterModel(@Param("id") Long id);
}