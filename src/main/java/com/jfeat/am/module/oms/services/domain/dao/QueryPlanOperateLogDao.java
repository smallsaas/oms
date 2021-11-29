package com.jfeat.am.module.oms.services.domain.dao;

import com.jfeat.am.module.oms.services.domain.model.PlanOperateLogRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.oms.services.gen.crud.model.PlanOperateLogModel;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanOperateLog;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-22
 */
public interface QueryPlanOperateLogDao extends QueryMasterDao<PlanOperateLog> {
   /*
    * Query entity list by page
    */
    List<PlanOperateLogRecord> findPlanOperateLogPage(Page<PlanOperateLogRecord> page, @Param("record") PlanOperateLogRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    PlanOperateLogModel queryMasterModel(@Param("id") Long id);
}