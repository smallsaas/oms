package com.jfeat.am.module.cinema.services.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;

import java.util.Date;

/**
 * Created by Code generator on 2020-09-10
 */
public class PlanningOrderRecord extends PlanningOrder {

    /**
     * 广告名称
     */
    private String advertingName;

    /**
     * 广告计划编号
     */
    private String planNumber;

    /**
     * 广告计划申请时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    /**
     * 广告时长
     */
    private String duration;

    /**
     * 店小二名称
     */
    private String assistantName;

    /**
     * 广告投放区域
     */
    private String cinemaCity;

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

    public Date getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public String getCinemaCity() {
        return cinemaCity;
    }

    public void setCinemaCity(String cinemaCity) {
        this.cinemaCity = cinemaCity;
    }

    public String getAdvertingName() {
        return advertingName;
    }

    public void setAdvertingName(String advertingName) {
        this.advertingName = advertingName;
    }
}
