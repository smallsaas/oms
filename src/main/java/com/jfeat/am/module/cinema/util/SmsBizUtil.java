package com.jfeat.am.module.cinema.util;

import cn.hutool.json.JSONObject;
import com.jfeat.am.module.cinema.properties.SmsBizProperties;
import com.jfeat.sms.SmsUtil;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

/**
 * Created on 2020/9/28 3:45 下午.
 *
 * @author Wen Hao
 */
@UtilityClass
@Slf4j
public class SmsBizUtil {

    private SmsBizProperties bizProperties;

    public void init(SmsBizProperties bizProperties) {
        SmsBizUtil.bizProperties = bizProperties;
    }

    // 广告创建广告计划时发送短信给店小二

    public Boolean createPlanSendSms(String phone, String advertiser, String orderNumber) {
        // sms模版编码
        String createPlanTemplateCode  = bizProperties.getCreatePlan();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("advertiser", advertiser);
        jsonParam.put("orderNo", orderNumber);
        String templateParam = jsonParam.toString();
        log.info("templateParam : {}", templateParam);
        SmsUtil.sendSms(phone, createPlanTemplateCode, templateParam);
        return true;
    }

    // 广告计划创建订单时发送短信给商务人员

    public Boolean createTaskSendSms(String phone, String advertiser, String orderNumber) {
        String createOrderTemplateCode = bizProperties.getCreateOrder();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("advertiser", advertiser);
        jsonParam.put("orderNo", orderNumber);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, createOrderTemplateCode, templateParam);
        return true;
    }

    // 子订单被下发时发送短信给影院方

    public Boolean deliverTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String deliverTaskTemplateCode = bizProperties.getDeliverTask();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, deliverTaskTemplateCode, templateParam);
        return true;
    }

    // 子订单投放开始时间前一天发送短信给影院方

    public Boolean alarmTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskDeadLineTemplateCode = bizProperties.getTaskDeadLine();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskDeadLineTemplateCode, templateParam);
        return true;
    }

    // 子订单投放结束日期当天发送短信
    public Boolean alarmTaskUploadSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskDeadLineTemplateCode = bizProperties.getTaskUpload();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskDeadLineTemplateCode, templateParam);
        return true;
    }

    // 子订单结案失败发送短信

    public Boolean taskRejectSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskRejectCode = bizProperties.getTaskReject();
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskRejectCode, templateParam);
        return true;
    }

    public void main(String[] args) {
        String phone = "";
        String advertiser = "test";
        String orderNumber = "123";
        alarmTaskUploadSendSms(phone, advertiser, orderNumber, "test");
    }

}
