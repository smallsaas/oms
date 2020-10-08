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
 * @since 2020-10-08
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

    public PlanMaterial() {
    }

    public PlanMaterial(Long planId, Long materialId) {
        this.planId = planId;
        this.materialId = materialId;
    }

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

      public static final String ID = "id";

      public static final String PLAN_ID = "plan_id";

      public static final String MATERIAL_ID = "material_id";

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
              "}";
    }
}
