package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.domain.service.PlanOperateLogService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDPlanOperateLogServiceImpl;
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

@Service("planOperateLogService")
public class PlanOperateLogServiceImpl extends CRUDPlanOperateLogServiceImpl implements PlanOperateLogService {

    @Override
    public List<OperateLogVO> listOperateLogByPlanId(Long planId) {
        LambdaQueryWrapper<PlanOperateLog> lqw = Wrappers.<PlanOperateLog>lambdaQuery()
                .eq(PlanOperateLog::getPlanId, planId);
        List<PlanOperateLog> planOperateLogs = getMasterMapper().selectList(lqw);

        // 转换VO
        Function<PlanOperateLog, OperateLogVO> convert = log -> {
            OperateLogVO vo = new OperateLogVO();
            BeanUtils.copyProperties(log, vo);
            return vo;
        };
        return planOperateLogs.stream()
                .map(convert).collect(Collectors.toList());
    }

}
