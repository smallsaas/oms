package com.jfeat.am.module.cinema.services.biz.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * Created on 2020/9/11 11:43 上午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdvertisingPlanDTO {

    /**
     * 广告名称
     */
    @NotNull
    String name;

    /**
     * 广告预算
     */
    @NotNull
    Double budget;

    /**
     * 广告类型
     */
    @NotNull
    String type;

    /**
     * 广告时长
     */
    @NotNull
    Integer duration;

    /**
     * 广告素材 列表
     */
    List<Long> materialId;
}
