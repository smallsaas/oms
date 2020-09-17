package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.*;

import java.util.List;


/**
 * Created by Code generator on 2020-09-10
 */
public class PlanningOrderModel extends PlanningOrder {

//  广告计划
    /**
     * 计划单号
     */
    private String planNumber;

    /**
     * 广告名称
     */
    private String advertingName;

    /**
     * 广告类型
     */
    private String type;

    /**
     * 广告投放类型
     */
    private String releaseType;

    /**
     * 广告时长
     */
    private String duration;

    /**
     * 广告播放时间段
     */
    private String timeSlot;

//  广告主信息
    /**
     * 广告主公司名称
     */
    private String companyName;

    /**
     * 广告主名字
     */
    private String contactName;

    /**
     * 广告主联系电话
     */
    private String contactPhone;

    /**
     * 广告主地址
     */
    private String address;

    /**
     * 素材
     */
    private List<AdvertingMaterial> materials;

    /**
     * 电影院
     */
//    private List<Cinema> cinemas;

    /**
     * 店小二
     */
    private String assistantName;

    /**
     * 电影名称
     */
    private String filmName;

    /**
     * 覆盖院线
     */
    private Integer cinemaCount;


    /**
     * 场次
     */
    private Integer round;


    public List<AdvertingMaterial> getMaterials() {
        return materials;
    }

    public void setMaterials(List<AdvertingMaterial> materials) {
        this.materials = materials;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public Integer getCinemaCount() {
        return cinemaCount;
    }

    public void setCinemaCount(Integer cinemaCount) {
        this.cinemaCount = cinemaCount;
    }


    public Integer getRound() {
        return round;
    }

    public void setRound(Integer round) {
        this.round = round;
    }

    public String getPlanNumber() {
        return planNumber;
    }

    public void setPlanNumber(String planNumber) {
        this.planNumber = planNumber;
    }

    public String getAdvertingName() {
        return advertingName;
    }

    public void setAdvertingName(String advertingName) {
        this.advertingName = advertingName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getReleaseType() {
        return releaseType;
    }

    public void setReleaseType(String releaseType) {
        this.releaseType = releaseType;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

/*    public List<Cinema> getCinemas() {
        return cinemas;
    }

    public void setCinemas(List<Cinema> cinemas) {
        this.cinemas = cinemas;
    }*/

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }
}
