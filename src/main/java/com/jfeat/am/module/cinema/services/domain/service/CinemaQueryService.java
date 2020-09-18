package com.jfeat.am.module.cinema.services.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;

import java.util.List;

/**
 * Created on 2020/9/18 11:38 上午.
 * 电影院查询service
 * @author Wen Hao
 */
public interface CinemaQueryService extends IService<Cinema> {

    /**
     * 查询计划下所有影片
     * @param planId - 计划id
     * @return
     */
    List<Cinema> listCinemaByPlanId(Long planId);
}
