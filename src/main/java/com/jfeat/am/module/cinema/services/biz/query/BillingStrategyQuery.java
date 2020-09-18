package com.jfeat.am.module.cinema.services.biz.query;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/9/16 7:18 下午.
 * 查询计费策略参数
 * @author Wen Hao
 */
@Data
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BillingStrategyQuery {

    /**
     * 城市级别
     */
    String cityLevel;

    /**
     * 票房级别
     */
    String boxOffice;

    /**
     * 广告位
     */
    String timeSlot;

    /**
     * 广告投放类型
     */
    String releaseType;
}
