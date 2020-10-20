package com.jfeat.am.module.cinema.services.domain.model;

import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;
import lombok.Data;

/**
 * Created by Code generator on 2020-09-10
 */
@Data
public class AdvertingPlanRecord extends AdvertingPlan{

    /**
     * 广告主名字
     */
    private String advertiserName;

    /**
     * 销售助理
     */
    private String assistantName;


    /**
     * 广告投放区域
     */
    private String cinemaCity;

    /**
     * 总订单编号
     */
    private String orderNumber;

    /**
     * 总订单id
     */
    private String orderId;

    /**
     * 订单状态
     */
    private String orderStatus;

}
