package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.domain.service.BillingStrategyService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDBillingStrategyServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("billingStrategyService")
public class BillingStrategyServiceImpl extends CRUDBillingStrategyServiceImpl implements BillingStrategyService {

    @Override
    public BillingStrategy queryAccurateBillingStrategy(BillingStrategyQuery query) {
        LambdaQueryWrapper<BillingStrategy> lqw = Wrappers.<BillingStrategy>lambdaQuery()
                .eq(BillingStrategy::getCityLevel, query.getCityLevel())
                .eq(BillingStrategy::getBoxOffice, query.getBoxOffice())
                .eq(BillingStrategy::getTimeSlot, query.getTimeSlot())
                .eq(BillingStrategy::getReleaseType, query.getReleaseType());
        return getMasterMapper().selectOne(lqw);
    }
}
