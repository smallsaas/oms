package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.jfeat.am.module.cinema.util.validation.Duration;
import lombok.Data;
import lombok.EqualsAndHashCode;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ca_adverting_plan")
public class AdvertingPlan extends Model<AdvertingPlan> {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属组织ID
     */
    private Long orgId;

    /**
     * 组织标志
     */
    private String orgTag;

    /**
     * 广告主id
     */
    private Long advertiserId;

    /**
     * 影片id 可为空
     */
    private Long filmId;

    /**
     * 店小二id
     */
    private Long assistantId;

    /**
     * 计划编号
     */
    @NotNull
    private String planId;

    /**
     * 计划编号
     */
    @NotNull
    private String planNumber;

    /**
     * 广告名称
     */
    @NotNull
    private String name;

    /**
     * 广告播放时间段（一分钟内、1-3分钟、3分钟后）
     */
    private String timeSlot;

    /**
     * 广告预算
     */
    private BigDecimal budget;

    /**
     * 投放开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseStartTime;

    /**
     * 投放类型 (贴片，场次)
     */
    private String releaseType;

    /**
     * 投放结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseEndTime;


    /**
     * 广告类型
     */
    private String type;

    /**
     * 广告时长
     */
    @Duration(message = "请输入正确的广告时长")
    private Integer duration;

    /**
     * 申请时间 (审核通过时间)
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    /**
     * 已选区域
     */
    private String district;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 说明 备注
     */
    private String note;

    /**
     * 广告计划状态（待审核、已审核、已下单、已拒绝）
     */
    private String status;

    /**
     * 拒绝原因
     */
    private String reason;


    public static final String ID = "id";

    public static final String ORG_ID = "org_id";

    public static final String ORG_TAG = "org_tag";

    public static final String ADVERTISER_ID = "advertiser_id";

    public static final String ASSISTANT_ID = "assistant_id";

    public static final String PLAN_NUMBER = "plan_number";

    public static final String NAME = "name";

    public static final String BUDGET = "budget";

    public static final String RELEASE_START_TIME = "release_start_time";

    public static final String RELEASE_END_TIME = "release_end_time";

    public static final String TYPE = "type";

    public static final String DURATION = "duration";

    public static final String DISTRICT = "district";

    public static final String APPLY_TIME = "apply_time";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";

    public static final String NOTE = "note";

    public static final String STATUS = "status";

    public static final String REASON = "reason";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }

}
