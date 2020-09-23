package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.biz.enums.CinemaBoxOfficeEnum;
import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.domain.service.BillingStrategyService;
import com.jfeat.am.module.cinema.services.domain.service.CinemaQueryService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDBillingStrategyServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Slf4j
@Service("billingStrategyService")
public class BillingStrategyServiceImpl extends CRUDBillingStrategyServiceImpl implements BillingStrategyService {

    @Resource
    CinemaQueryService cinemaQueryService;

    @Override
    public BillingStrategy queryAccurateBillingStrategy(BillingStrategyQuery query) {
        LambdaQueryWrapper<BillingStrategy> lqw = Wrappers.<BillingStrategy>lambdaQuery()
                .eq(BillingStrategy::getCityLevel, query.getCityLevel())
                .eq(BillingStrategy::getBoxOffice, query.getBoxOffice())
                .eq(BillingStrategy::getTimeSlot, query.getTimeSlot())
                .eq(BillingStrategy::getReleaseType, query.getReleaseType());
        return getMasterMapper().selectOne(lqw);
    }

    @Override
    public BigDecimal calculateOrderTaskBudget(OrderTask orderTask) {
        Long cinemaId = orderTask.getCinemaId();
        Cinema cinema = cinemaQueryService.getById(cinemaId);
        //票房级别
        String ticketLevel = CinemaBoxOfficeEnum.getByValue(cinema.getTicket());
        BillingStrategyQuery query = new BillingStrategyQuery(cinema.getCityLevel(), ticketLevel,
                orderTask.getTimeSlot(), orderTask.getReleaseType());
        BillingStrategy strategy = queryAccurateBillingStrategy(query);
        if (strategy == null) {
            // TODO 计费异常设置预算为0
            log.info("计算预算异常！orderTaskId: {} cinemaId: {}", orderTask.getId(), cinema.getId());
            return new BigDecimal(0);
        }

        // 子订单预算 = 单价 * 场次 * 天数 * 影厅数
        BigDecimal price = strategy.getPrice();
        BigDecimal round = new BigDecimal(CommonConstant.DEFAULT_ROUNDS);
        BigDecimal releaseDays = new BigDecimal(DateUtil.betweenDay(
                orderTask.getFilmStartDate(), orderTask.getFilmEndDate(), true));
        BigDecimal roomNumber = new BigDecimal(cinema.getRoomNumber());

        log.info("单价：{}, 场次： {}, 天数: {}, 影厅数: {}", price, round, releaseDays, roomNumber);
        BigDecimal budget = price.multiply(roomNumber).multiply(round).multiply(releaseDays);
        log.info("子订单预算计算值： {}", budget);
        return budget;
    }
}
