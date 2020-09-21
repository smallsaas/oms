package com.jfeat.am.module.cinema.services.biz.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/9/21 9:24 上午.
 * 广告计划数量VO
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlanCountVO {

    @ApiModelProperty(value = "全部")
    Integer total;

    @ApiModelProperty(value = "待审核")
    Integer toBeReviewed;

    @ApiModelProperty(value = "已审核")
    Integer reviewApproved;

    @ApiModelProperty(value = "已下单")
    Integer orderPlaced;

    @ApiModelProperty(value = "已废除")
    Integer abolished;
}
