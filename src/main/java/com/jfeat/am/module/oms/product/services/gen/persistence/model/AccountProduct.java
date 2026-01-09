package com.jfeat.am.module.oms.product.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2022-07-29
 */
@TableName("t_account_product")
public class AccountProduct extends Model<AccountProduct> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

    private String name;

    private Long goodsId;

    private Long productId;

    private BigDecimal monthlyFee;

    private String fullName;

      /**
     * appid 棰勭暀 涓庤鍗昦ppid 鍚屾
     */
      private String appid;

      /**
     * 棰勭暀
     */
      private Long orgId;

      private String icon;

      private String colour;

      private String flow;

      private String url;

      private Boolean onSale;

    public Boolean getOnSale() {
        return onSale;
    }

    public void setOnSale(Boolean onSale) {
        this.onSale = onSale;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFlow() {
        return flow;
    }

    public void setFlow(String flow) {
        this.flow = flow;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Long getId() {
        return id;
    }

      public AccountProduct setId(Long id) {
          this.id = id;
          return this;
      }
    
    public String getName() {
        return name;
    }

      public AccountProduct setName(String name) {
          this.name = name;
          return this;
      }
    
    public Long getGoodsId() {
        return goodsId;
    }

      public AccountProduct setGoodsId(Long goodsId) {
          this.goodsId = goodsId;
          return this;
      }
    
    public Long getProductId() {
        return productId;
    }

      public AccountProduct setProductId(Long productId) {
          this.productId = productId;
          return this;
      }
    
    public BigDecimal getMonthlyFee() {
        return monthlyFee;
    }

      public AccountProduct setMonthlyFee(BigDecimal monthlyFee) {
          this.monthlyFee = monthlyFee;
          return this;
      }
    
    public String getFullName() {
        return fullName;
    }

      public AccountProduct setFullName(String fullName) {
          this.fullName = fullName;
          return this;
      }
    
    public String getAppid() {
        return appid;
    }

      public AccountProduct setAppid(String appid) {
          this.appid = appid;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public AccountProduct setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }

      public static final String ID = "id";

      public static final String NAME = "name";

      public static final String GOODS_ID = "goods_id";

      public static final String PRODUCT_ID = "product_id";

      public static final String MONTHLY_FEE = "monthly_fee";

      public static final String FULL_NAME = "full_name";

      public static final String APPID = "appid";

      public static final String ORG_ID = "org_id";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "AccountProduct{" +
              "id=" + id +
                  ", name=" + name +
                  ", goodsId=" + goodsId +
                  ", productId=" + productId +
                  ", monthlyFee=" + monthlyFee +
                  ", fullName=" + fullName +
                  ", appid=" + appid +
                  ", orgId=" + orgId +
              "}";
    }
}
