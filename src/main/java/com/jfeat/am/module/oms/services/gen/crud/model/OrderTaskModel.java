package com.jfeat.am.module.oms.services.gen.crud.model;

import com.jfeat.am.module.oms.services.biz.vo.AdvertingMaterialVO;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskSchedule;
import com.jfeat.am.module.oms.services.gen.persistence.model.TaskFile;

import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskModel extends OrderTask {

    private List<OrderTaskHistory> orderTaskHistorys;

    private List<OrderTaskSchedule> orderTaskSchedules;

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

    //广告素材
    /**
     * 素材
     */
    private List<AdvertingMaterialVO> advertingMaterialVOS;

    //影院信息
    /**
     * 影院名称
     */
    private String cinemaName;

    /**
     * 影院详细地址
     */
    private String cinemaAddress;

    /**
     * 影院城市
     */
    private String city;

    /**
     * 影院联系人
     */
    private String contactName;

    /**
     * 影院联系人电话
     */
    private String contact;

    //影片信息
    /**
     * 影片名称
     */
    private String filmName;

    /**
     * 影片封面
     */
    private String cover;

    /**
     * 影片封面
     */
    private List<TaskFile> files;




    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public List<OrderTaskHistory> getOrderTaskHistorys() {
        return orderTaskHistorys;
    }

    public void setOrderTaskHistorys(List<OrderTaskHistory> orderTaskHistorys) {
        this.orderTaskHistorys = orderTaskHistorys;
    }

    public List<OrderTaskSchedule> getOrderTaskSchedules() {
        return orderTaskSchedules;
    }

    public void setOrderTaskSchedules(List<OrderTaskSchedule> orderTaskSchedules) {
        this.orderTaskSchedules = orderTaskSchedules;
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

    public List<AdvertingMaterialVO> getAdvertingMaterialVOS() {
        return advertingMaterialVOS;
    }

    public void setAdvertingMaterialVOS(List<AdvertingMaterialVO> advertingMaterialVOS) {
        this.advertingMaterialVOS = advertingMaterialVOS;
    }

    public String getCinemaAddress() {
        return cinemaAddress;
    }

    public void setCinemaAddress(String cinemaAddress) {
        this.cinemaAddress = cinemaAddress;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<TaskFile> getFiles() {
        return files;
    }

    public void setFiles(List<TaskFile> files) {
        this.files = files;
    }
}
