package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Code generator
 * @since 2020-09-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ca_order_material_relation")
public class OrderMaterialRelation extends Model<OrderMaterialRelation> {

    private static final long serialVersionUID = 1L;

    public OrderMaterialRelation() {}

    public OrderMaterialRelation(Long orderId, Long materialId) {
        this.orderId = orderId;
        this.materialId = materialId;
    }

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单id
     */
    private Long orderId;

    /**
     * 素材id
     */
    private Long materialId;


    public static final String ID = "id";

    public static final String ORDER_ID = "order_id";

    public static final String MATERIAL_ID = "material_id";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }

}
