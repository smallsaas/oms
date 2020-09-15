package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/12 9:18 上午.
 *
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum OrderTaskStatusEnum {

    TO_BE_CONFIRM("TO_BE_CONFIRM", "待确定"),
    CONFIRMED("CONFIRMED", "已确定-发送给影院方"),
    TO_BE_END("TO_BE_END", "待结案"),
    TO_BE_SETTLED("TO_BE_SETTLED", "已结案-待结算"),
    FINISHED("FINISHED", "已结算"),
    ABOLISHED("ABOLISHED", "已作废");

    private String value;
    private String desc;

    public static OrderTaskStatusEnum getByValue(String value) {
        for (OrderTaskStatusEnum orderTaskStatusEnum : values()) {
            if (orderTaskStatusEnum.getValue().equals(value)) {
                return orderTaskStatusEnum;
            }
        }
        return null;
    }
}
