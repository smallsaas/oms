package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskScheduleMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskSchedule;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskHistoryMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderTaskService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;

import javax.annotation.Resource;

import com.jfeat.crud.plus.impl.CRUDServiceOverModelImpl;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderTaskModel;

/**
 * <p>
 * implementation
 * </p>
 * CRUDOrderTaskService
 *
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDOrderTaskServiceImpl extends CRUDServiceOverModelImpl<OrderTask, OrderTaskModel> implements CRUDOrderTaskService {


    @Resource
    protected OrderTaskMapper orderTaskMapper;


    @Override
    protected BaseMapper<OrderTask> getMasterMapper() {
        return orderTaskMapper;
    }

    @Override
    protected Class<OrderTask> masterClassName() {
        return OrderTask.class;
    }

    @Override
    protected Class<OrderTaskModel> modelClassName() {
        return OrderTaskModel.class;
    }


    @Resource
    private OrderTaskScheduleMapper orderTaskScheduleMapper;
    private final static String orderTaskScheduleFieldName = "order_task_id";

    private final static String orderTaskScheduleKeyName = "orderTaskSchedules";


    @Resource
    private OrderTaskHistoryMapper orderTaskHistoryMapper;
    private final static String orderTaskHistoryFieldName = "order_task_id";

    private final static String orderTaskHistoryKeyName = "orderTaskHistorys";


    @Override
    protected String[] slaveFieldNames() {
        return new String[]{
                orderTaskScheduleKeyName

                , orderTaskHistoryKeyName

        };
    }

    @Override
    protected FIELD onSlaveFieldItem(String field) {
        if (field.compareTo(orderTaskScheduleKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(orderTaskScheduleFieldName);
            _field.setItemClassName(OrderTaskSchedule.class);
            _field.setItemMapper(orderTaskScheduleMapper);

            return _field;
        } else if (field.compareTo(orderTaskHistoryKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(orderTaskHistoryFieldName);
            _field.setItemClassName(OrderTaskHistory.class);
            _field.setItemMapper(orderTaskHistoryMapper);

            return _field;
        }

        throw new BusinessException(BusinessCode.BadRequest);
    }


    @Override
    protected String[] childFieldNames() {
        return new String[]{
        };
    }

    @Override
    protected FIELD onChildFieldItem(String field) {

        throw new BusinessException(BusinessCode.BadRequest);
    }


}


