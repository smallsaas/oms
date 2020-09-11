package com.jfeat.am.module.cinema.api;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.PlanMaterialPermission;
import com.jfeat.am.module.cinema.services.domain.dao.QueryPlanMaterialDao;
import com.jfeat.am.module.cinema.services.domain.model.PlanMaterialRecord;
import com.jfeat.am.module.cinema.services.domain.service.PlanMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanMaterial;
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
 * @since 2020-09-11
 */
@RestController

@Api("PlanMaterial")
@RequestMapping("/api/crud/planMaterial/planMaterials")
public class PlanMaterialEndpoint {

    @Resource
    PlanMaterialService planMaterialService;


    @Resource
    QueryPlanMaterialDao queryPlanMaterialDao;

    @BusinessLog(name = "PlanMaterial", value = "create PlanMaterial")
    @Permission(PlanMaterialPermission.PLANMATERIAL_NEW)
    @PostMapping
    @ApiOperation(value = "新建 PlanMaterial", response = PlanMaterial.class)
    public Tip createPlanMaterial(@RequestBody PlanMaterial entity) {

        Integer affected = 0;
        try {
            affected = planMaterialService.createMaster(entity);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @Permission(PlanMaterialPermission.PLANMATERIAL_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 PlanMaterial", response = PlanMaterial.class)
    public Tip getPlanMaterial(@PathVariable Long id) {
        return SuccessTip.create(planMaterialService.queryMasterModel(queryPlanMaterialDao, id));
    }

    @BusinessLog(name = "PlanMaterial", value = "update PlanMaterial")
    @Permission(PlanMaterialPermission.PLANMATERIAL_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 PlanMaterial", response = PlanMaterial.class)
    public Tip updatePlanMaterial(@PathVariable Long id, @RequestBody PlanMaterial entity) {
        entity.setId(id);
        return SuccessTip.create(planMaterialService.updateMaster(entity));
    }

    @BusinessLog(name = "PlanMaterial", value = "delete PlanMaterial")
    @Permission(PlanMaterialPermission.PLANMATERIAL_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 PlanMaterial")
    public Tip deletePlanMaterial(@PathVariable Long id) {
        return SuccessTip.create(planMaterialService.deleteMaster(id));
    }

    @Permission(PlanMaterialPermission.PLANMATERIAL_VIEW)
    @ApiOperation(value = "PlanMaterial 列表信息", response = PlanMaterialRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "planId", dataType = "Long"),
            @ApiImplicitParam(name = "materialId", dataType = "Long"),
            @ApiImplicitParam(name = "createTime", dataType = "Date"),
            @ApiImplicitParam(name = "updateTime", dataType = "Date"),
            @ApiImplicitParam(name = "note", dataType = "String"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryPlanMaterials(Page<PlanMaterialRecord> page,
                                  @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                                  @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                                  @RequestParam(name = "search", required = false) String search,
                                  @RequestParam(name = "id", required = false) Long id,
                                  @RequestParam(name = "planId", required = false) Long planId,
                                  @RequestParam(name = "materialId", required = false) Long materialId,
                                  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                  @RequestParam(name = "createTime", required = false) Date createTime,
                                  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                                  @RequestParam(name = "updateTime", required = false) Date updateTime,
                                  @RequestParam(name = "note", required = false) String note,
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

        PlanMaterialRecord record = new PlanMaterialRecord();
        record.setId(id);
        record.setPlanId(planId);
        record.setMaterialId(materialId);
        record.setCreateTime(createTime);
        record.setUpdateTime(updateTime);
        record.setNote(note);
        page.setRecords(queryPlanMaterialDao.findPlanMaterialPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
    }
}
