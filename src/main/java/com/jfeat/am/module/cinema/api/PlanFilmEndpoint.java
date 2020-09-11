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
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanFilmDao;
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

import com.jfeat.am.module.cinema.services.domain.service.PlanFilmService;
import com.jfeat.am.module.cinema.services.domain.model.PlanFilmRecord;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanFilm;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;
// ca_plan_film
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

@Api("PlanFilm")
@RequestMapping("/api/crud/planFilm/planFilms")
public class PlanFilmEndpoint {



@Resource
    PlanFilmService planFilmService;

@Resource
    QueryPlanFilmDao queryPlanFilmDao;

@BusinessLog(name = "PlanFilm", value = "create PlanFilm")
@Permission(PlanFilmPermission.PLANFILM_NEW)
@PostMapping
@ApiOperation(value = "新建 PlanFilm",response = PlanFilm.class)
public Tip createPlanFilm(@RequestBody PlanFilm entity){

        Integer affected=0;
        try{
                affected= planFilmService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(PlanFilmPermission.PLANFILM_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 PlanFilm",response = PlanFilm.class)
public Tip getPlanFilm(@PathVariable Long id){
                        return SuccessTip.create(planFilmService.queryMasterModel(queryPlanFilmDao, id));
            }

@BusinessLog(name = "PlanFilm", value = "update PlanFilm")
@Permission(PlanFilmPermission.PLANFILM_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 PlanFilm",response = PlanFilm.class)
public Tip updatePlanFilm(@PathVariable Long id,@RequestBody PlanFilm entity){
        entity.setId(id);
                return SuccessTip.create(planFilmService.updateMaster(entity));
            }

@BusinessLog(name = "PlanFilm", value = "delete PlanFilm")
@Permission(PlanFilmPermission.PLANFILM_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 PlanFilm")
public Tip deletePlanFilm(@PathVariable Long id){
                return SuccessTip.create(planFilmService.deleteMaster(id));
            }

@Permission(PlanFilmPermission.PLANFILM_VIEW)
@ApiOperation(value = "PlanFilm 列表信息",response = PlanFilmRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "planId", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "filmId", dataType = "Long") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryPlanFilms(Page<PlanFilmRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                                        @RequestParam(name = "planId", required = false) Long planId,
                                                                                                                                        @RequestParam(name = "filmId", required = false) Long filmId,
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

    PlanFilmRecord record = new PlanFilmRecord();
                                                                                    record.setId(id);
                                                                                                record.setPlanId(planId);
                                                                                                record.setFilmId(filmId);
                    page.setRecords(queryPlanFilmDao.findPlanFilmPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
