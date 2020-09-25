package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Code generator
 * @since 2020-09-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ca_billing_strategy")
public class BillingStrategy extends Model<BillingStrategy> {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 策略名称
     */
    @NotNull
    private String name;

    /**
     * 城市级别
     */
    private String cityLevel;

    /**
     * 票房级别
     */
    private String boxOffice;

    /**
     * 广告位（时间段）
     */
    private String timeSlot;

    /**
     * 广告投放类型
     */
    private String releaseType;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 刊例价（零售价）
     */
    private BigDecimal retailPrice;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 备注
     */
    private String note;

    public static final String ID = "id";

    public static final String CITY_LEVEL = "city_level";

    public static final String BOX_OFFICE = "box_office";

    public static final String TIME_SLOT = "time_slot";

    public static final String PRICE = "price";

    public static final String RETAIL_PRICE = "retail_price";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }

}
