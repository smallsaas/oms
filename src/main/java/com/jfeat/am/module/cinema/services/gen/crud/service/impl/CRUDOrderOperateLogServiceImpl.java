package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderOperateLogMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderOperateLogService;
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


