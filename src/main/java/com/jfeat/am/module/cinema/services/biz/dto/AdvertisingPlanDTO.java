package com.jfeat.am.module.cinema.services.biz.dto;

import com.jfeat.am.module.cinema.util.validation.Duration;
import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotBlank;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * Created on 2020/9/11 11:43 上午.
 * 创建计划DTO
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdvertisingPlanDTO {

    /**
     * 广告名称
     */
    @NotBlank(message = "广告名称不能为空")
    @ApiModelProperty(value = "广告名称")
    String name;

    /**
     * 广告类型
     */
    // @NotNull
    @ApiModelProperty(value = "广告类型")
    String type;

    /**
     * 广告位
     */
    @NotNull
    @ApiModelProperty(value = "广告位")
    String timeSlot;

    /**
     * 投放类型(贴片， 按场次)
     */
    @NotNull(message = "广告投放类型不能为空")
    @ApiModelProperty(value = "广告类型(贴片， 按场次)")
    String releaseType;

    // @Future
    @ApiModelProperty(value = "广告投放开始时间")
    Date releaseStartTime;

    // @Future
    @ApiModelProperty(value = "广告投放结束时间")
    Date releaseEndTime;

    /**
     * 广告时长
     */
    @Duration(message = "广告时长必须以15秒为基数")
    @ApiModelProperty(value = "广告时长")
    Integer duration;

    /**
     * 选择区域
     */
    @ApiModelProperty(value = "选择区域")
    String district;

    /**
     * 广告素材列表
     */
    @ApiModelProperty(value = "广告素材列表")
    List<Long> materialIds;

    /**
     * 影院列表
     */
    @NotEmpty
    @ApiModelProperty(value = "影院列表")
    List<Long> cinemaIds;

    @ApiModelProperty(value = "影片id")
    Long filmId;

}
