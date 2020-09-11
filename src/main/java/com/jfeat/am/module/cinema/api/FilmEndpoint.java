package com.jfeat.am.module.cinema.api;
    
                                            
                    import com.jfeat.crud.plus.META;
import com.jfeat.am.core.jwt.JWTKit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.dao.DuplicateKeyException;
import com.jfeat.am.module.cinema.services.domain.dao.QueryFilmDao;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.request.Ids;
import com.jfeat.crud.base.tips.Tip;
import com.jfeat.am.module.log.annotation.BusinessLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import com.jfeat.crud.plus.CRUDObject;
import com.jfeat.am.module.cinema.api.permission.*;
import com.jfeat.am.common.annotation.Permission;
import java.math.BigDecimal;

import com.jfeat.am.module.cinema.services.domain.service.FilmService;
import com.jfeat.am.module.cinema.services.domain.model.FilmRecord;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Film;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;
// ca_film
// serviceOnly
// false
// ${cfg.slave1}

/**
 * <p>
 *  api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@RestController

@Api("Film")
@RequestMapping("/api/crud/film/films")
public class FilmEndpoint {



@Resource
    FilmService filmService;

@Resource
    QueryFilmDao queryFilmDao;

@BusinessLog(name = "Film", value = "create Film")
@Permission(FilmPermission.FILM_NEW)
@PostMapping
@ApiOperation(value = "新建 Film",response = Film.class)
public Tip createFilm(@RequestBody Film entity){

        Integer affected=0;
        try{
                affected= filmService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(FilmPermission.FILM_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 Film",response = Film.class)
public Tip getFilm(@PathVariable Long id){
                        return SuccessTip.create(filmService.queryMasterModel(queryFilmDao, id));
            }

@BusinessLog(name = "Film", value = "update Film")
@Permission(FilmPermission.FILM_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 Film",response = Film.class)
public Tip updateFilm(@PathVariable Long id,@RequestBody Film entity){
        entity.setId(id);
                return SuccessTip.create(filmService.updateMaster(entity));
            }

@BusinessLog(name = "Film", value = "delete Film")
@Permission(FilmPermission.FILM_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 Film")
public Tip deleteFilm(@PathVariable Long id){
                return SuccessTip.create(filmService.deleteMaster(id));
            }

@Permission(FilmPermission.FILM_VIEW)
@ApiOperation(value = "Film 列表信息",response = FilmRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "orgId", dataType = "Long"),
                                                                                            @ApiImplicitParam(name = "orgTag", dataType = "String"),
                                                                                    @ApiImplicitParam(name = "name", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "manufactureAreas", dataType = "String"),
                                                                                    @ApiImplicitParam(name = "cover", dataType = "String"),
                                                                                    @ApiImplicitParam(name = "producer", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "filmCode", dataType = "String"),
                                                                                                    @ApiImplicitParam(name = "createdTime", dataType = "Date"),
                                                                                                    @ApiImplicitParam(name = "updateTime", dataType = "Date") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryFilms(Page<FilmRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                    @RequestParam(name = "orgId", required = false) Long orgId,
                                                                                                                                @RequestParam(name = "orgTag", required = false) String orgTag,
                                                                                                                        @RequestParam(name = "name", required = false) String name,
                                                                                                                                @RequestParam(name = "manufactureAreas", required = false) String manufactureAreas,
                                                                                                                        @RequestParam(name = "cover", required = false) String cover,
                                                                                                                        @RequestParam(name = "producer", required = false) String producer,
                                                                                                                                @RequestParam(name = "filmCode", required = false) String filmCode,
                                                                                                                            @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "createdTime", required = false) Date createdTime,
                                                                                                                            @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "updateTime", required = false) Date updateTime,
        @RequestParam(name = "orderBy", required = false) String orderBy,
        @RequestParam(name = "sort", required = false)  String sort) {
                    if(orderBy!=null&&orderBy.length()>0){
        if(sort!=null&&sort.length()>0){
        String pattern = "(ASC|DESC|asc|desc)";
        if(!sort.matches(pattern)){
        throw new BusinessException(BusinessCode.BadRequest.getCode(), "sort must be ASC or DESC");//此处异常类型根据实际情况而定
        }
        }else{
        sort = "ASC";
        }
        orderBy = "`"+orderBy+"`" +" "+sort;
        }
        page.setCurrent(pageNum);
        page.setSize(pageSize);

    FilmRecord record = new FilmRecord();
                                                                                    record.setId(id);
                                                                                                if (META.enabledSaaS()) {
                record.setOrgId(JWTKit.getOrgId());
            }
                                                                                                record.setOrgTag(orgTag);
                                                                                        record.setName(name);
                                                                                                record.setManufactureAreas(manufactureAreas);
                                                                                        record.setCover(cover);
                                                                                        record.setProducer(producer);
                                                                                                record.setFilmCode(filmCode);
                                                                                                record.setCreatedTime(createdTime);
                                                                                                record.setUpdateTime(updateTime);
                    page.setRecords(queryFilmDao.findFilmPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
