package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/14 5:59 下午.
 * 广告时间位置枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum TimeSlotEnum {

    IN_ONE_MINUTE("IN_ONE_MINUTE", "一分钟内"),
    AFTER_ONE_MINUTE("AFTER_ONE_MINUTE", "1-3分钟"),
    AFTER_THREE_MINUTES("AFTER_THREE_MINUTES", "3分钟后");

    String value;
    String desc;

    public static TimeSlotEnum getValues(String value) {
        for (TimeSlotEnum timeSlotEnum : values()) {
            if (timeSlotEnum.getValue().equals(value)) {
                return timeSlotEnum;
            }
        }
        return null;
    }
}
