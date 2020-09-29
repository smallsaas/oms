package com.jfeat.am.module.cinema.services.domain.service;

import com.jfeat.am.module.cinema.services.biz.dto.AdvertisingPlanDTO;
import com.jfeat.am.module.cinema.services.biz.vo.PlanCountVO;
import com.jfeat.am.module.cinema.services.gen.crud.service.CRUDAdvertingPlanOverModelService;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingPlan;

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
     * @param advertisingPlanDTO - dto
     * @return
     */
    Integer createAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO);

    /**
     * 店小二创建广告计划
     * @param advertiserId 广告主id
     * @param advertisingPlanDTO dto
     * @return
     */
    Boolean assistantCreateAdvertingPlan(Long advertiserId, AdvertisingPlanDTO advertisingPlanDTO);


    /**
     * 通过广告主id创建广告计划
     * @param advertiserId 广告主id
     * @param advertisingPlanDTO 广告计划dto
     * @return
     */
    AdvertingPlan createAdvertingPlanByAdvertiserId(Long advertiserId, AdvertisingPlanDTO advertisingPlanDTO);

    /**
     * 编辑广告计划
     * @param advertisingPlanDTO - dto
     * @return
     */
    Integer updateAdvertisingPlan(AdvertisingPlanDTO advertisingPlanDTO,Long id);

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
    Boolean advertisingPlanApprove(Long id);

    /**
     * 广告计划审核拒绝
     * @param id        - 计划id
     * @param reason    - 拒绝原因
     * @return
     */
    Boolean advertisingPlanReject(Long id, String reason);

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
    Boolean advertingPlanReReview(Long id, AdvertisingPlanDTO advertisingPlanDTO);


}