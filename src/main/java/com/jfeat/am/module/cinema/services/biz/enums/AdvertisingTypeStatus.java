package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/18 11:05 上午.
 * 广告类型枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum AdvertisingTypeStatus {
    SCREEN("SCREEN", "银幕"),
    SCENES("SCENES", "场景");
    String value;
    String desc;

    public static AdvertisingTypeStatus getByValue(String value) {
        for (AdvertisingTypeStatus advertisingTypeStatus : values()) {
            if (advertisingTypeStatus.getValue().equals(value)) {
                return advertisingTypeStatus;
            }
        }
        return null;
    }
}
