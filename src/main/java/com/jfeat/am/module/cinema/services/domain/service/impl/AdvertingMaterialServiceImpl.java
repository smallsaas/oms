package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.jfeat.am.module.cinema.services.domain.service.AdvertingMaterialService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDAdvertingMaterialServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertingMaterialMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("advertingMaterialService")
public class AdvertingMaterialServiceImpl extends CRUDAdvertingMaterialServiceImpl implements AdvertingMaterialService {


    @Resource
    AdvertingMaterialMapper advertingMaterialMapper;

    @Override
    public List<AdvertingMaterial> queryMaterialByPlanId(Long planId) {

        return advertingMaterialMapper.findMaterialByPlanId(planId);
    }
}
