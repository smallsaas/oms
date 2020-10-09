package com.jfeat.am.module.cinema.api;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jfeat.am.module.cinema.api.permission.AdvertingMaterialPermission;
import com.jfeat.am.module.cinema.services.domain.dao.QueryAdvertingMaterialDao;
import com.jfeat.am.module.cinema.services.domain.model.AdvertingMaterialRecord;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertiserMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;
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
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import com.jfeat.am.module.log.annotation.BusinessLog;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import com.jfeat.am.common.annotation.Permission;


import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
// ca_adverting_material
// serviceOnly
// false
// ${cfg.slave1}

/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2020-09-11
 */
@RestController

@Api("AdvertingMaterial")
@RequestMapping("/api/crud/advertingMaterial/advertingMaterials")
public class AdvertingMaterialEndpoint {


    @Resource
    AdvertingMaterialService advertingMaterialService;
    @Resource
    AdvertingMaterialMapper advertingMaterialMapper;
    @Resource
    AdvertiserMapper advertiserMapper;

    @Resource
    QueryAdvertingMaterialDao queryAdvertingMaterialDao;

    @BusinessLog(name = "AdvertingMaterial", value = "create AdvertingMaterial")
    @Permission(AdvertingMaterialPermission.ADVERTINGMATERIAL_NEW)
    @PostMapping
    @ApiOperation(value = "新建 AdvertingMaterial", response = AdvertingMaterial.class)
    public Tip createAdvertingMaterial(@Validated @RequestBody AdvertingMaterial entity) {

        Integer affected = 0;
        try {
            Long orgId = JWTKit.getOrgId();
            Advertiser advertiser = advertiserMapper.selectOne(new QueryWrapper<Advertiser>().eq("org_id", orgId));

            entity.setOrgId(advertiser.getOrgId());
            entity.setAssistantId(advertiser.getAssistantId());
            affected = advertingMaterialMapper.insert(entity);
            //affected = advertingMaterialService.createMaster(entity);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @Permission(AdvertingMaterialPermission.ADVERTINGMATERIAL_VIEW)
    @GetMapping("/{id}")
    @ApiOperation(value = "查看 AdvertingMaterial", response = AdvertingMaterial.class)
    public Tip getAdvertingMaterial(@PathVariable Long id) {
        return SuccessTip.create(advertingMaterialService.queryMasterModel(queryAdvertingMaterialDao, id));
    }

    @BusinessLog(name = "AdvertingMaterial", value = "update AdvertingMaterial")
    @Permission(AdvertingMaterialPermission.ADVERTINGMATERIAL_EDIT)
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 AdvertingMaterial", response = AdvertingMaterial.class)
    public Tip updateAdvertingMaterial(@PathVariable Long id, @RequestBody AdvertingMaterial entity) {
        entity.setId(id);
        return SuccessTip.create(advertingMaterialService.updateMaster(entity));
    }

    @BusinessLog(name = "AdvertingMaterial", value = "delete AdvertingMaterial")
    @Permission(AdvertingMaterialPermission.ADVERTINGMATERIAL_DELETE)
    @DeleteMapping("/{id}")
    @ApiOperation("删除 AdvertingMaterial")
    public Tip deleteAdvertingMaterial(@PathVariable Long id) {
        return SuccessTip.create(advertingMaterialService.deleteMaster(id));
    }

    @Permission(AdvertingMaterialPermission.ADVERTINGMATERIAL_VIEW)
    @ApiOperation(value = "AdvertingMaterial 列表信息", response = AdvertingMaterialRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "orgId", dataType = "Long"),
            @ApiImplicitParam(name = "orgTag", dataType = "String"),
            @ApiImplicitParam(name = "name", dataType = "String"),
            @ApiImplicitParam(name = "fileUrl", dataType = "String"),
            @ApiImplicitParam(name = "delFlag", dataType = "String"),
            @ApiImplicitParam(name = "createTime", dataType = "Date"),
            @ApiImplicitParam(name = "updateTime", dataType = "Date"),
            @ApiImplicitParam(name = "note", dataType = "String"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryAdvertingMaterial(Page<AdvertingMaterialRecord> page,
                                      @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                                      @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                                      @RequestParam(name = "search", required = false) String search,
                                      @RequestParam(name = "id", required = false) Long id,
                                      @RequestParam(name = "orgId", required = false) Long orgId,
                                      @RequestParam(name = "orgTag", required = false) String orgTag,
                                      @RequestParam(name = "name", required = false) String name,
                                      @RequestParam(name = "advertiserResourceUrl", required = false) String advertiserResourceUrl,
                                      @RequestParam(name = "advertiserResourcePassword", required = false) String advertiserResourcePassword,
                                      @RequestParam(name = "assistantResourceUrl", required = false) String assistantResourceUrl,
                                      @RequestParam(name = "assistantResourcePassword", required = false) String assistantResourcePassword,
                                      @RequestParam(name = "fileUrl", required = false) String fileUrl,
                                      @RequestParam(name = "delFlag", required = false) String delFlag,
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

        AdvertingMaterialRecord record = new AdvertingMaterialRecord();
        record.setId(id);
        if (META.enabledSaaS()) {
            record.setOrgId(JWTKit.getOrgId());
        }
        record.setOrgTag(orgTag);
        record.setName(name);
        record.setAdvertiserResourceUrl(advertiserResourceUrl);
        record.setAssistantResourcePassword(advertiserResourcePassword);
        record.setAssistantResourceUrl(assistantResourceUrl);
        record.setAdvertiserResourcePassword(assistantResourcePassword);
        record.setFileUrl(fileUrl);
        record.setDelFlag(delFlag);
        record.setCreateTime(createTime);
        record.setUpdateTime(updateTime);
        record.setNote(note);
        //**********************隔离相关***********************//
        Integer userType = JWTKit.getUserType();
        Long userId = JWTKit.getUserId();
        String bUserType = JWTKit.getBUserType();
        if(bUserType == "SYSTEM"){
            record.setOrgId(JWTKit.getOrgId());
        }

        page.setRecords(queryAdvertingMaterialDao.findAdvertingMaterialPage(page, record, search, orderBy, null, null,userType,userId,bUserType));

        return SuccessTip.create(page);
    }
}
