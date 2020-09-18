package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanCinemaDao;
import com.jfeat.am.module.cinema.services.domain.service.CinemaQueryService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.CinemaMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * Created on 2020/9/18 11:38 上午.
 *
 * @author Wen Hao
 */
@Service
public class CinemaQueryServiceImpl extends ServiceImpl<CinemaMapper, Cinema> implements CinemaQueryService {

    @Resource
    QueryPlanCinemaDao queryPlanCinemaDao;

    @Override
    public List<Cinema> listCinemaByPlanId(Long planId) {
        return queryPlanCinemaDao.queryCinemaByPlanId(planId);
    }
}
