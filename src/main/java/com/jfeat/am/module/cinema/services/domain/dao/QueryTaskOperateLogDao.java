package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.TaskOperateLogRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.TaskOperateLog;
import com.jfeat.am.module.cinema.services.gen.crud.model.TaskOperateLogModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-22
 */
public interface QueryTaskOperateLogDao extends QueryMasterDao<TaskOperateLog> {
   /*
    * Query entity list by page
    */
    List<TaskOperateLogRecord> findTaskOperateLogPage(Page<TaskOperateLogRecord> page, @Param("record") TaskOperateLogRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    TaskOperateLogModel queryMasterModel(@Param("id") Long id);
}