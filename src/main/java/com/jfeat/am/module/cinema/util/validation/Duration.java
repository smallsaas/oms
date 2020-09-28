package com.jfeat.am.module.cinema.util.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import javax.validation.constraints.DecimalMin;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Created on 2020/9/25 3:28 下午.
 * 广告时长校验注解
 * @author Wen Hao
 */
@Target({ FIELD, ANNOTATION_TYPE,  PARAMETER })
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = DurationValidator.class)
@DecimalMin(value = "0")
public @interface Duration {

    boolean required() default true;

    String message() default "广告时长格式错误";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
