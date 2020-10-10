package com.jfeat.am.module.cinema.constant;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

/**
 * Created on 2020/9/16 6:51 下午.
 * 通用常量
 * @author Wen Hao
 */
public interface CommonConstant {

    /**
     * 电影默认播放场次
     */
    Integer DEFAULT_ROUNDS = 5;

    /**
     * 800万票房
     */
    BigDecimal EIGHT_MILLION = new BigDecimal(800);

    /**
     * 1500万票房
     */
    BigDecimal FIFTEEN_MILLION = new BigDecimal(1500);

    /**
     * 时间格式化
     */
    DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 子订单具体投放开始日期截止多少天提示
     */
    Integer ALARM_TASK_REMAIN_DAYS = 1;

    /**
     * 子订单投放结束日期截止多少天提示
     */
    Integer ALARM_TASK_UPLOAD_DAYS = 0;

    /**
     * 未发送提醒消息
     */
    Integer TO_BE_ALARMED = 0;

    /**
     * 已发送提醒消息
     */
    Integer ALARMED = 1;
}
