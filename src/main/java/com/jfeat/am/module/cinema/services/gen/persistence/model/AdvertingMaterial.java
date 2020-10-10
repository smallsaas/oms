package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NonNull;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Code generator
 * @since 2020-09-11
 */

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ca_adverting_material")
public class AdvertingMaterial extends Model<AdvertingMaterial> {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 组织id
     */
    private Long orgId;

    /**
     * 组织标签
     */
    private String orgTag;

    /**
     * 素材名称
     */
    @NotNull
    private String name;

    /**
     * 素材 url
     */
    private String fileUrl;

    //店小二id
//    private Long assistantId;
    //商务id
//    private Long assistantBusinessId;

    /**
     * 广告主素材云盘地址和密码
     */
    private String advertiserResourceUrl;

    private String advertiserResourcePassword;

    /**
     * 商务人员素材云盘地址和密码
     */
    private String assistantResourceUrl;

    private String assistantResourcePassword;

    @TableLogic
    private String delFlag;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 其他路径
     */
    private String anotherResourceUrl;



    /**
     * 璇存槑 澶囨敞
     */
    private String note;

    public static final String ID = "id";

    public static final String ORG_ID = "org_id";

    public static final String ORG_TAG = "org_tag";

    public static final String NAME = "name";

    public static final String FILE_URL = "file_url";

    public static final String DEL_FLAG = "del_flag";

    public static final String CREATE_TIME = "create_time";

    public static final String UPDATE_TIME = "update_time";

    public static final String NOTE = "note";

    public static final String ANOTHER_RESOURCE_URL = "another_resource_url";

    @Override
    protected Serializable pkVal() {
        return this.id;
    }

    @Override
    public String toString() {
        return "AdvertingMaterial{" +
                "id=" + id +
                ", orgId=" + orgId +
                ", orgTag='" + orgTag + '\'' +
                ", name='" + name + '\'' +
                ", fileUrl='" + fileUrl + '\'' +
                ", advertiserResourceUrl='" + advertiserResourceUrl + '\'' +
                ", advertiserResourcePassword='" + advertiserResourcePassword + '\'' +
                ", assistantResourceUrl='" + assistantResourceUrl + '\'' +
                ", assistantResourcePassword='" + assistantResourcePassword + '\'' +
                ", delFlag='" + delFlag + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", anotherResourceUrl='" + anotherResourceUrl + '\'' +
                ", note='" + note + '\'' +
                '}';
    }
}
