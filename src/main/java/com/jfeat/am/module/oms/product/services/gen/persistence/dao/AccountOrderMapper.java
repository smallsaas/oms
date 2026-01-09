package com.jfeat.am.module.oms.product.services.gen.persistence.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.oms.product.services.domain.model.AccountOrderRecord;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountOrder;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Code generator
 * @since 2022-01-11
 */
public interface AccountOrderMapper extends BaseMapper<AccountOrder> {

    AccountOrderRecord queryOrderDetail(@Param("id")Long id);

    List<AccountOrderRecord>  queryThisAgentOrderPage(Page<AccountOrderRecord> page,@Param("orgId")Long orgId,@Param("appid")String appid);

    List<AccountOrderRecord>  queryThisAgentOrderPageSettlement(Page<AccountOrderRecord> page,@Param("agentId")Long agentId);


    //按时间统计产品销量
    List<AccountOrderRecord> queryProductCountByAgentId(@Param("agentId")Long agentId
            , @Param("startTime")Date startTime
            , @Param("endTime") Date endTime
            , @Param("appid")String appid);
}
