package com.jfeat.am.module.cinema.services.gen.persistence.model;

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
@TableName("ca_film_schedule")
public class FilmSchedule extends Model<FilmSchedule> {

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
     * 影片id
     */
      private Long filmId;

      /**
     * 影片名称
     */
      private String filmName;

      /**
     * 出品地区
     */
      private String manufactureAreas;

      /**
     * 影片出品方
     */
      private String producer;

      /**
     * 播放开始时间
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date filmStartTime;

      /**
     * 播放结束时间
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date filmEndTime;

      /**
     * 涓上映状态（未上映，上映中，已上映）
     */
      private String status;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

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
    
    public Date getCreateTime() {
        return createTime;
    }

      public FilmSchedule setCreateTime(Date createTime) {
          this.createTime = createTime;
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

      public static final String CREATE_TIME = "create_time";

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
                  ", createdTime=" + createTime +
                  ", updateTime=" + updateTime +
              "}";
    }
}
