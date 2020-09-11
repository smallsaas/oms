package com.jfeat.am.module.cinema.api;
    
                                            
                    import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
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
import com.jfeat.am.module.cinema.services.domain.dao.QueryMaterialDao;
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

import com.jfeat.am.module.cinema.services.domain.service.MaterialService;
import com.jfeat.am.module.cinema.services.domain.model.MaterialRecord;

        import org.springframework.web.bind.annotation.RestController;
        
import javax.annotation.Resource;
import java.util.Date;
// ca_material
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

@Api("Material")
@RequestMapping("/api/crud/material/materials")
public class MaterialEndpoint {



@Resource
    MaterialService materialService;

@Resource
    QueryMaterialDao queryMaterialDao;

@BusinessLog(name = "Material", value = "create Material")
@Permission(MaterialPermission.MATERIAL_NEW)
@PostMapping
@ApiOperation(value = "新建 Material",response = AdvertingMaterial.class)
public Tip createMaterial(@RequestBody AdvertingMaterial
        entity){

        Integer affected=0;
        try{
                affected= materialService.createMaster(entity);
    
        }catch(DuplicateKeyException e){
        throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
        }

@Permission(MaterialPermission.MATERIAL_VIEW)
@GetMapping("/{id}")
@ApiOperation(value = "查看 Material",response = AdvertingMaterial.class)
public Tip getMaterial(@PathVariable Long id){
                        return SuccessTip.create(materialService.queryMasterModel(queryMaterialDao, id));
            }

@BusinessLog(name = "Material", value = "update Material")
@Permission(MaterialPermission.MATERIAL_EDIT)
@PutMapping("/{id}")
@ApiOperation(value = "修改 Material",response = AdvertingMaterial.class)
public Tip updateMaterial(@PathVariable Long id,@RequestBody AdvertingMaterial entity){
        entity.setId(id);
                return SuccessTip.create(materialService.updateMaster(entity));
            }

@BusinessLog(name = "Material", value = "delete Material")
@Permission(MaterialPermission.MATERIAL_DELETE)
@DeleteMapping("/{id}")
@ApiOperation("删除 Material")
public Tip deleteMaterial(@PathVariable Long id){
                return SuccessTip.create(materialService.deleteMaster(id));
            }

@Permission(MaterialPermission.MATERIAL_VIEW)
@ApiOperation(value = "Material 列表信息",response = MaterialRecord.class)
@GetMapping
@ApiImplicitParams({
        @ApiImplicitParam(name= "pageNum", dataType = "Integer"),
        @ApiImplicitParam(name= "pageSize", dataType = "Integer"),
        @ApiImplicitParam(name= "search", dataType = "String"),
                                                                                        @ApiImplicitParam(name = "id", dataType = "Long"),
                                                                                                    @ApiImplicitParam(name = "orgId", dataType = "Long"),
                                                                                            @ApiImplicitParam(name = "orgTag", dataType = "String"),
                                                                                    @ApiImplicitParam(name = "name", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "fileUrl", dataType = "String"),
                                                                                            @ApiImplicitParam(name = "delFlag", dataType = "String"),
                                                                                                    @ApiImplicitParam(name = "createTime", dataType = "Date"),
                                                                                                    @ApiImplicitParam(name = "updateTime", dataType = "Date"),
                                                                                    @ApiImplicitParam(name = "note", dataType = "String") ,
                @ApiImplicitParam(name = "orderBy", dataType = "String"),
                @ApiImplicitParam(name = "sort", dataType = "String")
            })
public Tip queryMaterials(Page<MaterialRecord> page,
@RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
@RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
@RequestParam(name = "search", required = false) String search,
                                                                                                                            @RequestParam(name = "id", required = false) Long id,
                                                                                                                    @RequestParam(name = "orgId", required = false) Long orgId,
                                                                                                                                @RequestParam(name = "orgTag", required = false) String orgTag,
                                                                                                                        @RequestParam(name = "name", required = false) String name,
                                                                                                                                @RequestParam(name = "fileUrl", required = false) String fileUrl,
                                                                                                                                @RequestParam(name = "delFlag", required = false) String delFlag,
                                                                                                                            @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "createTime", required = false) Date createTime,
                                                                                                                            @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
                                    @RequestParam(name = "updateTime", required = false) Date updateTime,
                                                                                                                        @RequestParam(name = "note", required = false) String note,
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

    MaterialRecord record = new MaterialRecord();
                                                                                    record.setId(id);
                                                                                                if (META.enabledSaaS()) {
                record.setOrgId(JWTKit.getOrgId());
            }
                                                                                                record.setOrgTag(orgTag);
                                                                                        record.setName(name);
                                                                                                record.setFileUrl(fileUrl);
                                                                                                record.setDelFlag(delFlag);
                                                                                                record.setCreateTime(createTime);
                                                                                                record.setUpdateTime(updateTime);
                                                                                        record.setNote(note);
                    page.setRecords(queryMaterialDao.findMaterialPage(page, record, search, orderBy, null, null));

        return SuccessTip.create(page);
        }
        }
