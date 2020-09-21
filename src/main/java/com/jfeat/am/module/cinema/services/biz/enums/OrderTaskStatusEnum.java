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

    TO_BE_CONFIRM("TO_BE_CONFIRM", "待下发"),
    /*------------ 此状态保留 ------------------*/
    /* CONFIRMED("CONFIRMED", "已下发-待投放"), */
    /*---------------------------------------*/
    TO_BE_VERIFY("TO_BE_VERIFY", "待结案-检查投放情况"),
    VERIFIED("VERIFIED", "已结案"),
    ABOLISHED("ABOLISHED", "已作废"),
    FINISHED("FINISHED", "已完成");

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
