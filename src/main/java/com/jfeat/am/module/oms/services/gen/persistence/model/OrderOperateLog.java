package com.jfeat.am.module.oms.services.gen.persistence.model;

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
@TableName("t_oms_order_operate_log")
public class OrderOperateLog extends Model<OrderOperateLog> {

    private static final long serialVersionUID = 1L;

    public OrderOperateLog() {
    }

    public OrderOperateLog(Long orderId, Long operator, String status, String note) {
        this.orderId = orderId;
        this.operator = operator;
        this.status = status;
        this.note = note;
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单id
     */
    private Long orderId;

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

    public static final String ORDER_ID = "order_id";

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
