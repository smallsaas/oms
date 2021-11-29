package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDOrderTaskScheduleService;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderTaskSchedule;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderTaskScheduleMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDOrderTaskScheduleService
 * @author Code generator
 * @since 2020-09-10
 */

@Service
public class CRUDOrderTaskScheduleServiceImpl  extends CRUDServiceOnlyImpl<OrderTaskSchedule> implements CRUDOrderTaskScheduleService {





        @Resource
        protected OrderTaskScheduleMapper orderTaskScheduleMapper;

        @Override
        protected BaseMapper<OrderTaskSchedule> getMasterMapper() {
                return orderTaskScheduleMapper;
        }







}


