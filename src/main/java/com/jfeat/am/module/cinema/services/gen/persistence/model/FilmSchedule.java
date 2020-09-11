package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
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
@TableName("ca_film_schedule")
public class FilmSchedule extends Model<FilmSchedule> {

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
     * 褰辩墖id
     */
      private Long filmId;

      /**
     * 褰辩墖鍚嶇О
     */
      private String filmName;

      /**
     * 鍑哄搧鍦板尯
     */
      private String manufactureAreas;

      /**
     * 褰辩墖鍑哄搧鏂�
     */
      private String producer;

      /**
     * 鎾斁寮�濮嬫椂闂�
     */
      private Date filmStartTime;

      /**
     * 鎾斁缁撴潫鏃堕棿
     */
      private Date filmEndTime;

      /**
     * 涓婃槧鐘舵�侊紙鏈笂鏄狅紝涓婃槧涓紝宸蹭笂鏄狅級
     */
      private String status;

    private Date createdTime;

      /**
     * 鏇存柊鏃堕棿
     */
      private Date updateTime;

    
    public Long getId() {
        return id;
    }

      public FilmSchedule setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public FilmSchedule setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public FilmSchedule setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public Long getFilmId() {
        return filmId;
    }

      public FilmSchedule setFilmId(Long filmId) {
          this.filmId = filmId;
          return this;
      }
    
    public String getFilmName() {
        return filmName;
    }

      public FilmSchedule setFilmName(String filmName) {
          this.filmName = filmName;
          return this;
      }
    
    public String getManufactureAreas() {
        return manufactureAreas;
    }

      public FilmSchedule setManufactureAreas(String manufactureAreas) {
          this.manufactureAreas = manufactureAreas;
          return this;
      }
    
    public String getProducer() {
        return producer;
    }

      public FilmSchedule setProducer(String producer) {
          this.producer = producer;
          return this;
      }
    
    public Date getFilmStartTime() {
        return filmStartTime;
    }

      public FilmSchedule setFilmStartTime(Date filmStartTime) {
          this.filmStartTime = filmStartTime;
          return this;
      }
    
    public Date getFilmEndTime() {
        return filmEndTime;
    }

      public FilmSchedule setFilmEndTime(Date filmEndTime) {
          this.filmEndTime = filmEndTime;
          return this;
      }
    
    public String getStatus() {
        return status;
    }

      public FilmSchedule setStatus(String status) {
          this.status = status;
          return this;
      }
    
    public Date getCreatedTime() {
        return createdTime;
    }

      public FilmSchedule setCreatedTime(Date createdTime) {
          this.createdTime = createdTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public FilmSchedule setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }

      public static final String ID = "id";

      public static final String ORG_ID = "org_id";

      public static final String ORG_TAG = "org_tag";

      public static final String FILM_ID = "film_id";

      public static final String FILM_NAME = "film_name";

      public static final String MANUFACTURE_AREAS = "manufacture_areas";

      public static final String PRODUCER = "producer";

      public static final String FILM_START_TIME = "film_start_time";

      public static final String FILM_END_TIME = "film_end_time";

      public static final String STATUS = "status";

      public static final String CREATED_TIME = "created_time";

      public static final String UPDATE_TIME = "update_time";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "FilmSchedule{" +
              "id=" + id +
                  ", orgId=" + orgId +
                  ", orgTag=" + orgTag +
                  ", filmId=" + filmId +
                  ", filmName=" + filmName +
                  ", manufactureAreas=" + manufactureAreas +
                  ", producer=" + producer +
                  ", filmStartTime=" + filmStartTime +
                  ", filmEndTime=" + filmEndTime +
                  ", status=" + status +
                  ", createdTime=" + createdTime +
                  ", updateTime=" + updateTime +
              "}";
    }
}
