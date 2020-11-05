package com.jfeat.am.module.cinema.services.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.model.TaskFile;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskRecord extends OrderTask{

    /**
     * 总订单编号
     */
    private String orderNumber;

    /**
     * 电影名称
     */
    private String filmName;

    /**
     * 影片封面
     */
    private String filmCover;

    /**
     * 电影院名称
     */
    private String cinemaName;

    /**
     * 电影院详细地址
     */
    private String cinemaAddress;

    /**
     * 商务名称
     */
    private String assistantName;

    /**
     *  商务电话
     */
    private String assistantPhone ;

    private String contactName;
    private String contact;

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

    public String getAssistantPhone() {
        return assistantPhone;
    }

    public void setAssistantPhone(String assistantPhone) {
        this.assistantPhone = assistantPhone;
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

    public String getFilmCover() {
        return filmCover;
    }

    public void setFilmCover(String filmCover) {
        this.filmCover = filmCover;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }


    public String getCinemaAddress() {
        return cinemaAddress;
    }

    public void setCinemaAddress(String cinemaAddress) {
        this.cinemaAddress = cinemaAddress;
    }

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

}
