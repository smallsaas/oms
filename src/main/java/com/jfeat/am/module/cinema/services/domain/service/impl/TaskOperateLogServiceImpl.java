package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.domain.service.TaskOperateLogService;
import com.jfeat.am.module.cinema.services.gen.crud.service.impl.CRUDTaskOperateLogServiceImpl;
import com.jfeat.am.module.cinema.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.am.module.cinema.services.gen.persistence.model.TaskOperateLog;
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

@Service("taskOperateLogService")
public class TaskOperateLogServiceImpl extends CRUDTaskOperateLogServiceImpl implements TaskOperateLogService {

    @Override
    public List<OperateLogVO> listOperateLogByTaskId(Long taskId) {
        LambdaQueryWrapper<TaskOperateLog> lqw = Wrappers.<TaskOperateLog>lambdaQuery()
                .eq(TaskOperateLog::getTaskId, taskId);
        List<TaskOperateLog> taskOperateLogs = getMasterMapper().selectList(lqw);

        // 转换VO
        Function<TaskOperateLog, OperateLogVO> convert = log -> {
            OperateLogVO vo = new OperateLogVO();
            BeanUtils.copyProperties(log, vo);
            return vo;
        };
        return taskOperateLogs.stream()
                .map(convert).collect(Collectors.toList());
    }
}
