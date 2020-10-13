package com.jfeat.am.module.cinema.services.biz.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotBlank;

/**
 * Created on 2020/9/14 12:03 下午.
 * 商务人员广告素材上传DTO
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BusinessMaterialUploadDTO {

    // @NotBlank
    @ApiModelProperty(value = "素材云盘地址")
    String assistantResourceUrl;

//    @ApiModelProperty(value = "素材云盘密码")
//    String resourcePassword;

    @ApiModelProperty(value = "备注")
    String note;


}
