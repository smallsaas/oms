package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDTaskFileService;
import com.jfeat.am.module.oms.services.gen.persistence.model.TaskFile;
import com.jfeat.am.module.oms.services.gen.persistence.dao.TaskFileMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDTaskFileService
 * @author Code generator
 * @since 2020-10-21
 */

@Service
public class CRUDTaskFileServiceImpl  extends CRUDServiceOnlyImpl<TaskFile> implements CRUDTaskFileService {





        @Resource
        protected TaskFileMapper taskFileMapper;

        @Override
        protected BaseMapper<TaskFile> getMasterMapper() {
                return taskFileMapper;
        }







}


