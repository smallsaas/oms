package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;

import java.util.Date;

public class AdvertiserRecord extends Advertiser {

    /**
     *历史广告订单
     */
    private Integer countHistoryOrder;

    /**
     *最近登录时间
     */
    private Date recentLogin;

    public Integer getCountHistoryOrder() {
        return countHistoryOrder;
    }

    public void setCountHistoryOrder(Integer countHistoryOrder) {
        this.countHistoryOrder = countHistoryOrder;
    }

    public Date getRecentLogin() {
        return recentLogin;
    }

    public void setRecentLogin(Date recentLogin) {
        this.recentLogin = recentLogin;
    }
}
