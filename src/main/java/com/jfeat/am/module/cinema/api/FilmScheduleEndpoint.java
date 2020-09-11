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
import com.jfeat.am.module.cinema.services.domain.dao.QueryFilmScheduleDao;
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

import com.jfeat.am.module.cinema.services.domain.service.FilmScheduleService;
import com.jfeat.am.module.cinema.services.domain.model.FilmScheduleRecord;
import com.jfeat.am.module.cinema.services.gen.persistence.model.FilmSchedule;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;
// ca_film_schedule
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

@Api("FilmSchedule")
@RequestMapping("/api/crud/filmSchedule/filmSchedules")
public class FilmScheduleEndpoint {



@Resource
    FilmScheduleService filmScheduleService;

@Resource
    QueryFilmScheduleDao queryFilmScheduleDao;

@BusinessLog(name = "FilmSchedule", value = "create FilmSchedule")
@Permission(FilmSchedulePermission.FILMSCHEDULE_NEW)
@PostMapping
@ApiOperation(value = "新建 FilmSchedule",response = FilmSchedule.class)
public Tip createFilmSchedule(@RequestBody FilmSchedule entity){

        Integer affected=0;
        try{
                affected= filmScheduleService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(FilmSchedulePermission.FILMSCHEDULE_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 FilmSchedule",response = FilmSchedule.class)
public Tip getFilmSchedule(@PathVariable Long id){
                        return SuccessTip.create(filmScheduleService.queryMasterModel(queryFilmScheduleDao, id));
            }

@BusinessLog(name = "FilmSchedule", value = "update FilmSchedule")
@Permission(FilmSchedulePermission.FILMSCHEDULE_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 FilmSchedule",response = FilmSchedule.class)
public Tip updateFilmSchedule(@PathVariable Long id,@RequestBody FilmSchedule entity){
        entity.setId(id);
                return SuccessTip.create(filmScheduleService.updateMaster(entity));
            }

@BusinessLog(name = "FilmSchedule", value = "delete FilmSchedule")
@Permission(FilmSchedulePermission.FILMSCHEDULE_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 FilmSchedule")
public Tip deleteFilmSchedule(@PathVariable Long id){
                return SuccessTip.create(filmScheduleService.deleteMaster(id));
            }

@Permission(FilmSchedulePermission.FILMSCHEDULE_VIEW)
@ApiOperation(value = "FilmSchedule 列表信息",response = FilmScheduleRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "orgId", dataType = "Long"),
                                                                                            @ApiImplicitParam(name = "orgTag", dataType = "String"),
                                                                                                    @ApiImplicitParam(name = "filmId", dataType = "Long"),
                                                                                            @ApiImplicitParam(name = "filmName", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "manufactureAreas", dataType = "String"),
                                                                                    @ApiImplicitParam(name = "producer", dataType = "String"),
                                                                                                            @ApiImplicitParam(name = "filmStartTime", dataType = "Date"),
                                                                                                            @ApiImplicitParam(name = "filmEndTime", dataType = "Date"),
                                                                                    @ApiImplicitParam(name = "status", dataType = "String"),
                                                                                                    @ApiImplicitParam(name = "createdTime", dataType = "Date"),
                                                                                                    @ApiImplicitParam(name = "updateTime", dataType = "Date") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryFilmSchedules(Page<FilmScheduleRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                    @RequestParam(name = "orgId", required = false) Long orgId,
                                                                                                                                @RequestParam(name = "orgTag", required = false) String orgTag,
                                                                                                                                        @RequestParam(name = "filmId", required = false) Long filmId,
                                                                                                                                @RequestParam(name = "filmName", required = false) String filmName,
                                                                                                                                @RequestParam(name = "manufactureAreas", required = false) String manufactureAreas,
                                                                                                                        @RequestParam(name = "producer", required = false) String producer,
                                                                                                                                    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "filmStartTime", required = false) Date filmStartTime,
                                                                                                                                    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "filmEndTime", required = false) Date filmEndTime,
                                                                                                                        @RequestParam(name = "status", required = false) String status,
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

    FilmScheduleRecord record = new FilmScheduleRecord();
                                                                                    record.setId(id);
                                                                                                if (META.enabledSaaS()) {
                record.setOrgId(JWTKit.getOrgId());
            }
                                                                                                record.setOrgTag(orgTag);
                                                                                                record.setFilmId(filmId);
                                                                                                record.setFilmName(filmName);
                                                                                                record.setManufactureAreas(manufactureAreas);
                                                                                        record.setProducer(producer);
                                                                                                        record.setFilmStartTime(filmStartTime);
                                                                                                        record.setFilmEndTime(filmEndTime);
                                                                                        record.setStatus(status);
                                                                                                record.setCreatedTime(createdTime);
                                                                                                record.setUpdateTime(updateTime);
                    page.setRecords(queryFilmScheduleDao.findFilmSchedulePage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
