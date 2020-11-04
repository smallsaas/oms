package com.jfeat.am.module.cinema.services.biz.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotBlank;

import java.util.List;

/**
 * Created on 2020/9/12 5:20 下午.
 * 创建多个结案文件dto
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReportFileUploadListDTO {

    @NotBlank(message = "不能为空")
    @ApiModelProperty(value = "结案报告文件列表")
    List<ReportFileUploadDTO> reportFileUploadDTOList;

}
