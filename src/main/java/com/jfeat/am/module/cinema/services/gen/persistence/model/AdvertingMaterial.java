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
@TableName("ca_adverting_material")
public class AdvertingMaterial extends Model<AdvertingMaterial> {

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
     * 绱犳潗鍚嶇О
     */
      private String name;

      /**
     * 绱犳潗url
     */
      private String fileUrl;

      /**
     * 鍒犻櫎鐘舵�侊紙0-鏈垹闄わ紝1-宸插垹闄わ級
     */
      private String delFlag;

    private Date createTime;

    private Date updateTime;

      /**
     * 璇存槑 澶囨敞
     */
      private String note;

    
    public Long getId() {
        return id;
    }

      public AdvertingMaterial setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public AdvertingMaterial setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public AdvertingMaterial setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public String getName() {
        return name;
    }

      public AdvertingMaterial setName(String name) {
          this.name = name;
          return this;
      }
    
    public String getFileUrl() {
        return fileUrl;
    }

      public AdvertingMaterial setFileUrl(String fileUrl) {
          this.fileUrl = fileUrl;
          return this;
      }
    
    public String getDelFlag() {
        return delFlag;
    }

      public AdvertingMaterial setDelFlag(String delFlag) {
          this.delFlag = delFlag;
          return this;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public AdvertingMaterial setCreateTime(Date createTime) {
          this.createTime = createTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public AdvertingMaterial setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }
    
    public String getNote() {
        return note;
    }

      public AdvertingMaterial setNote(String note) {
          this.note = note;
          return this;
      }

      public static final String ID = "id";

      public static final String ORG_ID = "org_id";

      public static final String ORG_TAG = "org_tag";

      public static final String NAME = "name";

      public static final String FILE_URL = "file_url";

      public static final String DEL_FLAG = "del_flag";

      public static final String CREATE_TIME = "create_time";

      public static final String UPDATE_TIME = "update_time";

      public static final String NOTE = "note";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "AdvertingMaterial{" +
              "id=" + id +
                  ", orgId=" + orgId +
                  ", orgTag=" + orgTag +
                  ", name=" + name +
                  ", fileUrl=" + fileUrl +
                  ", delFlag=" + delFlag +
                  ", createTime=" + createTime +
                  ", updateTime=" + updateTime +
                  ", note=" + note +
              "}";
    }
}
