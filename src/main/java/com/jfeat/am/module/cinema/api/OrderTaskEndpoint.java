package com.jfeat.am.module.cinema.api;


import com.jfeat.am.module.cinema.services.domain.dao.QueryCinemaDao;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.model.CinemaModel;
import com.jfeat.am.module.cinema.services.gen.crud.model.PlanningOrderModel;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskMapper;
import com.jfeat.crud.plus.META;
import com.jfeat.am.core.jwt.JWTKit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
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
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.dao.DuplicateKeyException;
import com.jfeat.am.module.cinema.services.domain.dao.QueryOrderTaskDao;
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

import com.jfeat.am.module.cinema.services.domain.model.OrderTaskRecord;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderTaskModel;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
// ca_order_task
// ca_order_task
// true
// ca_order_task_schedule

/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@RestController

@Api("OrderTask")
@RequestMapping("/api/crud/orderTask/orderTasks")
public class OrderTaskEndpoint {


    @Resource
    OrderTaskOverModelService orderTaskService;

    @Resource
    QueryOrderTaskDao queryOrderTaskDao;

    @Resource
    QueryCinemaDao queryCinemaDao;

    @Resource
    OrderTaskMapper orderTaskMapper;

    @BusinessLog(name = "OrderTask", value = "create OrderTask")
    @Permission(OrderTaskPermission.ORDERTASK_NEW)
    @PostMapping
    @ApiOperation(value = "新建 OrderTask", response = OrderTaskModel.class)
    public Tip createOrderTask(@Validated @RequestBody OrderTaskModel entity) {

        Integer affected = 0;
        try {
            affected = orderTaskService.createMaster(entity, null, null, null);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @BusinessLog(name = "OrderTask", value = "查看 OrderTaskModel")
    @Permission(OrderTaskPermission.ORDERTASK_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 OrderTask", response = OrderTaskModel.class)
    public Tip getOrderTask(@PathVariable Long id) {
        CRUDObject<OrderTaskModel> entity = orderTaskService.retrieveMaster(id, null, null, null);
/*        OrderTaskModel orderTaskModel = entity.toJavaObject(OrderTaskModel.class);
        if(orderTaskModel.getCinemaId()!=null) {
            CinemaModel queryCinemaModel = queryCinemaDao.queryMasterModel(orderTaskModel.getCinemaId());
            orderTaskModel.setCinemaName(queryCinemaModel.getName());
        }*/

        if (entity != null) {
//            OrderTaskModel query = orderTaskService.queryMasterModel(queryOrderTaskDao,id);
            OrderTaskModel query = queryOrderTaskDao.queryMasterModel(id);
            entity.merge(new CRUDObject().from(query));
            OrderTaskModel orderTaskModel = entity.toJavaObject(OrderTaskModel.class);
            return SuccessTip.create(orderTaskModel);
        } else {
            return SuccessTip.create();
        }
    }

    @BusinessLog(name = "OrderTask", value = "update OrderTask")
    @Permission(OrderTaskPermission.ORDERTASK_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 OrderTask", response = OrderTaskModel.class)
    public Tip updateOrderTask(@PathVariable Long id, @RequestBody OrderTaskModel entity) {
        entity.setId(id);
        return SuccessTip.create(orderTaskService.updateOrderAndOrderTask(entity));
    }

    @BusinessLog(name = "OrderTask", value = "delete OrderTask")
    @Permission(OrderTaskPermission.ORDERTASK_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 OrderTask")
    public Tip deleteOrderTask(@PathVariable Long id) {
        return SuccessTip.create(orderTaskService.deleteMaster(id));
    }

//    @Permission(OrderTaskPermission.ORDERTASK_VIEW)
    @ApiOperation(value = "OrderTask 列表信息", response = OrderTaskRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "orgId", dataType = "Long"),
            @ApiImplicitParam(name = "orgTag", dataType = "String"),
            @ApiImplicitParam(name = "orderId", dataType = "Long"),
            @ApiImplicitParam(name = "taskNumber", dataType = "String"),
            @ApiImplicitParam(name = "cinemaId", dataType = "Long"),
            @ApiImplicitParam(name = "status", dataType = "String"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryOrderTasks(Page<OrderTaskRecord> page,
                               @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                               @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                               @RequestParam(name = "search", required = false) String search,
                               @RequestParam(name = "id", required = false) Long id,
                               @RequestParam(name = "orgId", required = false) Long orgId,
                               @RequestParam(name = "orgTag", required = false) String orgTag,
                               @RequestParam(name = "orderId", required = false) Long orderId,
                               @RequestParam(name = "taskNumber", required = false) String taskNumber,
                               @RequestParam(name = "cinemaName", required = false) String cinemaName,
                               @RequestParam(name = "orderNumber", required = false) String orderNumber,
                               @RequestParam(name = "cinemaId", required = false) Long cinemaId,
                               @RequestParam(name = "status", required = false) String status,
    //                           @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    //                               @RequestParam(name = "createdTime", required = false) Date createdTime,
                               @DateTimeFormat(pattern="yyyy-MM-dd")
                               @RequestParam(name = "createTime", required = false) Date createTime[],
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

        OrderTaskRecord record = new OrderTaskRecord();
        record.setId(id);
        if (META.enabledSaaS()) {
            record.setOrgId(JWTKit.getOrgId());
        }
        record.setOrgTag(orgTag);
        record.setPlanningOrderId(orderId);
        record.setTaskNumber(taskNumber);
        record.setCinemaId(cinemaId);
        record.setStatus(status);
        record.setCinemaName(cinemaName);
        record.setOrderNumber(orderNumber);

        //**********************隔离相关***********************//
        Integer userType = JWTKit.getUserType();
        Long userId = JWTKit.getUserId();
        String bUserType = JWTKit.getBUserType();
        if(bUserType == "SYSTEM"){
            record.setOrgId(JWTKit.getOrgId());
        }

//        record.setCreateTime(createdTime);
        if(createTime!=null && createTime.length==2) {
            page.setRecords(queryOrderTaskDao.findOrderTaskPage(page, record, search, orderBy,  createTime[0],  createTime[1],userType,userId,bUserType));
        }else{
            page.setRecords(queryOrderTaskDao.findOrderTaskPage(page, record, search, orderBy, null, null,userType,userId,bUserType));

        }

        return SuccessTip.create(page);
    }
}
