package com.jfeat.am.module.oms.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.*;
import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingPlan;

import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class AdvertingPlanModel extends AdvertingPlan {

    /**
     * 已选影院
     */
    private List<Cinema> cinemas;

    private List<String> cities;

    /**
     * 已选素材
     */
    private List<AdvertingMaterial> advertingMaterials;

    /**
     * 广告主名称
     */
    private String advertiserName;

    /**
     * 广告主联系方式
     */
//    private String contactPhone;

    /**
     * 广告主公司名
     */
//    private String companyName;

    /**
     * 广告主地址
     */
//    private String address;

    /**
     * 店小二
     */
    private String assistantName;

    /**
     * 总订单编号
     */
    private String orderNumber;

    /**
     * 指定电影名称
     */
    private String filmName;
    /**
     * 指定电影封面
     */
    private String cover;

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

    public List<Cinema> getCinemas() {
        return cinemas;
    }

    public void setCinemas(List<Cinema> cinemas) {
        this.cinemas = cinemas;
    }

    public List<AdvertingMaterial> getAdvertingMaterials() {
        return advertingMaterials;
    }

    public void setAdvertingMaterials(List<AdvertingMaterial> advertingMaterials) {
        this.advertingMaterials = advertingMaterials;
    }

    public String getAdvertiserName() {
        return advertiserName;
    }

    public void setAdvertiserName(String advertiserName) {
        this.advertiserName = advertiserName;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }

    public Integer getCinemaCount() {
        return cinemaCount;
    }

    public void setCinemaCount(Integer cinemaCount) {
        this.cinemaCount = cinemaCount;
    }

    public Float getFee() {
        return fee;
    }

    public void setFee(Float fee) {
        this.fee = fee;
    }

    public Integer getRound() {
        return round;
    }

    public void setRound(Integer round) {
        this.round = round;
    }

    public List<String> getCities() {
        return cities;
    }

    public void setCities(List<String> cities) {
        this.cities = cities;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }
}
