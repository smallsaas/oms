package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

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
     * 订单编号
     */
      private String orderNumber;

      /**
     * 预计最大费用
     */
      private BigDecimal fee;

    /**
     * 排期开始日期
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date releaseStartTime;

    /**
     * 排期结束日期
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date releaseEndTime;

      /**
     *订单状态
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

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    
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

    public Date getReleaseStartTime() {
        return releaseStartTime;
    }

    public PlanningOrder setReleaseStartTime(Date releaseStartTime) {
        this.releaseStartTime = releaseStartTime;
        return this;
    }

    public Date getReleaseEndTime() {
        return releaseEndTime;
    }

    public PlanningOrder setReleaseEndTime(Date releaseEndTime) {
        this.releaseEndTime = releaseEndTime;
        return this;
    }

    public Date getCreatedTime() {
        return createTime;
    }

    public PlanningOrder setCreatedTime(Date createdTime) {
        this.createTime = createdTime;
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

      public static final String REALEASE_START_TIME = "release_start_time";

      public static final String REALEASE_END_TIME = "release_end_time";

     public static final String CREATE_TIME = "create_time";


      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "PlanningOrder{" +
                "id=" + id +
                ", orgId=" + orgId +
                ", orgTag='" + orgTag + '\'' +
                ", planId=" + planId +
                ", orderNumber='" + orderNumber + '\'' +
                ", fee=" + fee +
                ", releaseStartTime=" + releaseStartTime +
                ", releaseEndTime=" + releaseEndTime +
                ", status='" + status + '\'' +
                ", advertiserId=" + advertiserId +
                ", assistantId=" + assistantId +
                ", createdTime=" + createTime +
                '}';
    }
}
