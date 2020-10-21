package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDOrderOperateLogService;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface OrderOperateLogService extends CRUDOrderOperateLogService {

    /**
     * 获取订单的时间线日志
     * @param orderId 订单id
     */
    List<OperateLogVO> listOperateLogByOrderId(Long orderId);

    default String getCreateOperateNote(LocalDateTime time) {
        String template = "订单时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getTobeVerifyNote(LocalDateTime time) {
        String template = "订单更新为待结案状态\n" +
                "更新时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getCancelOperateNode(LocalDateTime time) {
        String template = "订单已取消\n" +
                "取消时间: %s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getProvideOperateNote(LocalDateTime time) {
        String template = "销售助理提交了结案请求\n" +
                "提交时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getConfirmOperateNote(LocalDateTime time) {
        String template = "广告主确认结案\n" +
                "确认时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getSettleOperateNote(LocalDateTime time) {
        String template = "销售助理结算订单\n" +
                "结算时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }
}