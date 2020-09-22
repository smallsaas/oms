package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-21
 */
@TableName("ca_order_material_relation")
public class OrderMaterialRelation extends Model<OrderMaterialRelation> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 鎬昏鍗昳d
     */
      private Long orderId;

      /**
     * 骞垮憡绱犳潗id
     */
      private Long materialId;

    
    public Long getId() {
        return id;
    }

      public OrderMaterialRelation setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrderId() {
        return orderId;
    }

      public OrderMaterialRelation setOrderId(Long orderId) {
          this.orderId = orderId;
          return this;
      }
    
    public Long getMaterialId() {
        return materialId;
    }

      public OrderMaterialRelation setMaterialId(Long materialId) {
          this.materialId = materialId;
          return this;
      }

      public static final String ID = "id";

      public static final String ORDER_ID = "order_id";

      public static final String MATERIAL_ID = "material_id";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "OrderMaterialRelation{" +
              "id=" + id +
                  ", orderId=" + orderId +
                  ", materialId=" + materialId +
              "}";
    }
}
