package com.jfeat.am.module.cinema.services.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;

import java.util.Date;

/**
 * Created by Code generator on 2020-09-10
 */
public class AdvertingPlanRecord extends AdvertingPlan{

    /**
     * 广告主名字
     */
    private String advertiserName;

    /**
     * 销售助理
     */
    private String assistantName;


    /**
     * 广告投放区域
     */
    private String cinemaCity;


    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public String getAdvertiserName() {
        return advertiserName;
    }

    public void setAdvertiserName(String advertiserName) {
        this.advertiserName = advertiserName;
    }


    public String getCinemaCity() {
        return cinemaCity;
    }

    public void setCinemaCity(String cinemaCity) {
        this.cinemaCity = cinemaCity;
    }
}
