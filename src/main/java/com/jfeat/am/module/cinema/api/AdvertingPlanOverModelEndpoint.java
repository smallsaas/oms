package com.jfeat.am.module.cinema.api;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.core.jwt.JWTKit;
import com.jfeat.am.module.cinema.api.permission.AdvertingPlanPermission;
import com.jfeat.am.module.cinema.services.domain.dao.QueryAdvertingPlanDao;
import com.jfeat.am.module.cinema.services.domain.model.AdvertingPlanRecord;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingPlanOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.model.AdvertingPlanModel;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingPlanMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Cinema;
import com.jfeat.am.module.log.annotation.BusinessLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import com.jfeat.crud.plus.CRUDObject;
import com.jfeat.crud.plus.META;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;


/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@RestController

@Api("AdvertingPlan")
@RequestMapping("/api/crud/advertingPlan/advertingPlans")
public class AdvertingPlanOverModelEndpoint {


    @Resource
    AdvertingPlanOverModelService advertingPlanOverModelService;
//    AdvertingPlanOverModelService advertingPlanService;

    @Resource
    QueryAdvertingPlanDao queryAdvertingPlanDao;

    @Resource
    AdvertingPlanMapper advertingPlanMapper;

    @BusinessLog(name = "AdvertingPlan", value = "create AdvertingPlan")
    @Permission(AdvertingPlanPermission.ADVERTINGPLAN_NEW)
    @PostMapping
    @ApiOperation(value = "新建 AdvertingPlan", response = AdvertingPlanModel.class)
    public Tip createAdvertingPlan(@Validated @RequestBody AdvertingPlanModel entity) {

        Integer affected = 0;
        try {
            affected = advertingPlanOverModelService.createMaster(entity, null, null, null);

//            affected = advertingPlanService.createMaster(entity, null, null, null);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @BusinessLog(name = "AdvertingPlan", value = "查看 AdvertingPlanModel")
    @Permission(AdvertingPlanPermission.ADVERTINGPLAN_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 AdvertingPlan", response = AdvertingPlanModel.class)
    public Tip getAdvertingPlan(@PathVariable Long id) {
        CRUDObject<AdvertingPlanModel> entity = advertingPlanOverModelService.retrieveMaster(id, null, null, null);

        if(entity!=null) {
//            AdvertingPlanModel query = advertingPlanOverModelService.queryMasterModel(queryAdvertingPlanDao, id);
            AdvertingPlanModel query = queryAdvertingPlanDao.queryMasterModel(id);

            entity.merge(new CRUDObject().from(query));

            AdvertingPlanModel advertingPlanModel = entity.toJavaObject(AdvertingPlanModel.class);

            //投放地区去重
            List<Cinema> cinemas = Optional.ofNullable(advertingPlanModel.getCinemas())
                    .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取影院信息异常!"));
            List<String> cities = cinemas.stream().map(Cinema::getCity).distinct().collect(Collectors.toList());

            advertingPlanModel.setCities(cities);
            return SuccessTip.create(advertingPlanModel);
        } else {
            return SuccessTip.create();
        }
    }

    @BusinessLog(name = "AdvertingPlan", value = "update AdvertingPlan")
    @Permission(AdvertingPlanPermission.ADVERTINGPLAN_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 AdvertingPlan", response = AdvertingPlanModel.class)
    public Tip updateAdvertingPlan(@PathVariable Long id, @Validated @RequestBody AdvertingPlanModel entity) {
        entity.setId(id);
        return SuccessTip.create(advertingPlanMapper.updateById(entity));
//        return SuccessTip.create(advertingPlanService.updateMaster(entity, null, null, null));
    }

    @BusinessLog(name = "AdvertingPlan", value = "delete AdvertingPlan")
    @Permission(AdvertingPlanPermission.ADVERTINGPLAN_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 AdvertingPlan")
    public Tip deleteAdvertingPlan(@PathVariable Long id) {
        return SuccessTip.create(advertingPlanOverModelService.deleteMaster(id));
//        return SuccessTip.create(advertingPlanService.deleteMaster(id));
    }

    @Permission(AdvertingPlanPermission.ADVERTINGPLAN_VIEW)
    @ApiOperation(value = "AdvertingPlan 列表信息", response = AdvertingPlanRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "orgId", dataType = "Long"),
            @ApiImplicitParam(name = "orgTag", dataType = "String"),
            @ApiImplicitParam(name = "filmId", dataType = "Long"),
            @ApiImplicitParam(name = "advertiserId", dataType = "Long"),
            @ApiImplicitParam(name = "assistantId", dataType = "Long"),
            @ApiImplicitParam(name = "planNumber", dataType = "String"),
            @ApiImplicitParam(name = "name", dataType = "String"),
            @ApiImplicitParam(name = "budget", dataType = "BigDecimal"),
            @ApiImplicitParam(name = "timeSlot", dataType = "String"),
            @ApiImplicitParam(name = "releaseType", dataType = "String"),
            @ApiImplicitParam(name = "releaseStartTime", dataType = "Date"),
            @ApiImplicitParam(name = "releaseEndTime", dataType = "Date"),
            @ApiImplicitParam(name = "type", dataType = "String"),
            @ApiImplicitParam(name = "duration", dataType = "String"),
            @ApiImplicitParam(name = "district", dataType = "String"),
            @ApiImplicitParam(name = "createdTime", dataType = "Date"),
            @ApiImplicitParam(name = "updateTime", dataType = "Date"),
            @ApiImplicitParam(name = "applyTime", dataType = "Date"),
            @ApiImplicitParam(name = "note", dataType = "String"),
            @ApiImplicitParam(name = "status", dataType = "String"),
            @ApiImplicitParam(name = "reason", dataType = "String"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryAdvertingPlans(Page<AdvertingPlanRecord> page,
                                   @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                                   @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                                   @RequestParam(name = "search", required = false) String search,
                                   @RequestParam(name = "id", required = false) Long id,
                                   @RequestParam(name = "orgId", required = false) Long orgId,
                                   @RequestParam(name = "orgTag", required = false) String orgTag,
                                   @RequestParam(name = "filmId", required = false) Long filmId,
                                   @RequestParam(name = "advertiserId", required = false) Long advertiserId,
                                   @RequestParam(name = "assistantId", required = false) Long assistantId,
                                   @RequestParam(name = "planNumber", required = false) String planNumber,
                                   @RequestParam(name = "name", required = false) String name,
                                   @RequestParam(name = "budget", required = false) BigDecimal budget,
                                   @RequestParam(name = "timeSlot", required = false) String timeSlot,
                                   @RequestParam(name = "releaseType", required = false) String releaseType,
                                   @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                       @RequestParam(name = "releaseStartTime", required = false) Date releaseStartTime,
                                   @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                       @RequestParam(name = "releaseEndTime", required = false) Date releaseEndTime,
                                   @RequestParam(name = "type", required = false) String type,
                                   @RequestParam(name = "duration", required = false) Integer duration,
                                   @DateTimeFormat(pattern = "yyyy-MM-dd")
                                       @RequestParam(name = "applyTime", required = false) Date applyTime[],
                                   @RequestParam(name = "district", required = false) String district,
                                   @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                       @RequestParam(name = "createdTime", required = false) Date createTime,
                                   @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                       @RequestParam(name = "updateTime", required = false) Date updateTime,
                                   @RequestParam(name = "note", required = false) String note,
                                   @RequestParam(name = "status", required = false) String status,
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

        AdvertingPlanRecord record = new AdvertingPlanRecord();
        record.setId(id);
        if (META.enabledSaaS()) {
            record.setOrgId(JWTKit.getOrgId());
        }
        record.setOrgTag(orgTag);
        record.setFilmId(filmId);
        record.setAdvertiserId(advertiserId);
        record.setAssistantId(assistantId);
        record.setPlanNumber(planNumber);
        record.setName(name);
        record.setBudget(budget);
        record.setTimeSlot(timeSlot);
        record.setReleaseType(releaseType);
        record.setReleaseStartTime(releaseStartTime);
        record.setReleaseEndTime(releaseEndTime);
        record.setType(type);
        record.setDuration(duration);
//        record.setApplyTime(applyTime);
        record.setDistrict(district);
        record.setCreateTime(createTime);
        record.setUpdateTime(updateTime);
        record.setNote(note);
        record.setStatus(status);
        //**********************隔离相关***********************//
        Integer userType = JWTKit.getUserType();
        Long userId = JWTKit.getUserId();
        String bUserType = JWTKit.getBUserType();
        if(bUserType == "SYSTEM"){
            record.setOrgId(JWTKit.getOrgId());
        }
        if(applyTime!=null && applyTime.length==2) {
            page.setRecords(queryAdvertingPlanDao.findAdvertingPlanPage(page, record, search, orderBy, applyTime[0], applyTime[1],userType,userId,bUserType));
        }else {
            page.setRecords(queryAdvertingPlanDao.findAdvertingPlanPage(page, record, search, orderBy, null, null,userType,userId,bUserType));
        }

        return SuccessTip.create(page);
    }
}
