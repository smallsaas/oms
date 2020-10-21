package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@TableName("ca_order_task")
public class OrderTask extends Model<OrderTask> {

    private static final long serialVersionUID=1L;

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
     * 店小二id
     */
    private Long assistantId;

    /**
     * 总订单id
     */
    private Long planningOrderId;

    /**
     * 广告计划id
     */
    private Long planId;

    /**
     * 子订单编号
     */
    @NotNull
    private String taskNumber;

    /**
     * 电影id
     */
    private Long filmId;

    /**
     * 投放类型，贴片、按场次
     */
    private String releaseType;

    @JsonFormat(pattern="yyyy-MM-dd")
    private Date filmStartDate;

    @JsonFormat(pattern="yyyy-MM-dd")
    private Date filmEndDate;

    /**
     * 影院id
     */
    private Long cinemaId;

    /**
     * 场次
     */
    private Integer round;

    /**
     * 广告位
     */
    private String timeSlot;

    /**
     * 播放厅数
     */
    private Integer roomNumber;

    /**
     * 订单状态（待投放、投放中、投放结束、已结案、已结算 ）
     */
    private String status;

    /**
     * 子订单预算
     */
    private BigDecimal budget;

    /**
     * 结案文件名称
     */
    private String reportFileName;

    /**
     * 结案文件url路径
     */
    private String reportFileUrl;

    /**
     * 订单创建日期
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 审核拒绝原因
     */
    private String reason;

    /**
     * 投放开始时间提醒标记
     */
    private String startAlarm;

    /**
     * 投放结束时间提醒标记
     */
    private String endAlarm;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;


    public static final String ID = "id";

    public static final String ORG_ID = "org_id";

    public static final String ORG_TAG = "org_tag";

    public static final String PLANNING_ORDER_ID = "planning_order_id";

    public static final String TASK_NUMBER = "task_number";

    public static final String CINEMA_ID = "cinema_id";

    public static final String STATUS = "status";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }
}
