package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.biz.dto.RreportFileUploadListDTO;
import com.jfeat.am.module.cinema.services.gen.crud.model.OrderTaskModel;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderTaskService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;

import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface OrderTaskOverModelService extends CRUDOrderTaskService {


    /**
     * 查询主订单下的所有子订单 (过滤作废状态)
     * @param orderId - 主订单id
     * @return
     */
    List<OrderTask> listExecutingTaskByOrderId(Long orderId);

    /**
     * 查询广告计划的所有子订单 (过滤作废状态)
     * @param planId 广告计划id
     * @return
     */
    List<OrderTask> listExecutingTaskByPlanId(Long planId);

    /**
     * 完成订单下所有子订单 (过滤作废状态)
     * @param orderId - 订单id
     * @return
     */
    Integer finishOrderTaskByOrderId(Long orderId);

    /**
     * 商务助理下发子订单
     * @param id - 子订单id
     * @return
     */
    Boolean deliverOrderTask(Long id);

    /**
     * 影院确认查收子订单
     * @param id - 子订单id
     * @return
     */
    Boolean confirmOrderTask(Long id);

    /**
     * 影院方上传结案文件
     * @param id            - 子订单id
     * @param reportFileDTO - dto
     * @return
     */
    Boolean cinemaUploadReportFile(Long id, ReportFileUploadDTO reportFileDTO);

    /**
     * 影院方上传多个结案文件
     * @param id            - 子订单id
     * @param reportFileListDTO - dto
     * @return
     */
    Boolean cinemaUploadReportFileList(Long id, RreportFileUploadListDTO reportFileListDTO);

    /**
     * 商务助理确认通过影院方的结案文件, 并设置子订单状态为已完成
     * @param id - 子订单id
     * @return
     */
    Boolean approveCinemaReportFile(Long id);

    /**
     * 商务助理拒绝影院方的结案
     * @param id 子订单id
     * @param reason 拒绝原因
     * @return
     */
    Boolean rejectCinemaReportFile(Long id, String reason);

    /**
     * 商务助理撤回结案，并将状态有待结算改为待结案
     * @param id - 子订单id
     * @return
     */
    @Deprecated
    Boolean withdrawReportFile(Long id);

    /**
     * 商务助理取消(废除)订单
     * @param id - 子订单id
     * @return
     */
    Boolean cancelOrderTask(Long id);


    /**
     * 发送短信提示影院方子订单即将到达投放开始日期
     * @param id 子订单id
     * @return
     */
    Boolean alarmOrderTaskById(Long id);


    /**
     * 发送短信提示影院方子订单即结案
     * @param id 子订单id
     * @return
     */
    Boolean alarmOrderTaskUploadById(Long id);

    Boolean updateOrderAndOrderTask(OrderTaskModel entity);

}