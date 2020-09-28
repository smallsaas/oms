package com.jfeat.am.module.cinema.api.action;

import com.jfeat.am.common.annotation.Permission;
import com.jfeat.am.module.cinema.api.permission.AdvertingMaterialPermission;
import com.jfeat.am.module.cinema.api.permission.AdvertingPlanPermission;
import com.jfeat.am.module.cinema.services.biz.dto.BusinessMaterialUploadDTO;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingMaterialService;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * Created on 2020/9/14 11:25 上午.
 * 广告素材 API
 * @author Wen Hao
 */

@RestController
@Api("AdvertingMaterial")
@RequestMapping("/api/crud/advertingMaterial/advertingMaterials")
public class AdvertingMaterialActionEndpoint {

    @Resource
    AdvertingMaterialService advertingMaterialService;

    @Permission(value = AdvertingMaterialPermission.ADVERTINGMATERIALSW_EDIT)
    @ApiOperation(value = "商务人员上传广告素材云盘")
    @PostMapping("/{id}/action/business/uploadResource")
    public Tip BusinessAssistantUpdateMaterialResource(@PathVariable Long id, @Validated @RequestBody BusinessMaterialUploadDTO businessMaterialUploadDTO) {
        return SuccessTip.create(advertingMaterialService
                .businessAssistantUploadMaterial(id, businessMaterialUploadDTO));
    }
}
