package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDTaskOperateLogService;
import com.jfeat.am.module.oms.services.gen.persistence.model.TaskOperateLog;
import com.jfeat.am.module.oms.services.gen.persistence.dao.TaskOperateLogMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDTaskOperateLogService
 * @author Code generator
 * @since 2020-09-22
 */

@Service
public class CRUDTaskOperateLogServiceImpl  extends CRUDServiceOnlyImpl<TaskOperateLog> implements CRUDTaskOperateLogService {





        @Resource
        protected TaskOperateLogMapper taskOperateLogMapper;

        @Override
        protected BaseMapper<TaskOperateLog> getMasterMapper() {
                return taskOperateLogMapper;
        }







}


