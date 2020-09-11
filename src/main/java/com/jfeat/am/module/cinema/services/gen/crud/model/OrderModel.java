package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.*;

import java.util.List;


/**
 * Created by Code generator on 2020-09-10
 */
public class OrderModel extends PlanningOrder {

    /**
     * 广告计划
     */
    private AdvertingPlan advertingPlan;

    /**
     * 广告主
     */
    private Advertiser advertiser;

    /**
     * 素材
     */
    private List<PlanningMaterial> materials;


    /**
     * 店小二
     */
    private String assistantName;

    /**
     * 覆盖院线
     */
    private Integer cinemaCount;

    /**
     * 预计总费用
     */
    private Float fee;

    /**
     * 场次
     */
    private Integer round;

}
