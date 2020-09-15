package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.enums.OrderTaskStatusEnum;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDOrderTaskServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("orderTaskService")
public class OrderTaskOverModelServiceImpl extends CRUDOrderTaskServiceImpl implements OrderTaskOverModelService {


    @Override
    public Boolean confirmOrderTask(Long id) {
        LambdaUpdateWrapper<OrderTask> luw = Wrappers.<OrderTask>lambdaUpdate()
                .set(OrderTask::getStatus, OrderTaskStatusEnum.CONFIRMED.getValue())
                .eq(OrderTask::getId, id);

        // TODO 记录日志
        return getMasterMapper().update(null, luw) > 0;
    }

    @Override
    public Boolean completeOrderTask(Long id, ReportFileUploadDTO reportFileDTO) {
        return null;
    }
}
