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
     * 广告计划编号
     */
    private String planNumber;

    /**
     * 广告时长
     */
    private String duration;

    /**
     * 店小二名称
     */
    private String assistantName;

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

    public String getPlanNumber() {
        return planNumber;
    }

    public void setPlanNumber(String planNumber) {
        this.planNumber = planNumber;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }
}
