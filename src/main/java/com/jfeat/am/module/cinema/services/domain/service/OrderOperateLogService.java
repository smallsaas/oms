package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderOperateLogService;

import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface OrderOperateLogService extends CRUDOrderOperateLogService {

    /**
     * 获取订单的时间线日志
     * @param orderId 订单id
     */
    List<OperateLogVO> listOperateLogByOrderId(Long orderId);
}