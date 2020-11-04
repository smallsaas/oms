package com.jfeat.am.module.cinema.sms;

/**
 * Created on 2020/11/2 10:16 上午.
 *
 * @author Wen Hao
 */
public interface SmsBizService {

    /**
     * 通过数据字典键值查询短信模版编码
     * @param fieldName 数据字典键值
     * @return
     */
    String querySmsCodeByField(String fieldName);

    /**
     * 广告创建广告计划时发送短信给店小二
     * @param phone 店小二手机号码
     * @param advertiser 广告主名称
     * @param orderNumber 订单编号
     * @return
     */
    Boolean createPlanSendSms(String phone, String advertiser, String orderNumber);

    /**
     * 广告计划创建订单时发送短信给商务人员
     * @param phone 商务手机号码
     * @param advertiser 广告主名称
     * @param orderNumber 订单编号
     * @return
     */
    Boolean createTaskSendSms(String phone, String advertiser, String orderNumber);

    /**
     * 子订单被下发时发送短信给影院方
     * @param phone 影院方手机号码
     * @param cinema 影院名称
     * @param orderNumber 订单编号
     * @param advertisingTitle 广告计划名称
     * @return
     */
    Boolean deliverTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle);

    /**
     * 子订单投放开始时间前一天发送短信给影院方
     * @param phone 影院方手机号码
     * @param cinema 影院名称
     * @param orderNumber 订单编号
     * @param advertisingTitle 广告计划名称
     * @return
     */
    Boolean alarmTaskSendSms(String phone, String cinema, String orderNumber, String advertisingTitle);

    /**
     * 子订单投放结束日期当天发送短信
     * @param phone 影院方手机号码
     * @param cinema 影院名称
     * @param orderNumber 订单编号
     * @param advertisingTitle 广告计划名称
     * @return
     */
    Boolean alarmTaskUploadSendSms(String phone, String cinema, String orderNumber, String advertisingTitle);

    /**
     * 子订单结案失败发送短信
     * @param phone 影院方手机号码
     * @param cinema 影院名称
     * @param orderNumber 订单编号
     * @param advertisingTitle 广告计划名称
     * @return
     */
    Boolean taskRejectSendSms(String phone, String cinema, String orderNumber, String advertisingTitle);
}
