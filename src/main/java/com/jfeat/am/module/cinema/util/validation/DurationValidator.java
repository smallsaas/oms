package com.jfeat.am.module.cinema.util.validation;

import com.jfeat.am.module.cinema.util.validation.Duration;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * Created on 2020/9/25 3:29 下午.
 * 广告时长校验器
 * @author Wen Hao
 */
public class DurationValidator implements ConstraintValidator<Duration, Integer> {
    private boolean required = false;

    /**
     * 广告时间单位 秒
     */
    private static final int interval = 15;

    @Override
    public void initialize(Duration constraintAnnotation) {
        required = constraintAnnotation.required();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return value % interval == 0;
    }
}
