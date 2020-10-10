package com.jfeat.am.module.cinema.schedule;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import javax.annotation.Resource;

/**
 * Created on 2020/9/28 3:34 下午.
 * 子订单定时任务
 * @author Wen Hao
 */
@Configuration
@EnableScheduling
@Slf4j
public class OrderTaskSchedule {

    @Resource
    OrderTaskOverModelService orderTaskOverModelService;

    // @Scheduled(fixedRate = 5000)
    // 每两分钟执行一次
    @Scheduled(cron = "0 */2 * * * ?")
    public void alarmOrderTaskDeadLine() {
        // orderTaskOverModelService.alarmOrderTaskDeadLine(CommonConstant.ALARM_TASK_REMAIN_DAYS);
    }

    @Scheduled(cron = "0 */2 * * * ?")
    public void alarmOrderTaskUploadReport() {
        // orderTaskOverModelService.alarmOrderTaskUploadReport(CommonConstant.ALARM_TASK_UPLOAD_DAYS);
    }
}
