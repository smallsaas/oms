package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskRecord extends OrderTask{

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


}
