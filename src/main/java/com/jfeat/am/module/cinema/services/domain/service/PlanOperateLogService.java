package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDPlanOperateLogService;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface PlanOperateLogService extends CRUDPlanOperateLogService {

    /**
     * 获取计划下时间线日志
     * @param planId 广告计划id
     */
    List<OperateLogVO> listOperateLogByPlanId(Long planId);

    /**
     * 创建广告计划时日志内容
     * @param time 时间
     */
    default String getCreateNote(LocalDateTime time) {
        String template = "等待销售助理审核\n" +
                "申请时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    /**
     * 审核通过时日志内容
     * @param time 时间
     */
    default String getReviewPassNote(LocalDateTime time) {
        String template = "审核时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getReviewRejectNote(LocalDateTime time, String reason) {
        String template = "广告计划审核不通过\n" +
                "原因：%s\n" +
                "审核时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, reason, formatTime);
    }

    default String getReReviewNote(LocalDateTime time) {
        String template = "再次提交审核申请\n" +
                "提交时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getCloseNote(LocalDateTime time) {
        String template = "关闭广告计划\n" +
                "关闭时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    /**
     * 下订单是日志内容
     * @param time 时间
     * @return
     */
    default String getOrderNote(LocalDateTime time) {
        String template = "下单时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }



}