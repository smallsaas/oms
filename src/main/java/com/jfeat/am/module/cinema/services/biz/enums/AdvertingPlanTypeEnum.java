package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/14 6:13 下午.
 * 广告计划类型枚举
 * @author Wen Hao
 */

@Getter
@AllArgsConstructor
public enum AdvertingPlanTypeEnum {
    BY_FILM("BY_FILM", "按电影"),
    BY_ROUND("BY_ROUND", "按场次");

    String value;
    String desc;

    public static AdvertingPlanTypeEnum getValues(String value) {
        for (AdvertingPlanTypeEnum advertingPlanTypeEnum : values()) {
            if (advertingPlanTypeEnum.getValue().equals(value)) {
                return advertingPlanTypeEnum;
            }
        }
        return null;
    }
}
