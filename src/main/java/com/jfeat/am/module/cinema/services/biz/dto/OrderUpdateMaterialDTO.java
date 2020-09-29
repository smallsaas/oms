package com.jfeat.am.module.cinema.services.biz.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotEmpty;

import java.util.List;

/**
 * Created on 2020/9/29 3:55 下午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderUpdateMaterialDTO {

    /**
     * 广告素材id 列表
     */
    @NotEmpty(message = "广告素材不能为空")
    List<Long> materialIds;
}
