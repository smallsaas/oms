package com.jfeat.am.module.oms.services.biz.query;

import com.jfeat.am.module.oms.services.gen.persistence.model.FilmSchedule;

public class FilmScheduleRequest extends FilmSchedule {
    private String cover;

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }
}
