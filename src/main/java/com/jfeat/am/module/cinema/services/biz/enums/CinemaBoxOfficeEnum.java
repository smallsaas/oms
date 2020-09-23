package com.jfeat.am.module.cinema.services.biz.enums;

import com.jfeat.am.module.cinema.constant.CommonConstant;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

/**
 * Created on 2020/9/16 6:17 下午.
 * 影院票房级别枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum CinemaBoxOfficeEnum {

    EIGHT_MILLION("EIGHT_MILLION","小于等于八百万"),
    MORE_THAN_EIGHT_MILLION("MORE_THAN_EIGHT_MILLION", "小于一千五百万 大于八百万"),
    MORE_THAN_FIFTEEN_MILLION("MORE_THAN_FIFTEEN_MILLION","超过一千五百万");

    String value;
    String desc;

    public static CinemaBoxOfficeEnum getByValue(String value) {
        for (CinemaBoxOfficeEnum cinemaBoxOfficeEnum : values()) {
            if (cinemaBoxOfficeEnum.getValue().equals(value)) {
                return cinemaBoxOfficeEnum;
            }
        }
        return null;
    }

    public static String getByValue(BigDecimal value) {
        if (value == null) {
            return null;
        }
        // 超过1500万
        if (CommonConstant.FIFTEEN_MILLION.compareTo(value) <  0)  {
            return MORE_THAN_FIFTEEN_MILLION.getValue();
        }
        // 超过800万
        if (CommonConstant.EIGHT_MILLION.compareTo(value) < 0) {
            return MORE_THAN_EIGHT_MILLION.getValue();
        }
        //
        return EIGHT_MILLION.getValue();
    }
}
