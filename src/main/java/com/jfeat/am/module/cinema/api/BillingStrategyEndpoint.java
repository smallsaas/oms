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
import com.jfeat.am.module.cinema.services.domain.dao.QueryBillingStrategyDao;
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

import com.jfeat.am.module.cinema.services.domain.service.*;
import com.jfeat.am.module.cinema.services.domain.model.BillingStrategyRecord;
import com.jfeat.am.module.cinema.services.gen.persistence.model.BillingStrategy;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 *  api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-16
 */
@RestController

@Api("BillingStrategy")
@RequestMapping("/api/crud/billingStrategy/billingStrategyies")
public class BillingStrategyEndpoint {

@Resource
            BillingStrategyService billingStrategyService;



@Resource
    QueryBillingStrategyDao queryBillingStrategyDao;

@BusinessLog(name = "BillingStrategy", value = "create BillingStrategy")
@Permission(BillingStrategyPermission.BILLINGSTRATEGY_NEW)
@PostMapping
@ApiOperation(value = "新建 BillingStrategy",response = BillingStrategy.class)
public Tip createBillingStrategy(@RequestBody BillingStrategy entity){

        Integer affected=0;
        try{
                affected= billingStrategyService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(BillingStrategyPermission.BILLINGSTRATEGY_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 BillingStrategy",response = BillingStrategy.class)
public Tip getBillingStrategy(@PathVariable Long id){
                        return SuccessTip.create(billingStrategyService.queryMasterModel(queryBillingStrategyDao, id));
            }

@BusinessLog(name = "BillingStrategy", value = "update BillingStrategy")
@Permission(BillingStrategyPermission.BILLINGSTRATEGY_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 BillingStrategy",response = BillingStrategy.class)
public Tip updateBillingStrategy(@PathVariable Long id,@RequestBody BillingStrategy entity){
        entity.setId(id);
                return SuccessTip.create(billingStrategyService.updateMaster(entity));
            }

@BusinessLog(name = "BillingStrategy", value = "delete BillingStrategy")
@Permission(BillingStrategyPermission.BILLINGSTRATEGY_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 BillingStrategy")
public Tip deleteBillingStrategy(@PathVariable Long id){
                return SuccessTip.create(billingStrategyService.deleteMaster(id));
            }

@Permission(BillingStrategyPermission.BILLINGSTRATEGY_VIEW)
@ApiOperation(value = "BillingStrategy 列表信息",response = BillingStrategyRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                            @ApiImplicitParam(name = "cityLevel", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "boxOffice", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "timeSlot", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "price", dataType = "BigDecimal"),
                                                                                                    @ApiImplicitParam(name = "retailPrice", dataType = "BigDecimal"),
                                                                                                    @ApiImplicitParam(name = "createTime", dataType = "Date"),
                                                                                                    @ApiImplicitParam(name = "updateTime", dataType = "Date") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryBillingStrategyies(Page<BillingStrategyRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                                @RequestParam(name = "cityLevel", required = false) String cityLevel,
                                                                                                                                @RequestParam(name = "boxOffice", required = false) String boxOffice,
                                                                                                                                @RequestParam(name = "timeSlot", required = false) String timeSlot,
                                                                                                                                @RequestParam(name = "price", required = false) BigDecimal price,
                                                                                                                                        @RequestParam(name = "retailPrice", required = false) BigDecimal retailPrice,
                                                                                                                            @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "createTime", required = false) Date createTime,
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

    BillingStrategyRecord record = new BillingStrategyRecord();
                                                                                    record.setId(id);
                                                                                                record.setCityLevel(cityLevel);
                                                                                                record.setBoxOffice(boxOffice);
                                                                                                record.setTimeSlot(timeSlot);
                                                                                        record.setPrice(price);
                                                                                                record.setRetailPrice(retailPrice);
                                                                                                record.setCreateTime(createTime);
                                                                                                record.setUpdateTime(updateTime);
                    page.setRecords(queryBillingStrategyDao.findBillingStrategyPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
