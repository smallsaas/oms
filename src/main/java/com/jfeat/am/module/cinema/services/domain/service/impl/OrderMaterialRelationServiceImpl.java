package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jfeat.am.module.cinema.services.domain.service.OrderMaterialRelationService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderMaterialRelationMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderMaterialRelation;
import org.springframework.stereotype.Service;

/**
 * Created on 2020/9/28 3:10 下午.
 *
 * @author Wen Hao
 */
@Service
public class OrderMaterialRelationServiceImpl extends ServiceImpl<OrderMaterialRelationMapper, OrderMaterialRelation> implements OrderMaterialRelationService {
}
