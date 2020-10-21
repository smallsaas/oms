package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.jfeat.am.module.cinema.services.biz.dto.BusinessMaterialUploadDTO;
import com.jfeat.am.module.cinema.services.biz.vo.TaskMaterialVO;
import com.jfeat.am.module.cinema.services.domain.service.AdvertingMaterialService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDAdvertingMaterialServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("advertingMaterialService")
public class AdvertingMaterialServiceImpl extends CRUDAdvertingMaterialServiceImpl implements AdvertingMaterialService {

    @Resource
    AdvertingMaterialMapper advertingMaterialMapper;

    @Override
    public List<AdvertingMaterial> queryMaterialByPlanId(Long planId) {
        return advertingMaterialMapper.findMaterialByPlanId(planId);
    }

    @Override
    public List<TaskMaterialVO> queryMaterialByTaskId(Long taskId) {
        return advertingMaterialMapper.findMaterialByTaskId(taskId);
    }

    @Override
    public Integer businessAssistantUploadMaterial(Long id, BusinessMaterialUploadDTO businessMaterialUploadDTO) {
        Integer affect = 0;
        AdvertingMaterial advertingMaterial = Optional.ofNullable(getMasterMapper().selectById(id))
                .orElseThrow(() -> new BusinessException(BusinessCode.CRUD_MASTER_NOT_EXISTS, "获取子素材信息错误"));

        advertingMaterial.setAssistantResourceUrl(businessMaterialUploadDTO.getAssistantResourceUrl());
        // advertingMaterial.setAssistantResourcePassword(businessMaterialUploadDTO.getResourcePassword());
        advertingMaterial.setNote(businessMaterialUploadDTO.getNote());

        affect += getMasterMapper().updateById(advertingMaterial);
        return affect;
    }
}
