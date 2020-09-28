package com.jfeat.am.module.cinema.services.domain.dao;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.biz.vo.PlanCountVO;
import com.jfeat.am.module.cinema.services.domain.model.AdvertingPlanRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.AdvertingPlanModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public interface QueryAdvertingPlanDao extends QueryMasterDao<AdvertingPlan> {
    /*
     * Query entity list by page
     */
    List<AdvertingPlanRecord> findAdvertingPlanPage(Page<AdvertingPlanRecord> page, @Param("record") AdvertingPlanRecord record,
                                                    @Param("search") String search, @Param("orderBy") String orderBy,
                                                    @Param("startTime") Date startTime, @Param("endTime") Date endTime
                                                    ,@Param("userType")Integer userType,@Param("userId")Long userId
                                                    ,@Param("bUserType")String bUserType);

    /*
     * Query entity model for details
     */
    AdvertingPlanModel queryMasterModel(@Param("id") Long id);

    /**
     * 查询广告计划数量VO
     */
    PlanCountVO queryPlanCountVO();

}