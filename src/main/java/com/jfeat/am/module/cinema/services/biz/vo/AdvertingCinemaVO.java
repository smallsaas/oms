package com.jfeat.am.module.cinema.services.biz.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class AdvertingCinemaVO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long cinemaId;

    /**
     * 影院名称
     */
    private String cinemaName;

    /**
     * 影院城市
     */
    private String city;

    /**
     * 影院详细地址
     */
    private String cinemaAddress;

    /**
     * 影院联系人
     */
    private String contactName;

    /**
     * 影院联系人电话
     */
    private String contact;

}
