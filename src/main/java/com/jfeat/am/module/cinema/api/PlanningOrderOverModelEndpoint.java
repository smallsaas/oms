package com.jfeat.am.module.cinema.api;


import com.jfeat.am.module.cinema.services.biz.vo.AdvertingCinemaVO;
import com.jfeat.am.module.cinema.services.domain.dao.QueryAdvertingPlanDao;
import com.jfeat.am.module.cinema.services.domain.dao.QueryAdvertiserDao;
import com.jfeat.am.module.cinema.services.domain.model.PlanningOrderRecord;
import com.jfeat.am.module.cinema.services.domain.service.PlanningOrderOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanningOrderModel;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.PlanningOrderMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;
import com.jfeat.crud.plus.META;
import com.jfeat.am.core.jwt.JWTKit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.dao.DuplicateKeyException;
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanningOrderDao;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import com.jfeat.am.module.log.annotation.BusinessLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import com.jfeat.crud.plus.CRUDObject;
import com.jfeat.am.module.cinema.api.permission.*;
import com.jfeat.am.common.annotation.Permission;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
// ca_order
// ca_order
// true
// ca_order_task

/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@RestController

@Api("Order")
@RequestMapping("/api/crud/order/orders")
public class PlanningOrderOverModelEndpoint {


    @Resource
    PlanningOrderOverModelService planningOrderOverModelService;

    @Resource
    QueryPlanningOrderDao queryPlanningOrderDao;

    @Resource
    QueryAdvertingPlanDao queryAdvertingPlanDao;

    @Resource
    QueryAdvertiserDao queryAdvertiserDao;

    @Resource
    PlanningOrderMapper planningOrderMapper;


    @BusinessLog(name = "Order", value = "查看 OrderModel")
    @Permission(OrderPermission.ORDER_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 Order", response = PlanningOrderModel.class)
    public Tip getOrder(@PathVariable Long id) {
        CRUDObject<PlanningOrderModel> entity = planningOrderOverModelService.retrieveMaster(id, null, null, null);
        if(entity!=null){
//            PlanningOrderModel query = planningOrderOverModelService.queryMasterModel(queryPlanningOrderDao,id);
            PlanningOrderModel query = queryPlanningOrderDao.queryMasterModel(id);
            entity.merge(new CRUDObject().from(query));
            PlanningOrderModel planningOrderModel = entity.toJavaObject(PlanningOrderModel.class);
            List<AdvertingCinemaVO> cinemas = Optional.ofNullable(planningOrderModel.getCinemas())
                    .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取影院信息异常!"));
            List<String> cities = cinemas.stream().map(AdvertingCinemaVO::getCity).distinct().collect(Collectors.toList());
            planningOrderModel.setCities(cities);
            return SuccessTip.create(planningOrderModel);
        } else {
            return SuccessTip.create();
        }
    }

    @BusinessLog(name = "Order", value = "create Order")
    @Permission(OrderPermission.ORDER_NEW)
    @PostMapping
    @ApiOperation(value = "新建 Order", response = PlanningOrderModel.class)
    public Tip createOrder(@Validated @RequestBody PlanningOrderModel entity) {

        Integer affected = 0;
        try {
            affected = planningOrderOverModelService.createMaster(entity, null, null, null);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @BusinessLog(name = "Order", value = "update Order")
    @Permission(OrderPermission.ORDER_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 Order", response = PlanningOrderModel.class)
    public Tip updateOrder(@PathVariable Long id, @RequestBody PlanningOrderModel entity) {
        entity.setId(id);
        return SuccessTip.create(planningOrderMapper.updateById(entity));
    }

    @BusinessLog(name = "Order", value = "delete Order")
    @Permission(OrderPermission.ORDER_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 Order")
    public Tip deleteOrder(@PathVariable Long id) {
        return SuccessTip.create(planningOrderOverModelService.deleteMaster(id));
    }

    @Permission(OrderPermission.ORDER_VIEW)
    @ApiOperation(value = "Order 列表信息", response = PlanningOrderRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "orgId", dataType = "Long"),
            @ApiImplicitParam(name = "orgTag", dataType = "String"),
            @ApiImplicitParam(name = "planId", dataType = "Long"),
            @ApiImplicitParam(name = "orderNumber", dataType = "String"),
            @ApiImplicitParam(name = "fee", dataType = "BigDecimal"),
            @ApiImplicitParam(name = "status", dataType = "String"),
            @ApiImplicitParam(name = "advertiserId", dataType = "Long"),
            @ApiImplicitParam(name = "assistantId", dataType = "Long"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryOrders(Page<PlanningOrderRecord> page,
                           @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                           @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                           @RequestParam(name = "search", required = false) String search,
                           @RequestParam(name = "id", required = false) Long id,
                           @RequestParam(name = "orgId", required = false) Long orgId,
                           @RequestParam(name = "orgTag", required = false) String orgTag,
                           @RequestParam(name = "planId", required = false) Long planId,
                           @RequestParam(name = "advertingName", required = false) String advertingName,
                           @RequestParam(name = "orderNumber", required = false) String orderNumber,
                           @RequestParam(name = "fee", required = false) BigDecimal fee,
                           @DateTimeFormat(pattern="yyyy-MM-dd")
                           @RequestParam(name = "createTime", required = false) Date createTime[],
                           @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                               @RequestParam(name = "releaseStartTime", required = false) Date releaseStartTime,
                           @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                               @RequestParam(name = "releaseEndTime", required = false) Date releaseEndTime,
                           @RequestParam(name = "status", required = false) String status,
                           @RequestParam(name = "advertiserId", required = false) Long advertiserId,
                           @RequestParam(name = "assistantId", required = false) Long assistantId,
                           /*@DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                               @RequestParam(name = "createdTime", required = false) Date createdTime,*/
                           @RequestParam(name = "orderBy", required = false) String orderBy,
                           @RequestParam(name = "sort", required = false) String sort) {
        if (orderBy != null && orderBy.length() > 0) {
            if (sort != null && sort.length() > 0) {
                String pattern = "(ASC|DESC|asc|desc)";
                if (!sort.matches(pattern)) {
                    throw new BusinessException(BusinessCode.BadRequest.getCode(), "sort must be ASC or DESC");//此处异常类型根据实际情况而定
                }
            } else {
                sort = "ASC";
            }
            orderBy = "`" + orderBy + "`" + " " + sort;
        }
        page.setCurrent(pageNum);
        page.setSize(pageSize);

        PlanningOrderRecord record = new PlanningOrderRecord();
        record.setId(id);
        if (META.enabledSaaS()) {
            record.setOrgId(JWTKit.getOrgId());
        }
        record.setOrgTag(orgTag);
        record.setPlanId(planId);
        record.setAdvertingName(advertingName);
        record.setOrderNumber(orderNumber);
        record.setFee(fee);
        record.setReleaseStartTime(releaseStartTime);
        record.setReleaseEndTime(releaseEndTime);
        record.setStatus(status);
        record.setAdvertiserId(advertiserId);
        record.setAssistantId(assistantId);
        //**********************隔离相关***********************//
        Integer userType = JWTKit.getUserType();
        Long userId = JWTKit.getUserId();
        String bUserType = JWTKit.getBUserType();
        if(bUserType == "SYSTEM"){
            record.setOrgId(JWTKit.getOrgId());
        }

//        record.setCreatedTime(createdTime);
        if(createTime!=null && createTime.length==2){
            page.setRecords(queryPlanningOrderDao.findOrderPage(page, record, search, orderBy, createTime[0], createTime[1],userType,userId,bUserType));
        }else {
            page.setRecords(queryPlanningOrderDao.findOrderPage(page, record, search, orderBy, null, null,userType,userId,bUserType));
        }

        return SuccessTip.create(page);
    }
}
