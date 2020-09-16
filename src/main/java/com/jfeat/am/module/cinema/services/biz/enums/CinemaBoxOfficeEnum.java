package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/16 6:17 下午.
 * 影院票房级别枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum CinemaBoxOfficeEnum {

    FIVE_MILLION("FIVE_MILLION","五百万"),
    FIFTEEN_MILLION("FIFTEEN_MILLION", "小于一千五百万"),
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
}
