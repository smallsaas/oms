package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.OrderTaskScheduleRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskSchedule;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderTaskScheduleModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryOrderTaskScheduleDao extends QueryMasterDao<OrderTaskSchedule> {
   /*
    * Query entity list by page
    */
    List<OrderTaskScheduleRecord> findOrderTaskSchedulePage(Page<OrderTaskScheduleRecord> page, @Param("record") OrderTaskScheduleRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    OrderTaskScheduleModel queryMasterModel(@Param("id") Long id);
}