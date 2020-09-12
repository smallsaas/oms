package com.jfeat.am.module.cinema.services.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Created on 2020/9/12 9:13 上午.
 *
 * @author Wen Hao
 */
@Getter
@AllArgsConstructor
public enum PlanStatusEnum {
    TO_BE_AUDIT("TO_BE_AUDIT", "待审核"),
    AUDIT_PASS("AUDIT_PASS", "审核通过"),
    ORDER_PLACED("ORDER_PLACED", "已下单"),
    ABOLISHED("ABOLISHED", "已作废");

    private String value;
    private String desc;

    public static PlanStatusEnum getByValue(String value) {
        for (PlanStatusEnum planStatusEnum : values()) {
            if (planStatusEnum.getValue().equals(value)) {
                return planStatusEnum;
            }
        }
        return null;
    }
}
