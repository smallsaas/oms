package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.OrderOperateLogRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderOperateLogModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-22
 */
public interface QueryOrderOperateLogDao extends QueryMasterDao<OrderOperateLog> {
   /*
    * Query entity list by page
    */
    List<OrderOperateLogRecord> findOrderOperateLogPage(Page<OrderOperateLogRecord> page, @Param("record") OrderOperateLogRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    OrderOperateLogModel queryMasterModel(@Param("id") Long id);
}