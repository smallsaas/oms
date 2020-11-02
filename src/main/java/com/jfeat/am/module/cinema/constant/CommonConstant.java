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
     * 短信数据字典组id
     */
    Long SMS_FIELD_GROUP_ID = 1L;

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


    /**
     * 广告主生成订单通知给店小二
     */
    String CREATED_PLAN_SMS_NOTIFY = "CREATED_PLAN_SMS_NOTIFY";

    /**
     * 订单审核通过发给商务
     */
    String CREATED_ORDER_SMS_NOTIFY = "CREATED_ORDER_SMS_NOTIFY";

    /**
     * 订单生成后送给影院执行人
     */
    String DISTRIBUTED_ORDER_SMS_NOTIFY = "DISTRIBUTED_ORDER_SMS_NOTIFY";

    /**
     * 倒计时前一天通知影院执行人
     */
    String REMIND_ORDER_SMS_NOTIFY = "REMIND_ORDER_SMS_NOTIFY";

    /**
     * 执行后提醒影城上传结案报告
     */
    String PUBLISHED_ORDER_SMS_NOTIFY = "PUBLISHED_ORDER_SMS_NOTIFY";

    /**
     * 订单拒绝结案通知影院执行人
     */
    String REJECT_ORDER_SMS_NOTIFY = "REJECT_ORDER_SMS_NOTIFY";


}
