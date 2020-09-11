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
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanCinemaDao;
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

import com.jfeat.am.module.cinema.services.domain.service.PlanCinemaService;
import com.jfeat.am.module.cinema.services.domain.model.PlanCinemaRecord;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanCinema;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;
// ca_plan_cinema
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

@Api("PlanCinema")
@RequestMapping("/api/crud/planCinema/planCinemas")
public class PlanCinemaEndpoint {



@Resource
    PlanCinemaService planCinemaService;

@Resource
    QueryPlanCinemaDao queryPlanCinemaDao;

@BusinessLog(name = "PlanCinema", value = "create PlanCinema")
@Permission(PlanCinemaPermission.PLANCINEMA_NEW)
@PostMapping
@ApiOperation(value = "新建 PlanCinema",response = PlanCinema.class)
public Tip createPlanCinema(@RequestBody PlanCinema entity){

        Integer affected=0;
        try{
                affected= planCinemaService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(PlanCinemaPermission.PLANCINEMA_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 PlanCinema",response = PlanCinema.class)
public Tip getPlanCinema(@PathVariable Long id){
                        return SuccessTip.create(planCinemaService.queryMasterModel(queryPlanCinemaDao, id));
            }

@BusinessLog(name = "PlanCinema", value = "update PlanCinema")
@Permission(PlanCinemaPermission.PLANCINEMA_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 PlanCinema",response = PlanCinema.class)
public Tip updatePlanCinema(@PathVariable Long id,@RequestBody PlanCinema entity){
        entity.setId(id);
                return SuccessTip.create(planCinemaService.updateMaster(entity));
            }

@BusinessLog(name = "PlanCinema", value = "delete PlanCinema")
@Permission(PlanCinemaPermission.PLANCINEMA_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 PlanCinema")
public Tip deletePlanCinema(@PathVariable Long id){
                return SuccessTip.create(planCinemaService.deleteMaster(id));
            }

@Permission(PlanCinemaPermission.PLANCINEMA_VIEW)
@ApiOperation(value = "PlanCinema 列表信息",response = PlanCinemaRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "planId", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "cinemaId", dataType = "Long") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryPlanCinemas(Page<PlanCinemaRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                                        @RequestParam(name = "planId", required = false) Long planId,
                                                                                                                                        @RequestParam(name = "cinemaId", required = false) Long cinemaId,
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

    PlanCinemaRecord record = new PlanCinemaRecord();
                                                                                    record.setId(id);
                                                                                                record.setPlanId(planId);
                                                                                                record.setCinemaId(cinemaId);
                    page.setRecords(queryPlanCinemaDao.findPlanCinemaPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
