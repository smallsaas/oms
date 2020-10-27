package com.jfeat.am.module.cinema.services.biz.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotBlank;

/**
 * Created on 2020/9/12 5:20 下午.
 * 创建结案文件dto
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReportFileUploadDTO {

    @NotBlank(message = "路径不能为空")
    @ApiModelProperty(value = "结案报告文件")
    String fileUrl;

    @NotBlank(message = "文件名不能为空")
    @ApiModelProperty(value = "结案报告文件名称")
    String fileName;
}
