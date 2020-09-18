package com.jfeat.am.module.cinema.services.biz.bo;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

/**
 * Created on 2020/9/17 10:04 上午.
 * 子订单创建BO
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderTaskCreateBO {

    /**
     * 影院id
     */
    Long cinemaId;

    /**
     * 城市级别
     */
    String cityLevel;

    /**
     * 影厅数
     */
    Integer roomNumber;

    /**
     * 影院票房
     */
    BigDecimal officeBox;

    /**
     * 预算
     */
    BigDecimal budget;
}
