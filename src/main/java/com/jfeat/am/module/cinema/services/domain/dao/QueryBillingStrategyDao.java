package com.jfeat.am.module.cinema.services.domain.dao;

import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.domain.model.BillingStrategyRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import org.apache.ibatis.annotations.Param;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.cinema.services.gen.crud.model.BillingStrategyModel;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-16
 */
public interface QueryBillingStrategyDao extends QueryMasterDao<BillingStrategy> {
   /*
    * Query entity list by page
    */
    List<BillingStrategyRecord> findBillingStrategyPage(Page<BillingStrategyRecord> page, @Param("record") BillingStrategyRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    BillingStrategyModel queryMasterModel(@Param("id") Long id);

    /**
     *  匹配计费策略,模糊搜索，为空则跳过， 如果匹配多个则选价格最大的一条
     */
    BillingStrategy queryBillingStrategy(@Param("query")BillingStrategyQuery query);
}