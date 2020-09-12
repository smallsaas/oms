package com.jfeat.am.module.cinema.services.biz.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import javax.validation.constraints.NotNull;

/**
 * Created on 2020/9/11 11:47 上午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdvertisingMaterialDTO {

    @NotNull
    @ApiModelProperty(value = "素材名称")
    String name;

    @ApiModelProperty(value = "素材备注")
    String note;

    @NotNull
    @ApiModelProperty(value = "素材文件路径")
    String fileUrl;

}
