package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDOrderTaskHistoryService;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderTaskHistoryMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDOrderTaskHistoryService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDOrderTaskHistoryServiceImpl  extends CRUDServiceOnlyImpl<OrderTaskHistory> implements CRUDOrderTaskHistoryService {





        @Resource
        protected OrderTaskHistoryMapper orderTaskHistoryMapper;

        @Override
        protected BaseMapper<OrderTaskHistory> getMasterMapper() {
                return orderTaskHistoryMapper;
        }







}


