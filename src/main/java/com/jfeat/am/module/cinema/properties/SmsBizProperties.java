package com.jfeat.am.module.cinema.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * Created on 2020/9/28 2:38 下午.
 *
 * @author Wen Hao
 */

@Data
@Component
@ConfigurationProperties(prefix = "aliyun.sms" /*prefix = "sms"*/)
public class SmsBizProperties {


    /*------------每一个对应阿里云短信SDK中的模版编码------------*/
    /**
     * 创建计划
     */
    private String createPlan;

    /**
     * 创建订单、子订单
     */
    private String createOrder;

    /**
     * 下发子订单
     */
    private String deliverTask;

    /**
     * 子订单投放开始时间前一天
     */
    private String taskDeadLine;

    /**
     * 子订单投放结束日期当天
     */
    private String taskUpload;

    /**
     * 子订单结案失败
     */
    private String taskReject;

    /**
     * 注册时验证码短信
     */
    private String registration;
}
