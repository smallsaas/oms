package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@TableName("ca_film")
public class Film extends Model<Film> {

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
     * 影片名称
     */
      @NotNull
      private String name;

      /**
     * 出品地区
     */
      private String manufactureAreas;

      /**
     * 影片封面
     */
      private String cover;

      /**
     * 影片出品方
     */
      private String producer;

      /**
     * 影片编号
     */
      private String filmCode;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    
    public Long getId() {
        return id;
    }

      public Film setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public Film setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public Film setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public String getName() {
        return name;
    }

      public Film setName(String name) {
          this.name = name;
          return this;
      }
    
    public String getManufactureAreas() {
        return manufactureAreas;
    }

      public Film setManufactureAreas(String manufactureAreas) {
          this.manufactureAreas = manufactureAreas;
          return this;
      }
    
    public String getCover() {
        return cover;
    }

      public Film setCover(String cover) {
          this.cover = cover;
          return this;
      }
    
    public String getProducer() {
        return producer;
    }

      public Film setProducer(String producer) {
          this.producer = producer;
          return this;
      }
    
    public String getFilmCode() {
        return filmCode;
    }

      public Film setFilmCode(String filmCode) {
          this.filmCode = filmCode;
          return this;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public Film setCreateTime(Date createdTime) {
          this.createTime = createdTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public Film setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }

      public static final String ID = "id";

      public static final String ORG_ID = "org_id";

      public static final String ORG_TAG = "org_tag";

      public static final String NAME = "name";

      public static final String MANUFACTURE_AREAS = "manufacture_areas";

      public static final String COVER = "cover";

      public static final String PRODUCER = "producer";

      public static final String FILM_CODE = "film_code";

      public static final String CREATE_TIME = "create_time";

      public static final String UPDATE_TIME = "update_time";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "Film{" +
              "id=" + id +
                  ", orgId=" + orgId +
                  ", orgTag=" + orgTag +
                  ", name=" + name +
                  ", manufactureAreas=" + manufactureAreas +
                  ", cover=" + cover +
                  ", producer=" + producer +
                  ", filmCode=" + filmCode +
                  ", createdTime=" + createTime +
                  ", updateTime=" + updateTime +
              "}";
    }
}
