package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;

import java.util.Date;

/**
 * Created by Code generator on 2020-09-10
 */
public class PlanningOrderRecord extends PlanningOrder {

    /**
     * 广告名称
     */
    private String name;

    /**
     * 广告时长
     */
    private String duration;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}
