package com.jfeat.am.module.cinema.services.biz.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * Created on 2020/9/11 12:14 下午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlanningMaterialReq {

    @ApiModelProperty(value = "id")
    Long id;

    @ApiModelProperty(value = "搜索参数")
    String search;

    @ApiModelProperty(value = "广告名称")
    String name;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    Date createTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    Date updateTime;

    @ApiModelProperty(value = "排序列")
    String orderBy;

    @ApiModelProperty(value = "顺序")
    String sort;
}
