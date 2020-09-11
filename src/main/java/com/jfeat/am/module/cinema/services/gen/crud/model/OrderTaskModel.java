package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;

import java.util.Date;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskModel extends OrderTask{

    /**
     * 影院名称
     */
    private String cinemaName;

    /**
     * 影片名称
     */
    private String filmName;

    private Date filmStartDate;

    private Date filmEndDate;

    private Integer round;

    private Integer duration;

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }

    public Date getFilmStartDate() {
        return filmStartDate;
    }

    public void setFilmStartDate(Date filmStartDate) {
        this.filmStartDate = filmStartDate;
    }

    public Date getFilmEndDate() {
        return filmEndDate;
    }

    public void setFilmEndDate(Date filmEndDate) {
        this.filmEndDate = filmEndDate;
    }

    public Integer getRound() {
        return round;
    }

    public void setRound(Integer round) {
        this.round = round;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
