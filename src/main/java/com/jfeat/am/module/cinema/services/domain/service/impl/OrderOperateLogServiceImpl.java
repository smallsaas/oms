package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.domain.service.OrderOperateLogService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDOrderOperateLogServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.cinema.services.gen.persistence.model.PlanOperateLog;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("orderOperateLogService")
public class OrderOperateLogServiceImpl extends CRUDOrderOperateLogServiceImpl implements OrderOperateLogService {

    @Override
    public List<OperateLogVO> listOperateLogByOrderId(Long orderId) {
        LambdaQueryWrapper<OrderOperateLog> lqw = Wrappers.<OrderOperateLog>lambdaQuery()
                .eq(OrderOperateLog::getOrderId, orderId);
        List<OrderOperateLog> planOperateLogs = getMasterMapper().selectList(lqw);

        // 转换VO
        Function<OrderOperateLog, OperateLogVO> convert = log -> {
            OperateLogVO vo = new OperateLogVO();
            BeanUtils.copyProperties(log, vo);
            return vo;
        };
        return planOperateLogs.stream()
                .map(convert).collect(Collectors.toList());
    }
}
