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


    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }



}
