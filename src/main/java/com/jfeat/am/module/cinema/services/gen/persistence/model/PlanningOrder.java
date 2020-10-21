package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;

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
@EqualsAndHashCode(callSuper = true)
@TableName("ca_planning_order")
public class PlanningOrder extends Model<PlanningOrder> {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 组织id
     */
    private Long orgId;

    /**
     * 组织标签
     */
    private String orgTag;

    /**
     * 广告计划id
     */
    private Long planId;

    /**
     * 订单编号
     */
    @NotNull
    private String orderNumber;

    /**
     * 预计最大费用
     */
    private BigDecimal fee;

    /**
     * 排期开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseStartTime;

    /**
     * 排期结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseEndTime;

    /**
     * 订单状态
     */
    private String status;

    /**
     * 广告主id
     */
    private Long advertiserId;

    /**
     * 店小二id
     */
    private Long assistantId;

    /**
     * 结案报告文件名称
     */
    private String reportFileName;

    /**
     * 结案报告文件url
     */
    private String reportFileUrl;

    /**
     * 总场次
     */
    private Integer round;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;


    public static final String ID = "id";

    public static final String ORG_ID = "org_id";

    public static final String ORG_TAG = "org_tag";

    public static final String PLAN_ID = "plan_id";

    public static final String ORDER_NUMBER = "order_number";

    public static final String FEE = "fee";

    public static final String STATUS = "status";

    public static final String ADVERTISER_ID = "advertiser_id";

    public static final String REALEASE_START_TIME = "release_start_time";

    public static final String REALEASE_END_TIME = "release_end_time";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";


    @Override
    protected Serializable pkVal() {
        return this.id;
    }

}
