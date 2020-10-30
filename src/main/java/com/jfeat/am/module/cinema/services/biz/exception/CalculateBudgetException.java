package com.jfeat.am.module.cinema.services.biz.exception;

/**
 * Created on 2020/10/30 3:33 下午.
 * 计算预算异常
 * @author Wen Hao
 */
public class CalculateBudgetException extends Exception {

    private String message;

    public CalculateBudgetException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
