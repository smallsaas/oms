package com.jfeat.am.module.cinema.services.biz.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import javax.validation.constraints.NotNull;

/**
 * Created on 2020/9/12 11:01 上午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlanOrderCreateDTO {

    @NotNull
    @ApiModelProperty(value = "广告计划id")
    Long planId;



}
