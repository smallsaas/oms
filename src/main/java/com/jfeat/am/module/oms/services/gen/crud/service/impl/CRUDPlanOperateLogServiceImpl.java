package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDPlanOperateLogService;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanOperateLog;
import com.jfeat.am.module.oms.services.gen.persistence.dao.PlanOperateLogMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDPlanOperateLogService
 * @author Code generator
 * @since 2020-09-22
 */

@Service
public class CRUDPlanOperateLogServiceImpl  extends CRUDServiceOnlyImpl<PlanOperateLog> implements CRUDPlanOperateLogService {





        @Resource
        protected PlanOperateLogMapper planOperateLogMapper;

        @Override
        protected BaseMapper<PlanOperateLog> getMasterMapper() {
                return planOperateLogMapper;
        }







}


