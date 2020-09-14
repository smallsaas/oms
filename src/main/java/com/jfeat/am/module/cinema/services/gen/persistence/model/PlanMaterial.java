package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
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
 * @since 2020-09-11
 */
@TableName("ca_plan_material")
public class PlanMaterial extends Model<PlanMaterial> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 骞垮憡璁″垝id
     */
      private Long planId;

      /**
     * 骞垮憡绱犳潗id
     */
      private Long materialId;

      /**
     * 鍒涘缓鏃堕棿
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date createTime;

      /**
     * 鍒涘缓鏃堕棿
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date updateTime;

      /**
     * 璇存槑 澶囨敞
     */
      private String note;

    
    public Long getId() {
        return id;
    }

      public PlanMaterial setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getPlanId() {
        return planId;
    }

      public PlanMaterial setPlanId(Long planId) {
          this.planId = planId;
          return this;
      }
    
    public Long getMaterialId() {
        return materialId;
    }

      public PlanMaterial setMaterialId(Long materialId) {
          this.materialId = materialId;
          return this;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public PlanMaterial setCreateTime(Date createTime) {
          this.createTime = createTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public PlanMaterial setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }
    
    public String getNote() {
        return note;
    }

      public PlanMaterial setNote(String note) {
          this.note = note;
          return this;
      }

      public static final String ID = "id";

      public static final String PLAN_ID = "plan_id";

      public static final String MATERIAL_ID = "material_id";

      public static final String CREATE_TIME = "create_time";

      public static final String UPDATE_TIME = "update_time";

      public static final String NOTE = "note";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "PlanMaterial{" +
              "id=" + id +
                  ", planId=" + planId +
                  ", materialId=" + materialId +
                  ", createTime=" + createTime +
                  ", updateTime=" + updateTime +
                  ", note=" + note +
              "}";
    }
}
