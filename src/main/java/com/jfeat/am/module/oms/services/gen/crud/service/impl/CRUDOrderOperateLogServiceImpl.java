package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDOrderOperateLogService;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderOperateLogMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDOrderOperateLogService
 * @author Code generator
 * @since 2020-09-22
 */

@Service
public class CRUDOrderOperateLogServiceImpl  extends CRUDServiceOnlyImpl<OrderOperateLog> implements CRUDOrderOperateLogService {





        @Resource
        protected OrderOperateLogMapper orderOperateLogMapper;

        @Override
        protected BaseMapper<OrderOperateLog> getMasterMapper() {
                return orderOperateLogMapper;
        }







}


