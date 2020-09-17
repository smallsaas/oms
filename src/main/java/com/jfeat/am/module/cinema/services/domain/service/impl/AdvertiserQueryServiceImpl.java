package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jfeat.am.module.cinema.services.domain.service.AdvertiserQueryService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AdvertiserMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;
import org.springframework.stereotype.Service;

/**
 * Created on 2020/9/17 4:56 下午.
 *
 * @author Wen Hao
 */
@Service
public class AdvertiserQueryServiceImpl extends ServiceImpl<AdvertiserMapper, Advertiser> implements AdvertiserQueryService {

    @Override
    public Advertiser getByOrgId(Long orgId) {
        LambdaQueryWrapper<Advertiser> lqw = Wrappers.<Advertiser>lambdaQuery()
                .eq(Advertiser::getOrgId, orgId);
        return getOne(lqw);
    }
}
