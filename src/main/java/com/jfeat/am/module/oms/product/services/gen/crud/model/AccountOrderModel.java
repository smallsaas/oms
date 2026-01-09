package com.jfeat.am.module.oms.product.services.gen.crud.model;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountOrder;


/**
 * Created by Code generator on 2022-01-11
 *  * slaves.size() : 0
 *  * modelpack : $modelpack
 */
public class AccountOrderModel extends AccountOrder {



    private String channel;

    private String coChannel;

    private String coUserId;


    private String orderItemType;

    public String getOrderItemType() {
        return orderItemType;
    }

    public void setOrderItemType(String orderItemType) {
        this.orderItemType = orderItemType;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCoChannel() {
        return coChannel;
    }

    public void setCoChannel(String coChannel) {
        this.coChannel = coChannel;
    }

    public String getCoUserId() {
        return coUserId;
    }

    public void setCoUserId(String coUserId) {
        this.coUserId = coUserId;
    }
}
