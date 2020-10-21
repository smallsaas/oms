package com.jfeat.am.module.cinema.services.gen.persistence.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jfeat.am.module.cinema.services.biz.vo.TaskMaterialVO;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AdvertingMaterial;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Code generator
 * @since 2020-09-11
 */
public interface AdvertingMaterialMapper extends BaseMapper<AdvertingMaterial> {

    List<AdvertingMaterial> findMaterialByPlanId(@Param("planId") Long planId);

    List<TaskMaterialVO> findMaterialByTaskId(@Param("taskId") Long taskId);
}
