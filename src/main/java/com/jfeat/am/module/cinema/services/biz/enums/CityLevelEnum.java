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

    TIER_1_CITY("TIER_1_CITY", "A1级城市"),
    TIER_2_CITY("TIER_2_CITY", "A2级城市"),
    TIER_3_CITY("TIER_3_CITY", "A3级城市"),
    TIER_4_CITY("TIER_4_CITY", "A4级城市"),
    TIER_5_CITY("TIER_5_CITY", "A5级城市");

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
