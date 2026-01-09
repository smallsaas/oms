package com.jfeat.am.module.oms.product.services.domain.model;

import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountOrder;

/**
 * Created by Code generator on 2022-01-11
 */
public class AccountOrderRecord extends AccountOrder {
    private Integer count;

    private String agentName;

    private Integer monthlyFee;

 public Integer getMonthlyFee() {
  return monthlyFee;
 }

 public void setMonthlyFee(Integer monthlyFee) {
  this.monthlyFee = monthlyFee;
 }

 public String getAgentName() {
  return agentName;
 }

 public void setAgentName(String agentName) {
  this.agentName = agentName;
 }

 public Integer getCount() {
  return count;
 }

 public void setCount(Integer count) {
  this.count = count;
 }
}
