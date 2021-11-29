package com.jfeat.am.module.oms.services.domain.service;

import com.jfeat.am.module.oms.services.biz.dto.OrderPlanDTO;
import com.jfeat.am.module.oms.services.biz.vo.PlanCountVO;
import com.jfeat.am.module.oms.services.gen.crud.service.CRUDAdvertingPlanOverModelService;
import com.jfeat.am.module.oms.services.gen.persistence.model.AdvertingPlan;

/**
 * Created by vincent on 2017/10/19.
 */
public interface AdvertingPlanOverModelService extends CRUDAdvertingPlanOverModelService {

    /**
     * 获取不同状态下广告计划数量
     * @return
     */
    PlanCountVO getPlanCounts();

    /**
     * 广告主创建广告计划
     * @param orderPlanDTO - dto
     * @return
     */
    Integer createOrderPlan(OrderPlanDTO orderPlanDTO);

    /**
     * 店小二创建广告计划
     * @param advertiserId 广告主id
     * @param orderPlanDTO dto
     * @return
     */
    Boolean assistantCreateAdvertingPlan(Long advertiserId, OrderPlanDTO orderPlanDTO);


    /**
     * 通过广告主id创建广告计划
     * @param advertiserId 广告主id
     * @param orderPlanDTO 广告计划dto
     * @return
     */
    AdvertingPlan createAdvertingPlanByAdvertiserId(Long advertiserId, OrderPlanDTO orderPlanDTO);

    /**
     * 编辑广告计划
     * @param orderPlanDTO - dto
     * @return
     */
    Integer updateOrderPlan(OrderPlanDTO orderPlanDTO, Long id);

    /**
     * 广告计划创建订单
     * @param id    - 广告计划id
     * @return
     */
    Integer createOrderByPlanId(Long id);

    /**
     * 广告计划审核通过
     * @param id
     * @return
     */
    Boolean orderPlanApprove(Long id);

    /**
     * 广告计划审核拒绝
     * @param id        - 计划id
     * @param reason    - 拒绝原因
     * @return
     */
    Boolean orderPlanReject(Long id, String reason);

    /**
     * 广告计划关闭
     * @param id 广告计划id
     * @return
     */
    Boolean advertingPlanClose(Long id);

    /**
     * 广告计划再次提交审核
     * @param id
     * @return
     */
    Boolean advertingPlanReReview(Long id, OrderPlanDTO orderPlanDTO);


}