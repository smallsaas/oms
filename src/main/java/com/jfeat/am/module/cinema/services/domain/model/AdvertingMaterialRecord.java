package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;

/**
 * Created by Code generator on 2020-09-11
 */
public class AdvertingMaterialRecord extends AdvertingMaterial {

    /**
     * 广告主名称
     */
    private String advertiserName;


    public String getAdvertiserName() {
        return advertiserName;
    }

    public void setAdvertiserName(String advertiserName) {
        this.advertiserName = advertiserName;
    }
    
}
