package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.*;

import java.util.List;


/**
 * Created by Code generator on 2020-09-10
 */
public class PlanningOrderModel extends PlanningOrder {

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
    private List<AdvertingMaterial> materials;


    /**
     * 店小二
     */
    private String assistantName;

    /**
     * 覆盖院线
     */
    private Integer cinemaCount;


    /**
     * 场次
     */
    private Integer round;

    public AdvertingPlan getAdvertingPlan() {
        return advertingPlan;
    }

    public void setAdvertingPlan(AdvertingPlan advertingPlan) {
        this.advertingPlan = advertingPlan;
    }

    public Advertiser getAdvertiser() {
        return advertiser;
    }

    public void setAdvertiser(Advertiser advertiser) {
        this.advertiser = advertiser;
    }

    public List<AdvertingMaterial> getMaterials() {
        return materials;
    }

    public void setMaterials(List<AdvertingMaterial> materials) {
        this.materials = materials;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public Integer getCinemaCount() {
        return cinemaCount;
    }

    public void setCinemaCount(Integer cinemaCount) {
        this.cinemaCount = cinemaCount;
    }


    public Integer getRound() {
        return round;
    }

    public void setRound(Integer round) {
        this.round = round;
    }
}
