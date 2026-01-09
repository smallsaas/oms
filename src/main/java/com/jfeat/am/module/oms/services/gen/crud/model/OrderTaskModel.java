package com.jfeat.am.module.oms.services.gen.crud.model;

import com.jfeat.am.module.oms.services.gen.persistence.model.TaskFile;

import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskHistory;

public class OrderTaskModel extends OrderTask {

    private List<OrderTaskHistory> orderTaskHistorys;

    // 广告计划

    // 广告素材

    // 影院信息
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

    // 影片信息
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
