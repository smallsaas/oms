package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;

/**
 * Created by Code generator on 2020-09-10
 */
public class AdvertingPlanRecord extends AdvertingPlan{

    /**
     * 广告主
     */
    private Advertiser advertiser;

    /**
     * 店小二
     */
    private String assistantName;

    public Advertiser getAdvertiser() {
        return advertiser;
    }

    public void setAdvertiser(Advertiser advertiser) {
        this.advertiser = advertiser;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }
}
