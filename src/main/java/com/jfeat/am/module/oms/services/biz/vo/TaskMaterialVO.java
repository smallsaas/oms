package com.jfeat.am.module.oms.services.biz.vo;

import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingMaterial;
import io.swagger.annotations.ApiModelProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/10/21 11:06 上午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskMaterialVO extends AdvertingMaterial {

    @ApiModelProperty(value = "子订单状态")
    String status;
}
