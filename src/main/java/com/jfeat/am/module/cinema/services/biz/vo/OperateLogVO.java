package com.jfeat.am.module.cinema.services.biz.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/9/22 2:55 下午.
 * 时间线操作日志VO
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OperateLogVO {

    @ApiModelProperty(value = "状态")
    String status;

    @ApiModelProperty(value = "日志内容")
    String note;
}
