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
@TableName("ca_film")
public class Film extends Model<Film> {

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
     * 褰辩墖鍚嶇О
     */
      private String name;

      /**
     * 鍑哄搧鍦板尯
     */
      private String manufactureAreas;

      /**
     * 褰辩墖灏侀潰
     */
      private String cover;

      /**
     * 褰辩墖鍑哄搧鏂�
     */
      private String producer;

      /**
     * 褰辩墖缂栧彿
     */
      private String filmCode;

    private Date createdTime;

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
    
    public Date getCreatedTime() {
        return createdTime;
    }

      public Film setCreatedTime(Date createdTime) {
          this.createdTime = createdTime;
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

      public static final String CREATED_TIME = "created_time";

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
                  ", createdTime=" + createdTime +
                  ", updateTime=" + updateTime +
              "}";
    }
}
