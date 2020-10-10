package com.jfeat.am.module.cinema.api;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.OrderTaskHistoryPermission;
import com.jfeat.am.module.cinema.services.domain.dao.QueryOrderTaskHistoryDao;
import com.jfeat.am.module.cinema.services.domain.model.OrderTaskHistoryRecord;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskHistoryService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskHistoryMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.log.annotation.BusinessLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@RestController

@Api("OrderTaskHistory")
@RequestMapping("/api/crud/orderTaskHistory/orderTaskHistories")
public class OrderTaskHistoryEndpoint {


    @Resource
    OrderTaskHistoryService orderTaskHistoryService;

    @Resource
    QueryOrderTaskHistoryDao queryOrderTaskHistoryDao;

    @Resource
    OrderTaskHistoryMapper orderTaskHistoryMapper;

    @BusinessLog(name = "OrderTaskHistory", value = "create OrderTaskHistory")
    @Permission(OrderTaskHistoryPermission.ORDERTASKHISTORY_NEW)
    @PostMapping
    @ApiOperation(value = "新建 OrderTaskHistory", response = OrderTaskHistory.class)
    public Tip createOrderTaskHistory(@RequestBody OrderTaskHistory entity) {

        Integer affected = 0;
        try {
            affected = orderTaskHistoryService.createMaster(entity);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @Permission(OrderTaskHistoryPermission.ORDERTASKHISTORY_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 OrderTaskHistory", response = OrderTaskHistory.class)
    public Tip getOrderTaskHistory(@PathVariable Long id) {
        return SuccessTip.create(orderTaskHistoryService.queryMasterModel(queryOrderTaskHistoryDao, id));
    }

   /* @BusinessLog(name = "OrderTaskHistory", value = "update OrderTaskHistory")
    @Permission(OrderTaskHistoryPermission.ORDERTASKHISTORY_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 OrderTaskHistory", response = OrderTaskHistory.class)
    public Tip updateOrderTaskHistory(@PathVariable Long id, @RequestBody OrderTaskHistory entity) {
        entity.setId(id);
        return SuccessTip.create(orderTaskHistoryMapper.updateById(entity));
    }*/

    @BusinessLog(name = "OrderTaskHistory", value = "delete OrderTaskHistory")
    @Permission(OrderTaskHistoryPermission.ORDERTASKHISTORY_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 OrderTaskHistory")
    public Tip deleteOrderTaskHistory(@PathVariable Long id) {
        return SuccessTip.create(orderTaskHistoryService.deleteMaster(id));
    }

    @Permission(OrderTaskHistoryPermission.ORDERTASKHISTORY_VIEW)
    @ApiOperation(value = "OrderTaskHistory 列表信息", response = OrderTaskHistoryRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "orderTaskId", dataType = "Long"),
            @ApiImplicitParam(name = "operator", dataType = "Long"),
            @ApiImplicitParam(name = "createdTime", dataType = "Date"),
            @ApiImplicitParam(name = "updateTime", dataType = "Date"),
            @ApiImplicitParam(name = "filmName", dataType = "String"),
            @ApiImplicitParam(name = "filmId", dataType = "Long"),
            @ApiImplicitParam(name = "from_filmStartDate", dataType = "Date"),
            @ApiImplicitParam(name = "from_filmEndDate", dataType = "Date"),
            @ApiImplicitParam(name = "to_filmStartDate", dataType = "Date"),
            @ApiImplicitParam(name = "to_filmEndDate", dataType = "Date"),
            @ApiImplicitParam(name = "fromDuration", dataType = "Integer"),
            @ApiImplicitParam(name = "toDuration", dataType = "Integer"),
            @ApiImplicitParam(name = "fromRound", dataType = "Integer"),
            @ApiImplicitParam(name = "toRound", dataType = "Integer"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryOrderTaskHistoryies(Page<OrderTaskHistoryRecord> page,
                                        @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                                        @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                                        @RequestParam(name = "search", required = false) String search,
                                        @RequestParam(name = "id", required = false) Long id,
                                        @RequestParam(name = "orderTaskId", required = false) Long orderTaskId,
                                        @RequestParam(name = "operator", required = false) Long operator,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "createdTime", required = false) Date createTime,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "updateTime", required = false) Date updateTime,
                                        @RequestParam(name = "filmName", required = false) String filmName,
                                        @RequestParam(name = "filmId", required = false) Long filmId,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "fromFilmStartDate", required = false) Date fromFilmStartDate,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "fromFilmEndDate", required = false) Date fromFilmEndDate,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "toFilmStartDate", required = false) Date toFilmStartDate,
                                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                        @RequestParam(name = "toFilmEndDate", required = false) Date toFilmEndDate,
                                        @RequestParam(name = "fromDuration", required = false) Integer fromDuration,
                                        @RequestParam(name = "toDuration", required = false) Integer toDuration,
                                        @RequestParam(name = "fromRound", required = false) Integer fromRound,
                                        @RequestParam(name = "toRound", required = false) Integer toRound,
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

        OrderTaskHistoryRecord record = new OrderTaskHistoryRecord();
        record.setId(id);
        record.setOrderTaskId(orderTaskId);
        record.setOperator(operator);
        record.setCreateTime(createTime);
        record.setUpdateTime(updateTime);
        record.setFilmName(filmName);
        record.setFilmId(filmId);
        record.setFromFilmStartDate(fromFilmStartDate);
        record.setFromFilmEndDate(fromFilmEndDate);
        record.setToFilmStartDate(toFilmStartDate);
        record.setToFilmEndDate(toFilmEndDate);
        record.setFromDuration(fromDuration);
        record.setToDuration(toDuration);
        record.setFromRound(fromRound);
        record.setToRound(toRound);
        page.setRecords(queryOrderTaskHistoryDao.findOrderTaskHistoryPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
    }
}
