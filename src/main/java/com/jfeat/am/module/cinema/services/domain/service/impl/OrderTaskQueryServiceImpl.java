package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskQueryService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.OrderTaskMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderTask;
import org.springframework.stereotype.Service;

/**
 * Created on 2020/9/29 11:42 上午.
 *
 * @author Wen Hao
 */
@Service
public class OrderTaskQueryServiceImpl extends ServiceImpl<OrderTaskMapper, OrderTask> implements OrderTaskQueryService {
}
