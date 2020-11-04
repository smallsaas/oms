package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import com.jfeat.am.module.cinema.services.biz.vo.OperateLogVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDTaskOperateLogService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by vincent on 2017/10/19.
 */
public interface TaskOperateLogService extends CRUDTaskOperateLogService {

    /**
     * 获取子订单的时间线日志
     * @param taskId 子订单id
     */
    List<OperateLogVO> listOperateLogByTaskId(Long taskId);

    default String getCreateOperateNote(LocalDateTime time) {
        String template = "订单时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getCancelOperateNote(LocalDateTime time) {
        String template ="订单取消时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getDeliverOperateNote(LocalDateTime time) {
        String template = "商务助理下发订单\n" +
                "下发时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getConfirmOperateNote(LocalDateTime time) {
        String template = "影院查收订单\n" +
                "查收时间时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getProviderOperateNote(String fileName, LocalDateTime time) {
        String template = "影院上传结案文件：%s\n" +
                "上传时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, fileName, formatTime);
    }

    default String getProvidersOperateNote(List<String> fileNameList, LocalDateTime time) {
        StringBuilder stringBuilder = new StringBuilder();
        for(String fileName : fileNameList) {
            String fileNames = fileName + "; ";
           stringBuilder.append(fileNames);
        }
        String fileName = stringBuilder.toString();
        String template = "影院上传结案文件：%s\n" +
                "上传时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, fileName, formatTime);
    }


    default String getVerifyOperateNote(LocalDateTime time) {
        String template = "商务确认结案\n" +
                "结案时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }

    default String getRejectOperateNote(LocalDateTime time, String reason) {
        String template = "商务审核拒绝结案\n" +
                "拒绝原因：%s\n" +
                "审核时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, reason, formatTime);
    }

    default String getFinishOperateNote(LocalDateTime time) {
        String template = "订单已结算完成\n" +
                "完成时间：%s";
        String formatTime = time.format(CommonConstant.TIME_FORMAT);
        return String.format(template, formatTime);
    }
}