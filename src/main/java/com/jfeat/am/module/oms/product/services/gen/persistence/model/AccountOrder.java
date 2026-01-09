package com.jfeat.am.module.oms.product.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2022-01-11
 */
@TableName("t_account_order")
public class AccountOrder extends Model<AccountOrder> {

    private static final long serialVersionUID=1L;

      /**
     * 主键id
     */
        @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 用户userid
     */
      private Long userId;

    private Long orgId;

      /**
     * 订单id
     */
      private Long orderId;

      /**
     * 订单号
     */
      private Long orderNumber;

      /**
     * 价格
     */
      private BigDecimal price;

      /**
     * 成交价格
     */
      private BigDecimal dealPrice;

      /**
     * 硬币
     */
      private BigDecimal coins;

      /**
     * 利润
     */
      private BigDecimal profit;

      private Long agentId;

      private String type;

      //结算状态
      private String settlement;
      //结算后分成金额
      private BigDecimal settlementPrice;

      private Date settlementTime;

      private String productName;

      private Date orderTime;

      private String appid;

      private String status;

      private Long productId;

      private Long goodsId;

      private String statusDescribe;

      private String reference;

      private BigDecimal preStoragePrice;

    private String vendorCode;

    public String getVendorCode() {
        return vendorCode;
    }

    public void setVendorCode(String vendorCode) {
        this.vendorCode = vendorCode;
    }

    public BigDecimal getPreStoragePrice() {
        return preStoragePrice;
    }

    public void setPreStoragePrice(BigDecimal preStoragePrice) {
        this.preStoragePrice = preStoragePrice;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getStatusDescribe() {
        return statusDescribe;
    }

    public void setStatusDescribe(String statusDescribe) {
        this.statusDescribe = statusDescribe;
    }

    public Long getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Long goodsId) {
        this.goodsId = goodsId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Date getSettlementTime() {
        return settlementTime;
    }

    public void setSettlementTime(Date settlementTime) {
        this.settlementTime = settlementTime;
    }

    public String getSettlement() {
        return settlement;
    }

    public void setSettlement(String settlement) {
        this.settlement = settlement;
    }

    public BigDecimal getSettlementPrice() {
        return settlementPrice;
    }

    public void setSettlementPrice(BigDecimal settlementPrice) {
        this.settlementPrice = settlementPrice;
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getId() {
        return id;
    }

      public AccountOrder setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getUserId() {
        return userId;
    }

      public AccountOrder setUserId(Long userId) {
          this.userId = userId;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public AccountOrder setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public Long getOrderId() {
        return orderId;
    }

      public AccountOrder setOrderId(Long orderId) {
          this.orderId = orderId;
          return this;
      }
    
    public Long getOrderNumber() {
        return orderNumber;
    }

      public AccountOrder setOrderNumber(Long orderNumber) {
          this.orderNumber = orderNumber;
          return this;
      }
    
    public BigDecimal getPrice() {
        return price;
    }

      public AccountOrder setPrice(BigDecimal price) {
          this.price = price;
          return this;
      }
    
    public BigDecimal getDealPrice() {
        return dealPrice;
    }

      public AccountOrder setDealPrice(BigDecimal dealPrice) {
          this.dealPrice = dealPrice;
          return this;
      }
    
    public BigDecimal getCoins() {
        return coins;
    }

      public AccountOrder setCoins(BigDecimal coins) {
          this.coins = coins;
          return this;
      }
    
    public BigDecimal getProfit() {
        return profit;
    }

      public AccountOrder setProfit(BigDecimal profit) {
          this.profit = profit;
          return this;
      }

      public static final String ID = "id";

      public static final String USER_ID = "user_id";

      public static final String ORG_ID = "org_id";

      public static final String ORDER_ID = "order_id";

      public static final String ORDER_NUMBER = "order_number";

      public static final String PRICE = "price";

      public static final String DEAL_PRICE = "deal_price";

      public static final String COINS = "coins";

      public static final String PROFIT = "profit";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "AccountOrder{" +
              "id=" + id +
                  ", userId=" + userId +
                  ", orgId=" + orgId +
                  ", orderId=" + orderId +
                  ", orderNumber=" + orderNumber +
                  ", price=" + price +
                  ", dealPrice=" + dealPrice +
                  ", coins=" + coins +
                  ", profit=" + profit +
              "}";
    }
}
