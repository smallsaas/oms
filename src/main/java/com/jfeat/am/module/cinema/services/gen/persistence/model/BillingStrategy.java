package com.jfeat.am.module.cinema.services.gen.persistence.model;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-16
 */
@TableName("ca_billing_strategy")
public class BillingStrategy extends Model<BillingStrategy> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 城市级别
     */
      private String cityLevel;

      /**
     * 票房级别
     */
      private String boxOffice;

      /**
     * 广告位（时间段）
     */
      private String timeSlot;

      /**
     * 单价
     */
      private BigDecimal price;

      /**
     * 刊例价（零售价）
     */
      private BigDecimal retailPrice;

      /**
     * 创建时间
     */
      private Date createTime;

      /**
     * 更新时间
     */
      private Date updateTime;

    
    public Long getId() {
        return id;
    }

      public BillingStrategy setId(Long id) {
          this.id = id;
          return this;
      }
    
    public String getCityLevel() {
        return cityLevel;
    }

      public BillingStrategy setCityLevel(String cityLevel) {
          this.cityLevel = cityLevel;
          return this;
      }
    
    public String getBoxOffice() {
        return boxOffice;
    }

      public BillingStrategy setBoxOffice(String boxOffice) {
          this.boxOffice = boxOffice;
          return this;
      }
    
    public String getTimeSlot() {
        return timeSlot;
    }

      public BillingStrategy setTimeSlot(String timeSlot) {
          this.timeSlot = timeSlot;
          return this;
      }
    
    public BigDecimal getPrice() {
        return price;
    }

      public BillingStrategy setPrice(BigDecimal price) {
          this.price = price;
          return this;
      }
    
    public BigDecimal getRetailPrice() {
        return retailPrice;
    }

      public BillingStrategy setRetailPrice(BigDecimal retailPrice) {
          this.retailPrice = retailPrice;
          return this;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public BillingStrategy setCreateTime(Date createTime) {
          this.createTime = createTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public BillingStrategy setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }

      public static final String ID = "id";

      public static final String CITY_LEVEL = "city_level";

      public static final String BOX_OFFICE = "box_office";

      public static final String TIME_SLOT = "time_slot";

      public static final String PRICE = "price";

      public static final String RETAIL_PRICE = "retail_price";

      public static final String CREATE_TIME = "create_time";

      public static final String UPDATE_TIME = "update_time";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "BillingStrategy{" +
              "id=" + id +
                  ", cityLevel=" + cityLevel +
                  ", boxOffice=" + boxOffice +
                  ", timeSlot=" + timeSlot +
                  ", price=" + price +
                  ", retailPrice=" + retailPrice +
                  ", createTime=" + createTime +
                  ", updateTime=" + updateTime +
              "}";
    }
}
