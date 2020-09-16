package com.jfeat.am.module.cinema.services.biz.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/9/16 10:21 上午.
 * 广告主查询影片参数
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdvertiserFilmQuery {

    @ApiModelProperty(value = "影片名称")
    String name;

    @ApiModelProperty(value = "影片名称")
    String type;

    @ApiModelProperty(value = "上映状态 (上映中、即将上映)")
    String releaseStatus;

}
