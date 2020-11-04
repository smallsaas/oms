package com.jfeat.am.module.cinema.sms;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.jfeat.am.module.config.services.persistence.dao.ConfigFieldMapper;
import com.jfeat.am.module.config.services.persistence.model.ConfigField;
import com.jfeat.sms.SmsUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.jfeat.am.module.cinema.constant.CommonConstant.*;

/**
 * Created on 2020/11/2 10:18 上午.
 *
 * @author Wen Hao
 */
@Service
@Slf4j
public class SmsBizServiceImpl implements SmsBizService {


    @Resource
    ConfigFieldMapper configFieldMapper;

    @Override
    public String querySmsCodeByField(String fieldName) {
        ConfigField configField = configFieldMapper.selectOne(Wrappers.<ConfigField>lambdaQuery()
                .eq(ConfigField::getField, fieldName));
        return configField == null ? null : configField.getValue();
    }

    @Override
    public Boolean createPlanSendSms(String phone, String advertiser, String orderNumber) {
        // sms模版编码
        String createPlanTemplateCode = querySmsCodeByField(CREATED_PLAN_SMS_NOTIFY);

        JSONObject jsonParam = new JSONObject();
        jsonParam.put("advertiser", advertiser);
        jsonParam.put("orderNo", orderNumber);
        String templateParam = jsonParam.toString();
        log.info("templateParam : {}", templateParam);
        SmsUtil.sendSms(phone, createPlanTemplateCode, templateParam);
        return true;
    }

    @Override
    public Boolean createTaskSendSms(String phone, String advertiser, String orderNumber) {
        // sms模版编码
        String createOrderTemplateCode  = querySmsCodeByField(CREATED_ORDER_SMS_NOTIFY);

        JSONObject jsonParam = new JSONObject();
        jsonParam.put("advertiser", advertiser);
        jsonParam.put("orderNo", orderNumber);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, createOrderTemplateCode, templateParam);
        return true;
    }

    @Override
    public Boolean deliverTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String deliverTaskTemplateCode = querySmsCodeByField(DISTRIBUTED_ORDER_SMS_NOTIFY);
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, deliverTaskTemplateCode, templateParam);
        return true;
    }

    @Override
    public Boolean alarmTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskDeadLineTemplateCode = querySmsCodeByField(REMIND_ORDER_SMS_NOTIFY);
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskDeadLineTemplateCode, templateParam);
        return true;
    }

    @Override
    public Boolean alarmTaskUploadSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskDeadLineTemplateCode = querySmsCodeByField(PUBLISHED_ORDER_SMS_NOTIFY);
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskDeadLineTemplateCode, templateParam);
        return true;
    }


    @Override
    public Boolean taskRejectSendSms(String phone, String cinema, String orderNumber, String advertisingTitle) {
        String taskRejectCode = querySmsCodeByField(REJECT_ORDER_SMS_NOTIFY);
        JSONObject jsonParam = new JSONObject();
        jsonParam.put("cinema", cinema);
        jsonParam.put("orderNo", orderNumber);
        jsonParam.put("advTitle", advertisingTitle);
        String templateParam = jsonParam.toString();
        SmsUtil.sendSms(phone, taskRejectCode, templateParam);
        return true;
    }

}
