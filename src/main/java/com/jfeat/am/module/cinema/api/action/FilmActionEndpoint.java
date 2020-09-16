package com.jfeat.am.module.cinema.api.action;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.module.cinema.services.biz.query.AdvertiserFilmQuery;
import com.jfeat.am.module.cinema.services.domain.service.FilmService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * Created on 2020/9/16 10:16 上午.
 *
 * @author Wen Hao
 */
@RestController

@Api("Film")
@RequestMapping("/api/crud/film/films")
public class FilmActionEndpoint {

    @Resource
    FilmService filmService;

    @ApiOperation(value = "创建广告计划时获取上映中或即将上映的影片")
    @GetMapping("/atCinema")
    public Tip listAtCinema(Page<Film> page, AdvertiserFilmQuery query) {
        return SuccessTip.create(filmService.listAtCinema(page, query));
    }
}
