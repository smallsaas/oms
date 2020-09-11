package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@TableName("ca_planning_order")
public class PlanningOrder extends Model<PlanningOrder> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 鎵�灞炵粍缁嘔D
     */
      private Long orgId;

      /**
     * 缁勭粐鏍囧織
     */
      private String orgTag;

      /**
     * 骞垮憡璁″垝id
     */
      private Long planId;

      /**
     * 璁㈠崟缂栧彿
     */
      private String orderNumber;

      /**
     * 棰勮鏈�澶ч绠�
     */
      private BigDecimal fee;

      /**
     * 璁㈠崟鐘舵�侊紙鎵ц涓�佸凡浣滃簾銆佹墽琛屽畬姣曪級
     */
      private String status;

      /**
     * 骞垮憡涓籭d
     */
      private Long advertiserId;

      /**
     * 搴楀皬浜宨d
     */
      private Long assistantId;

    
    public Long getId() {
        return id;
    }

      public PlanningOrder setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public PlanningOrder setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public PlanningOrder setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public Long getPlanId() {
        return planId;
    }

      public PlanningOrder setPlanId(Long planId) {
          this.planId = planId;
          return this;
      }
    
    public String getOrderNumber() {
        return orderNumber;
    }

      public PlanningOrder setOrderNumber(String orderNumber) {
          this.orderNumber = orderNumber;
          return this;
      }
    
    public BigDecimal getFee() {
        return fee;
    }

      public PlanningOrder setFee(BigDecimal fee) {
          this.fee = fee;
          return this;
      }
    
    public String getStatus() {
        return status;
    }

      public PlanningOrder setStatus(String status) {
          this.status = status;
          return this;
      }
    
    public Long getAdvertiserId() {
        return advertiserId;
    }

      public PlanningOrder setAdvertiserId(Long advertiserId) {
          this.advertiserId = advertiserId;
          return this;
      }
    
    public Long getAssistantId() {
        return assistantId;
    }

      public PlanningOrder setAssistantId(Long assistantId) {
          this.assistantId = assistantId;
          return this;
      }

      public static final String ID = "id";

      public static final String ORG_ID = "org_id";

      public static final String ORG_TAG = "org_tag";

      public static final String PLAN_ID = "plan_id";

      public static final String ORDER_NUMBER = "order_number";

      public static final String FEE = "fee";

      public static final String STATUS = "status";

      public static final String ADVERTISER_ID = "advertiser_id";

      public static final String ASSISTANT_ID = "assistant_id";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "Order{" +
              "id=" + id +
                  ", orgId=" + orgId +
                  ", orgTag=" + orgTag +
                  ", planId=" + planId +
                  ", orderNumber=" + orderNumber +
                  ", fee=" + fee +
                  ", status=" + status +
                  ", advertiserId=" + advertiserId +
                  ", assistantId=" + assistantId +
              "}";
    }
}
