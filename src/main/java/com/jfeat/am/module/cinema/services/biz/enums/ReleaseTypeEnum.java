package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/17 2:11 下午.
 * 广告投放类型枚举
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum ReleaseTypeEnum {

    BY_FILM("BY_FILM", "贴片"),
    BY_ROUNDS("BY_ROUNDS", "按场次");
    String value;
    String desc;

    public static ReleaseTypeEnum getValues(String value) {
        for (ReleaseTypeEnum releaseTypeEnum : values()) {
            if (releaseTypeEnum.getValue().equals(value)) {
                return releaseTypeEnum;
            }
        }
        return null;
    }
}
