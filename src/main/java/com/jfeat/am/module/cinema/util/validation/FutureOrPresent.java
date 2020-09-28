package com.jfeat.am.module.cinema.util.validation;

import com.jfeat.am.module.cinema.util.validation.FutureOrPresentValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Created on 2020/9/28 10:54 上午.
 *
 * @author Wen Hao
 */
@Target({ FIELD, ANNOTATION_TYPE,  PARAMETER })
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = FutureOrPresentValidator.class)
public @interface FutureOrPresent {
    String message() default "{constraints.fieldmatch}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
