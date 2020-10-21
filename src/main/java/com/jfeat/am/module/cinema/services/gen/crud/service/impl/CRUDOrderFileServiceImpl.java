package com.jfeat.am.module.cinema.services.gen.crud.service.impl;
// ServiceImpl start

            
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.crud.plus.FIELD;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderFile;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderFileMapper;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderFileService;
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


