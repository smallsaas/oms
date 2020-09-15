package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderTaskService;

/**
 * Created by vincent on 2017/10/19.
 */
public interface OrderTaskOverModelService extends CRUDOrderTaskService {

    /**
     * 商务助理确定子订单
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
     * 商务助理确认影院方的结案文件
     * @param id - 子订单id
     * @return
     */
    Boolean verifyCinemaReportFile(Long id);

    /**
     * 商务助理取消(废除)订单
     * @param id - 子订单id
     * @return
     */
    Boolean cancelOrderTask(Long id);
}