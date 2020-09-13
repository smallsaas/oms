package com.jfeat.am.module.cinema.services.gen.crud.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskSchedule;

import java.util.Date;
import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskModel extends OrderTask{

    private List<OrderTaskHistory> orderTaskHistorys;

    private List<OrderTaskSchedule> orderTaskSchedules;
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


}
