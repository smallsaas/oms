package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Tolerate;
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

@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@TableName("ca_plan_material")
public class PlanMaterial extends Model<PlanMaterial> {

    private static final long serialVersionUID = 1L;

    @Tolerate
    public PlanMaterial() {}

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 广告计划id
     */
    private Long planId;

    /**
     * 广告素材id
     */
    private Long materialId;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 备注
     */
    private String note;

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
}
