package com.jfeat.am.module.cinema.schedule;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.domain.dao.QueryOrderTaskDao;
import com.jfeat.am.module.cinema.services.domain.service.OrderTaskOverModelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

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
    QueryOrderTaskDao queryOrderTaskDao;

    @Resource
    OrderTaskOverModelService orderTaskOverModelService;

    // 每两分钟执行一次
    @Scheduled(cron = "0 */2 * * * ?")
    public void alarmOrderTaskDeadLine() {
        LocalDateTime now = LocalDateTime.now();
        log.info(now.format(CommonConstant.TIME_FORMAT) + " 提醒影院投放的定时任务执行");
        alarmOrderTaskDeadLine(CommonConstant.ALARM_TASK_REMAIN_DAYS);
    }

    @Scheduled(cron = "0 */2 * * * ?")
    public void alarmOrderTaskUploadReport() {
        LocalDateTime now = LocalDateTime.now();
        log.info(now.format(CommonConstant.TIME_FORMAT) + " 提醒影院结案的定时任务执行");
        alarmOrderTaskUploadReport(CommonConstant.ALARM_TASK_UPLOAD_DAYS);
    }



    public void alarmOrderTaskDeadLine(Integer remainDay) {
        List<Long> taskIdList = queryOrderTaskDao.queryTaskIdByAlarmRemainDays(remainDay);
        for (Long taskId : taskIdList) {
            try {
                orderTaskOverModelService.alarmOrderTaskById(taskId);
            } catch (Exception e) {
                log.error("发送投放提醒短信失败！ taskId: {}", taskId);
                e.printStackTrace();
            }
        }
    }

    public void alarmOrderTaskUploadReport(Integer remainDay) {
        List<Long> taskIdList = queryOrderTaskDao.queryUploadTaskIdAlarmRemainDays(remainDay);
        for (Long taskId : taskIdList) {
            try {
                orderTaskOverModelService.alarmOrderTaskUploadById(taskId);
            } catch (Exception e) {
                log.error("发送订单投放开始日期提醒短信失败！ taskId: {}", taskId);
                e.printStackTrace();
            }
        }
    }
}
