package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Code generator
 * @since 2020-09-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ca_plan_operate_log")
public class PlanOperateLog extends Model<PlanOperateLog> {

    private static final long serialVersionUID = 1L;

    public PlanOperateLog() {};

    public PlanOperateLog(Long planId, Long operator, String status, String note) {
        this.planId = planId;
        this.operator = operator;
        this.status = status;
        this.note = note;
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 计划id
     */
    private Long planId;

    /**
     * 操作人
     */
    private Long operator;

    /**
     * 状态
     */
    private String status;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 备注
     */
    private String note;

    public static final String ID = "id";

    public static final String PLAN_ID = "plan_id";

    public static final String OPERATOR = "operator";

    public static final String STATUS = "status";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";

    public static final String NOTE = "note";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }


}
