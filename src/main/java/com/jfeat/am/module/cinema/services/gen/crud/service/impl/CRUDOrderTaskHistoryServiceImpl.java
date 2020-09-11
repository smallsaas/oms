package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTaskHistory;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskHistoryMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderTaskHistoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;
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


