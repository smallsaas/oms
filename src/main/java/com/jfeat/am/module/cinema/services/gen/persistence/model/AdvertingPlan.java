package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@TableName("ca_adverting_plan")
public class AdvertingPlan extends Model<AdvertingPlan> {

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
     * 计划编号
     */
      private String planNumber;

      /**
     * 广告名称
     */
      private String name;

      /**
     * 广告预算
     */
      private BigDecimal budget;

      /**
     * 投放开始日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date releaseStartTime;

      /**
     * 投放结束日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date releaseEndTime;

      /**
     * 广告类型
     */
      private String type;

      /**
     * 广告时长
     */
      private Integer duration;

    /**
     * 申请时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

      /**
     * 已选区域
     */
      private String district;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

      /**
     * 璇存槑 澶囨敞
     */
      private String note;

      /**
     * 骞垮憡璁″垝鐘舵�侊紙寰呭鏍搞�佸凡瀹℃牳銆佸凡涓嬪崟銆佸凡鎷掔粷锛�
     */
      private String status;

      /**
     * 鎷掔粷鍘熷洜
     */
      private String reason;

    
    public Long getId() {
        return id;
    }

      public AdvertingPlan setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public AdvertingPlan setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public AdvertingPlan setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public Long getAdvertiserId() {
        return advertiserId;
    }

      public AdvertingPlan setAdvertiserId(Long advertiserId) {
          this.advertiserId = advertiserId;
          return this;
      }
    
    public Long getAssistantId() {
        return assistantId;
    }

      public AdvertingPlan setAssistantId(Long assistantId) {
          this.assistantId = assistantId;
          return this;
      }
    
    public String getPlanNumber() {
        return planNumber;
    }

      public AdvertingPlan setPlanNumber(String planNumber) {
          this.planNumber = planNumber;
          return this;
      }
    
    public String getName() {
        return name;
    }

      public AdvertingPlan setName(String name) {
          this.name = name;
          return this;
      }
    
    public BigDecimal getBudget() {
        return budget;
    }

      public AdvertingPlan setBudget(BigDecimal budget) {
          this.budget = budget;
          return this;
      }
    
    public Date getReleaseStartTime() {
        return releaseStartTime;
    }

      public AdvertingPlan setReleaseStartTime(Date releaseStartTime) {
          this.releaseStartTime = releaseStartTime;
          return this;
      }
    
    public Date getReleaseEndTime() {
        return releaseEndTime;
    }

      public AdvertingPlan setReleaseEndTime(Date releaseEndTime) {
          this.releaseEndTime = releaseEndTime;
          return this;
      }
    
    public String getType() {
        return type;
    }

      public AdvertingPlan setType(String type) {
          this.type = type;
          return this;
      }
    
    public Integer getDuration() {
        return duration;
    }

      public AdvertingPlan setDuration(Integer duration) {
          this.duration = duration;
          return this;
      }
    
    public String getDistrict() {
        return district;
    }

      public AdvertingPlan setDistrict(String district) {
          this.district = district;
          return this;
      }

    public Date getApplyTime() {
        return applyTime;
    }

    public AdvertingPlan setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
        return this;
    }

    public Date getCreateTime() {
        return createTime;
    }

      public AdvertingPlan setCreateTime(Date createdTime) {
          this.createTime = createdTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public AdvertingPlan setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }
    
    public String getNote() {
        return note;
    }

      public AdvertingPlan setNote(String note) {
          this.note = note;
          return this;
      }
    
    public String getStatus() {
        return status;
    }

      public AdvertingPlan setStatus(String status) {
          this.status = status;
          return this;
      }
    
    public String getReason() {
        return reason;
    }

      public AdvertingPlan setReason(String reason) {
          this.reason = reason;
          return this;
      }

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

    @Override
    public String toString() {
        return "AdvertingPlan{" +
                "id=" + id +
                ", orgId=" + orgId +
                ", orgTag='" + orgTag + '\'' +
                ", advertiserId=" + advertiserId +
                ", assistantId=" + assistantId +
                ", planNumber='" + planNumber + '\'' +
                ", name='" + name + '\'' +
                ", budget=" + budget +
                ", releaseStartTime=" + releaseStartTime +
                ", releaseEndTime=" + releaseEndTime +
                ", type='" + type + '\'' +
                ", duration='" + duration + '\'' +
                ", applyTime=" + applyTime +
                ", district='" + district + '\'' +
                ", createdTime=" + createTime +
                ", updateTime=" + updateTime +
                ", note='" + note + '\'' +
                ", status='" + status + '\'' +
                ", reason='" + reason + '\'' +
                '}';
    }
}
