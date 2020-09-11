package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderModel extends PlanningOrder {

    /**
     * 计划编号
     */
    private String planNumber;

    /**
     * 广告名称
     */
    private String name;

    /**
     * 广告预算
     */
    private BigDecimal budget;

    /**
     * 广告类型
     */
    private String type;

    /**
     * 广告时长
     */
    private String duration;

    /**
     * 已选区域
     */
    private String district;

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

    public String getPlanNumber() {
        return planNumber;
    }

    public void setPlanNumber(String planNumber) {
        this.planNumber = planNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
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
}
