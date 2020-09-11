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
@TableName("ca_plan_film")
public class PlanFilm extends Model<PlanFilm> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 骞垮憡璁″垝id
     */
      private Long planId;

      /**
     * 褰辩墖id
     */
      private Long filmId;

    
    public Long getId() {
        return id;
    }

      public PlanFilm setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getPlanId() {
        return planId;
    }

      public PlanFilm setPlanId(Long planId) {
          this.planId = planId;
          return this;
      }
    
    public Long getFilmId() {
        return filmId;
    }

      public PlanFilm setFilmId(Long filmId) {
          this.filmId = filmId;
          return this;
      }

      public static final String ID = "id";

      public static final String PLAN_ID = "plan_id";

      public static final String FILM_ID = "film_id";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "PlanFilm{" +
              "id=" + id +
                  ", planId=" + planId +
                  ", filmId=" + filmId +
              "}";
    }
}
