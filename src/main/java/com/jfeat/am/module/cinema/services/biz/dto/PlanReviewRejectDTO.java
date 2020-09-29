package com.jfeat.am.module.cinema.services.biz.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.NotBlank;

/**
 * Created on 2020/9/29 3:52 下午.
 *
 * @author Wen Hao
 */
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlanReviewRejectDTO {
    /**
     * 拒绝理由
     */
    @NotBlank(message = "拒绝理由不能为空")
    String reason;
}
