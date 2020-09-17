package com.jfeat.am.module.cinema.services.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.Advertiser;

/**
 * Created on 2020/9/17 4:55 下午.
 * 广告主查询
 * @author Wen Hao
 */
public interface AdvertiserQueryService extends IService<Advertiser> {

    /**
     * 通过orgId 后去广告主
     * @param orgId
     * @return
     */
    Advertiser getByOrgId(Long orgId);
}
