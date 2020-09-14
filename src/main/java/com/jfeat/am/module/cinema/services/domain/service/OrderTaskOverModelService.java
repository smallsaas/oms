package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderTaskService;

/**
 * Created by vincent on 2017/10/19.
 */
public interface OrderTaskOverModelService extends CRUDOrderTaskService {

    /**
     * 商务助理确定子订单
     * @param id    - 子订单id
     * @return
     */
    Boolean confirmOrderTask(Long id);

    Boolean completeOrderTask(Long id, ReportFileUploadDTO reportFileDTO);
}