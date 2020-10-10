package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.domain.model.OrderTaskRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderTaskModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryOrderTaskDao extends QueryMasterDao<OrderTask> {
   /*
    * Query entity list by page
    */
    List<OrderTaskRecord> findOrderTaskPage(Page<OrderTaskRecord> page, @Param("record") OrderTaskRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime
                                            ,@Param("userType")Integer userType,@Param("userId")Long userId
                                            ,@Param("bUserType")String bUserType);

    /*
     * Query entity model for details
     */
    OrderTaskModel queryMasterModel(@Param("id") Long id);

    /* 提醒投放 */
    List<Long> queryTaskIdByAlarmRemainDays(@Param("remainDays") Integer remainDays);



    /* 提醒上传结案 */
    List<Long> queryUploadTaskIdAlarmRemainDays(@Param("remainDays") Integer remainDays);
}