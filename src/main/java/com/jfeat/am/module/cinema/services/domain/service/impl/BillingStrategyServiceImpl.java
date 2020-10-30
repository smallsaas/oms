package com.jfeat.am.module.cinema.services.domain.service.impl;

import cn.hutool.core.date.DateUtil;
import com.jfeat.am.module.cinema.services.biz.enums.CinemaBoxOfficeEnum;
import com.jfeat.am.module.cinema.services.biz.exception.CalculateBudgetException;
import com.jfeat.am.module.cinema.services.biz.query.BillingStrategyQuery;
import com.jfeat.am.module.cinema.services.domain.dao.QueryBillingStrategyDao;
import com.jfeat.am.module.cinema.services.domain.service.BillingStrategyService;
import com.jfeat.am.module.cinema.services.domain.service.CinemaQueryService;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDBillingStrategyServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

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

    @Resource
    QueryBillingStrategyDao queryBillingStrategyDao;

    @Resource
    OrderTaskOverModelService orderTaskOverModelService;

    @Override
    public BillingStrategy queryBillingStrategy(BillingStrategyQuery query) {
        return queryBillingStrategyDao.queryBillingStrategy(query);
    }

    @Override
    public BigDecimal calculateOrderTaskBudget(OrderTask orderTask) throws CalculateBudgetException {
        Long cinemaId = orderTask.getCinemaId();
        Cinema cinema = cinemaQueryService.getById(cinemaId);
        //票房级别
        String ticketLevel = CinemaBoxOfficeEnum.getByValue(cinema.getTicket());
        BillingStrategyQuery query = new BillingStrategyQuery(cinema.getCityLevel(), ticketLevel,
                orderTask.getTimeSlot(), orderTask.getReleaseType());
        BillingStrategy strategy = queryBillingStrategy(query);
        if (strategy == null) {
            log.info("计算预算异常！ cinemaId: {}", cinema.getId());
            throw new CalculateBudgetException("无法获取计费策略！");
        }

        // 子订单预算 = 单价 * 场次 * 天数 * 影厅数
        try {
            BigDecimal price = strategy.getPrice();
            BigDecimal round = new BigDecimal(orderTask.getRound());
            BigDecimal releaseDays = new BigDecimal(DateUtil.betweenDay(
                    orderTask.getFilmStartDate(), orderTask.getFilmEndDate(), true));
            BigDecimal roomNumber = new BigDecimal(orderTask.getRoomNumber());

            log.info("单价：{}, 场次： {}, 天数: {}, 影厅数: {}", price, round, releaseDays, roomNumber);
            BigDecimal budget = price.multiply(roomNumber).multiply(round).multiply(releaseDays);
            log.info("子订单预算计算值： {}", budget);
            return budget;
        } catch (Exception e) {
            e.printStackTrace();
            throw new CalculateBudgetException("计算预算异常！");
        }
    }

    /*@Override
    public BigDecimal calculateOrderBudget(PlanningOrder order) {
        Long orderId = order.getId();
        // 获取订单下的子订单
        List<OrderTask> orderTaskList = orderTaskOverModelService.listExecutingTaskByOrderId(orderId);
        Optional<BigDecimal> budgetOpt = orderTaskList.stream()
                .map(OrderTask::getBudget)
                .reduce(BigDecimal::add);
        if (budgetOpt.isEmpty()) {
            log.error("无法计算订单预算！ orderId : {}", orderId);
        }
        return budgetOpt.orElse(null);
    }*/

    @Override
    public BigDecimal calculatePlanBudgetByPlanId(AdvertingPlan plan) {
        Long planId = plan.getId();
        List<OrderTask> orderTaskList = orderTaskOverModelService.listExecutingTaskByPlanId(planId);
        // 获取订单下的子订单
        Optional<BigDecimal> budgetOpt = orderTaskList.stream()
                .map(OrderTask::getBudget)
                .reduce(BigDecimal::add);
        if (budgetOpt.isEmpty()) {
            log.error("无法计算广告计划的预算！ orderId : {}", plan);
        }
        return budgetOpt.orElse(null);
    }
}
