package com.jfeat.am.module.oms.services.domain.service;

import com.jfeat.am.module.oms.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDPlanningOrderOverModelService;

/**
 * Created by vincent on 2017/10/19.
 */
public interface PlanningOrderOverModelService extends CRUDPlanningOrderOverModelService {

    /**
     * 取消订单
     * 
     * @param id - 订单id
     * @return
     */
    Boolean cancelPlanningOrder(Long id);

    /**
     * 广告主确认订单
     * 
     * @param id - 订单id
     * @return
     */
    Boolean advertiserConfirmOrder(Long id);

    /**
     * 助理上传总订单结案文件，并设置状态为待结算
     * 
     * @param id              - 订单id
     * @param reportFileUpDTO - dto
     * @return
     */
    Boolean assistantUploadFinalReport(Long id, ReportFileUploadDTO reportFileUpDTO);

    /**
     * 提交订单结案
     * 
     * @param id - 订单id
     * @return
     */
    Boolean provideOrder(Long id);

    /**
     * 结算订单
     * 
     * @param id - 订单id
     * @return
     */
    Boolean advertiserFinishOrder(Long id);

    /**
     * 查询总订单下的子订单是否全都已结案
     * 
     * @param id 订单id
     * @return
     */
    Boolean checkOrderTasksVerified(Long id);

    /**
     * 查询总订单下的子订单是否全都已取消
     * 
     * @param id 订单id
     * @return
     */
    Boolean checkOrderTaskAllCanceled(Long id);

    /**
     * 设置主订单为待结案状态
     * 
     * @param id 订单id
     * @return
     */
    Boolean updateStatusToBeVerify(Long id);

    /**
     * 设置主订单为取消状态
     * 
     * @param id 订单id
     */
    Boolean updateStatusCancel(Long id);

}