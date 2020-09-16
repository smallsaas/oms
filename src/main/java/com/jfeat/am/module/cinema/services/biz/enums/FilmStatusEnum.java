package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/16 10:24 上午.
 * 影片上映状态枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum FilmStatusEnum {
    ON_SCREEN("ON_SCREEN", "上映中"),
    BE_SOON("BE_SOON", "即将上映");

    String value;
    String desc;

    public static FilmStatusEnum getByValue(String value) {
        for (FilmStatusEnum filmStatusEnum : values()) {
            if (filmStatusEnum.getValue().equals(value)) {
                return filmStatusEnum;
            }
        }
        return null;
    }
}
