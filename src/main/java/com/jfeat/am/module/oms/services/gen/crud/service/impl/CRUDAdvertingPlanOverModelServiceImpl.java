package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.*;
import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
import com.jfeat.am.module.oms.services.gen.crud.model.AdvertingPlanModel;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDAdvertingPlanOverModelService;
import com.jfeat.am.module.oms.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.oms.services.gen.persistence.dao.AdvertingPlanMapper;
import com.jfeat.am.module.oms.services.gen.persistence.dao.PlanCinemaMapper;
import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanCinema;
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
 * CRUDAdvertingPlanService
 *
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDAdvertingPlanOverModelServiceImpl extends CRUDServiceOverModelImpl<AdvertingPlan, AdvertingPlanModel> implements CRUDAdvertingPlanOverModelService {


    @Resource
    protected AdvertingPlanMapper advertingPlanMapper;


    @Override
    protected BaseMapper<AdvertingPlan> getMasterMapper() {
        return advertingPlanMapper;
    }

    @Override
    protected Class<AdvertingPlan> masterClassName() {
        return AdvertingPlan.class;
    }

    @Override
    protected Class<AdvertingPlanModel> modelClassName() {
        return AdvertingPlanModel.class;
    }

    @Resource
    private CinemaMapper cinemaMapper;

    private final static String cinemaFieldName = "ca_plan_cinema::plan_id:cinema_id";

    private final static String cinemaKeyName = "cinemas";


    // relation mapper (one many peer)
    @Resource
    private PlanCinemaMapper planCinemaMapper;




    @Resource
    private AdvertingMaterialMapper advertingMaterialMapper;

    private final static String advertingMaterialFieldName = "ca_plan_material::plan_id:material_id";

    private final static String advertingMaterialKeyName = "advertingMaterials";


    // relation mapper (one many peer)
//    @Resource
//    private PlanMaterialMapper planMaterialMapper;



    @Override
    protected String[] slaveFieldNames() {
        return new String[]{
                cinemaKeyName

                ,advertingMaterialKeyName

        };
    }

    @Override
    protected FIELD onSlaveFieldItem(String field) {



        if (field.compareTo(cinemaKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(cinemaFieldName);
            _field.setItemClassName(Cinema.class);
            _field.setItemMapper(cinemaMapper);
            // one many by peer
            _field.setItemRelationMapper(planCinemaMapper);
            _field.setItemRelationClassName(PlanCinema.class);

            return _field;
        }




/*
        else if (field.compareTo(advertingMaterialKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(advertingMaterialFieldName);
            _field.setItemClassName(AdvertingMaterial.class);
            _field.setItemMapper(advertingMaterialMapper);
            // one many by peer
            _field.setItemRelationMapper(planMaterialMapper);
            _field.setItemRelationClassName(PlanMaterial.class);

            return _field;
        }
*/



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





    /*@Resource
    private PlanCinemaMapper planCinemaMapper;
    private final static String planCinemaFieldName = "plan_id";

    private final static String planCinemaKeyName = "planCinemas";


    @Resource
    private PlanFilmMapper planFilmMapper;
    private final static String planFilmFieldName = "plan_id";

    private final static String planFilmKeyName = "planFilms";


    @Resource
    private AdvertingMaterialMapper advertingMaterialMapper;
    private final static String planMaterialFieldName = "plan_id";

    private final static String planMaterialKeyName = "planMaterials";


    @Override
    protected String[] slaveFieldNames() {
        return new String[]{
                planCinemaKeyName

                , planFilmKeyName

                , planMaterialKeyName

        };
    }

    @Override
    protected FIELD onSlaveFieldItem(String field) {
        if (field.compareTo(planCinemaKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(planCinemaFieldName);
            _field.setItemClassName(PlanCinema.class);
            _field.setItemMapper(planCinemaMapper);

            return _field;
        } else if (field.compareTo(planFilmKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(planFilmFieldName);
            _field.setItemClassName(PlanFilm.class);
            _field.setItemMapper(planFilmMapper);

            return _field;
        } else if (field.compareTo(planMaterialKeyName) == 0) {
            FIELD _field = new FIELD();
            _field.setItemKeyName(field);
            _field.setItemFieldName(planMaterialFieldName);
            _field.setItemClassName(AdvertingMaterial.class);
            _field.setItemMapper(advertingMaterialMapper);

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
    }*/


}


