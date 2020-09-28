package com.jfeat.am.module.cinema.services.domain.dao;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.domain.model.PlanningOrderRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanningOrderModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryPlanningOrderDao extends QueryMasterDao<PlanningOrder> {
   /*
    * Query entity list by page
    */
    List<PlanningOrderRecord> findOrderPage(Page<PlanningOrderRecord> page, @Param("record") PlanningOrderRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime
                                            ,@Param("userType")Integer userType,@Param("userId")Long userId
                                            ,@Param("bUserType")String bUserType);

    /*
     * Query entity model for details
     */
    PlanningOrderModel queryMasterModel(@Param("id") Long id);
}