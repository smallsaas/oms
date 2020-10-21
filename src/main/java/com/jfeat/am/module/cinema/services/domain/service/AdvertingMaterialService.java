package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.BusinessMaterialUploadDTO;
import com.jfeat.am.module.cinema.services.biz.vo.TaskMaterialVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDAdvertingMaterialService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;

import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface AdvertingMaterialService extends CRUDAdvertingMaterialService {

    /**
     * 查询广告计划下素材
     * @param planId    - 广告计划id
     * @return
     */
    List<AdvertingMaterial> queryMaterialByPlanId(Long planId);

    /**
     * 查询子订单下的素材
     * @param taskId 子订单id
     * @return
     */
    List<TaskMaterialVO> queryMaterialByTaskId(Long taskId);

    /**
     * 商务人员上传编码后素材内容
     * @param id                        - 广告素材 id
     * @param businessMaterialUploadDTO - dto
     * @return
     */
    Integer businessAssistantUploadMaterial(Long id, BusinessMaterialUploadDTO businessMaterialUploadDTO);
}