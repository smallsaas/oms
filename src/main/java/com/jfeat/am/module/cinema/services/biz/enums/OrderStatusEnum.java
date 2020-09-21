package com.jfeat.am.module.cinema.services.biz.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

/**
 * Created on 2020/9/11 7:07 下午.
 *
 * 订单状态
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum OrderStatusEnum {

    EXECUTING("EXECUTING", "执行中"),
    /*------------ 此状态保留 ------------------*/
    /* TO_BE_VERIFY("TO_BE_VERIFY", "待结案"), */
    /*----------------------------------------*/
    TO_BE_CONFIRM("TO_BE_CONFIRM", "待确认-广告主"),
    VERIFIED("VERIFIED", "待结算-已结案"),
    FINISHED("FINISHED", "已结算"),
    ABOLISHED("ABOLISHED", "已作废");

    private String value;
    private String desc;

    public static OrderStatusEnum getByValue(String value) {
        for (OrderStatusEnum orderStatusEnum : values()) {
            if (orderStatusEnum.getValue().equals(value)) {
                return orderStatusEnum;
            }
        }
        return null;
    }
}
