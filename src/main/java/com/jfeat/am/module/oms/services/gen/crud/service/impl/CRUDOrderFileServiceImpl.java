package com.jfeat.am.module.oms.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDOrderFileService;
import com.jfeat.am.module.oms.services.gen.persistence.model.OrderFile;
import com.jfeat.am.module.oms.services.gen.persistence.dao.OrderFileMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.jfeat.crud.plus.impl.CRUDServiceOnlyImpl;

/**
 * <p>
 *  implementation
 * </p>
 *CRUDOrderFileService
 * @author Code generator
 * @since 2020-10-21
 */

@Service
public class CRUDOrderFileServiceImpl  extends CRUDServiceOnlyImpl<OrderFile> implements CRUDOrderFileService {





        @Resource
        protected OrderFileMapper orderFileMapper;

        @Override
        protected BaseMapper<OrderFile> getMasterMapper() {
                return orderFileMapper;
        }







}


