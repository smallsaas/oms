package com.jfeat.am.module.oms.product.services.domain.dao;

import com.jfeat.am.module.oms.product.services.domain.model.AccountProductRecord;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.crud.plus.QueryMasterDao;
import com.jfeat.am.module.oms.product.services.gen.crud.model.AccountProductModel;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountProduct;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2022-07-29
 */
public interface QueryAccountProductDao extends QueryMasterDao<AccountProduct> {
   /*
    * Query entity list by page
    */
    List<AccountProductRecord> findAccountProductPage(Page<AccountProductRecord> page, @Param("record") AccountProductRecord record,
                                            @Param("search") String search, @Param("orderBy") String orderBy,
                                            @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /*
     * Query entity model for details
     */
    @SuppressWarnings("unchecked")
    AccountProductModel queryMasterModel(@Param("id") Long id);
}