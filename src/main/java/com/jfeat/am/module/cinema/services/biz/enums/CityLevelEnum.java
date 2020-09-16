package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/16 6:13 下午.
 * 城市级别枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum CityLevelEnum {

    TIER_1_CITY("TIER_1_CITY", "一线城市"),
    TIER_2_CITY("TIER_2_CITY", "二线城市"),
    TIER_3_CITY("TIER_3_CITY", "三线城市");

    String value;
    String desc;

    public static CityLevelEnum getByValue(String value) {
        for (CityLevelEnum cityLevelEnum : values()) {
            if (cityLevelEnum.getValue().equals(value)) {
                return cityLevelEnum;
            }
        }
        return null;
    }
}
