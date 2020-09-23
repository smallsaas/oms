package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.FilmSchedule;

/**
 * Created by Code generator on 2020-09-10
 */
public class FilmScheduleRecord extends FilmSchedule{

    /**
     * 影片封面
     */
    private String cover;

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }
}
