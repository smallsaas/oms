package com.jfeat.am.module.cinema.services.gen.persistence.model;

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
@TableName("ca_plan_cinema")
public class PlanCinema extends Model<PlanCinema> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 骞垮憡璁″垝id
     */
      private Long planId;

      /**
     * 褰遍櫌id
     */
      private Long cinemaId;

    
    public Long getId() {
        return id;
    }

      public PlanCinema setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getPlanId() {
        return planId;
    }

      public PlanCinema setPlanId(Long planId) {
          this.planId = planId;
          return this;
      }
    
    public Long getCinemaId() {
        return cinemaId;
    }

      public PlanCinema setCinemaId(Long cinemaId) {
          this.cinemaId = cinemaId;
          return this;
      }

      public static final String ID = "id";

      public static final String PLAN_ID = "plan_id";

      public static final String CINEMA_ID = "cinema_id";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "PlanCinema{" +
              "id=" + id +
                  ", planId=" + planId +
                  ", cinemaId=" + cinemaId +
              "}";
    }
}
