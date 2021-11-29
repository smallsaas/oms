package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.model.PlanningOrderModel;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDPlanningOrderOverModelService;
import com.jfeat.am.module.oms.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderMaterialRelationMapper;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderTaskMapper;
import com.jfeat.am.module.oms.services.gen.persistence.dao.PlanningOrderMapper;
import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderMaterialRelation;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanningOrder;
import com.jfeat.crud.plus.FIELD;
import org.springframework.stereotype.Service;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;

import javax.annotation.Resource;

import com.jfeat.crud.plus.impl.CRUDServiceOverModelImpl;

/**
 * <p>
 * implementation
 * </p>
 * CRUDOrderService
 *
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDPlanningOrderOverModelServiceImpl extends CRUDServiceOverModelImpl<PlanningOrder, PlanningOrderModel> implements CRUDPlanningOrderOverModelService {


    @Resource
    protected PlanningOrderMapper planningOrderMapper;


    @Override
    protected BaseMapper<PlanningOrder> getMasterMapper() {
        return planningOrderMapper;
    }

    @Override
    protected Class<PlanningOrder> masterClassName() {
        return PlanningOrder.class;
    }

    @Override
    protected Class<PlanningOrderModel> modelClassName() {
        return PlanningOrderModel.class;
    }



    @Resource
    private OrderTaskMapper orderTaskMapper;

    private final static String orderTaskFieldName = "planning_order_id";

    private final static String orderTaskKeyName = "orderTasks";


    @Resource
    private AdvertingMaterialMapper advertingMaterialMapper;

    private final static String advertingMaterialFieldName = "ca_order_material_relation::order_id:material_id";

    private final static String advertingMaterialKeyName = "advertingMaterials";


    // relation mapper (one many peer)
    @Resource
    private OrderMaterialRelationMapper orderMaterialRelationMapper;



    /*@Resource
    private CinemaMapper cinemaMapper;

    private final static String cinemaFieldName = "ca_order_cinema_relation::order_id:cinema_id";

    private final static String cinemaKeyName = "cinemas";


    // relation mapper (one many peer)
    @Resource
    private OrderCinemaRelationMapper orderCinemaRelationMapper;*/


    @Override
    protected String[] slaveFieldNames() {
        return new String[]{
                orderTaskKeyName,
                advertingMaterialKeyName
//                , cinemaKeyName

        };
    }

    @Override
    protected FIELD onSlaveFieldItem(String field) {
        if (field.compareTo(orderTaskKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(orderTaskFieldName);
            _field.setItemClassName(OrderTask.class);
            _field.setItemMapper(orderTaskMapper);

            return _field;
        } if (field.compareTo(advertingMaterialKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(advertingMaterialFieldName);
            _field.setItemClassName(AdvertingMaterial.class);
            _field.setItemMapper(advertingMaterialMapper);
            // one many by peer
            _field.setItemRelationMapper(orderMaterialRelationMapper);
            _field.setItemRelationClassName(OrderMaterialRelation.class);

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


