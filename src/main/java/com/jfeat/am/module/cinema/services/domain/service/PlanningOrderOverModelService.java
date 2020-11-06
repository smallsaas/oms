package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanningOrderOverModelService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanningOrder;

import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface PlanningOrderOverModelService extends CRUDPlanningOrderOverModelService {


    /**
     * 通过广告计划id查询订单
     * @param planId 广告计划id
     * @return
     */
    PlanningOrder getByPlanId(Long planId);

    /**
     * 更新订单广告素材
     * @param id  订单id
     * @param materialIds 广告素材id列表
     * @return
     */
    Boolean updateMaterials(Long id, List<Long> materialIds);

    /**
     * 获取订单下广告素材列表
     * @param id 订单id
     * @return
     */
    List<AdvertingMaterial> getMaterials(Long id);


    /**
     * 取消订单
     * @param id    - 订单id
     * @return
     */
    Boolean cancelPlanningOrder(Long id);

    /**
     * 广告主确认订单
     * @param id    - 订单id
     * @return
     */
    Boolean advertiserConfirmOrder(Long id);

    /**
     * 助理上传总订单结案文件，并设置状态为待结算
     * @param id                - 订单id
     * @param reportFileUpDTO   - dto
     * @return
     */
    Boolean assistantUploadFinalReport(Long id, ReportFileUploadDTO reportFileUpDTO);

    /**
     * 助理上传多个总订单结案文件，并设置状态为待结算
     * @param id                - 订单id
     * @param reportFileUpListDTO   - dto
     * @return
     */
    Boolean assistantUploadFinalReports(Long id, RreportFileUploadListDTO reportFileUpListDTO);

    /**
     * 提交订单结案
     * @param id    - 订单id
     * @return
     */
    Boolean provideOrder(Long id);

    /**
     * 提交订单多个结案
     * @param id    - 订单id
     * @return
     */
    Boolean provideOrderFiles(Long id);

    /**
     * 结算订单
     * @param id - 订单id
     * @return
     */
    Boolean advertiserFinishOrder(Long id);

    /**
     * 查询总订单下的子订单是否全都已结案
     * @param id 订单id
     * @return
     */
    Boolean checkOrderTasksVerified(Long id);

    /**
     * 查询总订单下的子订单是否全都已取消
     * @param id 订单id
     * @return
     */
    Boolean checkOrderTaskAllCanceled(Long id);

    /**
     * 设置主订单为待结案状态
     * @param id 订单id
     * @return
     */
    Boolean updateStatusToBeVerify(Long id);

    /**
     * 设置主订单为取消状态
     * @param id 订单id
     */
    Boolean updateStatusCancel(Long id);

}