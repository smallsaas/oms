package com.jfeat.am.module.cinema.util.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * Created on 2020/9/28 10:57 上午.
 *
 * @author Wen Hao
 */
public class FutureOrPresentValidator implements ConstraintValidator<FutureOrPresent, Integer> {
    @Override
    public void initialize(FutureOrPresent constraintAnnotation) {

    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return false;
    }
}
