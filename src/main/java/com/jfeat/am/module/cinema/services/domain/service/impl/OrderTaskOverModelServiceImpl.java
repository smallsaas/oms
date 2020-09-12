package com.jfeat.am.module.cinema.services.domain.service.impl;
// DomainServiceImpl start

import com.jfeat.am.module.cinema.services.biz.dto.ReportFileUploadDTO;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDOrderTaskServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("orderTaskService")
public class OrderTaskOverModelServiceImpl extends CRUDOrderTaskServiceImpl implements OrderTaskOverModelService {

    @Override
    public Boolean completeOrderTask(Long id, ReportFileUploadDTO reportFileDTO) {
        return null;
    }
}
