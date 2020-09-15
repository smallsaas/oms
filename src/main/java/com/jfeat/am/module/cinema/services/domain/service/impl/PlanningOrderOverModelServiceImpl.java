package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.enums.OrderStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.PlanningOrderOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDPlanningOrderServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("planningOrderService")
public class PlanningOrderOverModelServiceImpl extends CRUDPlanningOrderServiceImpl implements PlanningOrderOverModelService {

    @Override
    public Boolean cancelPlanningOrder(Long id) {
        LambdaUpdateWrapper<PlanningOrder> luw = Wrappers.<PlanningOrder>lambdaUpdate()
                .set(PlanningOrder::getStatus, OrderStatusEnum.ABOLISHED.getValue())
                .eq(PlanningOrder::getId, id);
        // TODO 记录日志
        return getMasterMapper().update(null,luw) > 0;
    }
}
