package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningMaterial;

import java.math.BigDecimal;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class AdvertingPlanModel extends AdvertingPlan{

    /**
     * 已选影院
     */
    private List<Cinema> cinemas;

    /**
     * 已选电影
     */
    private List<Film> films;

    /**
     * 已选素材
     */
    private List<PlanningMaterial> materials;

    /**
     * 广告主名称
     */
    private String contactName;

    /**
     * 广告主联系方式
     */
    private String contactPhone;

    /**
     * 广告主公司名
     */
    private String companyName;

    /**
     * 广告主地址
     */
    private String address;

    /**
     * 店小二
     */
    private String assistantName;

    /**
     * 总订单编号
     */
    private String orderNumber;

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

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    public List<PlanningMaterial> getMaterials() {
        return materials;
    }

    public void setMaterials(List<PlanningMaterial> materials) {
        this.materials = materials;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
}
