package com.jfeat.am.module.cinema.services.gen.persistence.model;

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
 * @since 2020-09-10
 */
@TableName("ca_order_task")
public class OrderTask extends Model<OrderTask> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 鎵�灞炵粍缁嘔D
     */
      private Long orgId;

      /**
     * 缁勭粐鏍囧織
     */
      private String orgTag;

      /**
     * 鎬昏鍗昳d
     */
      private Long orderId;

      /**
     * 瀛愯鍗曠紪鍙�
     */
      private String taskNumber;

      /**
     * 褰遍櫌id
     */
      private Long cinemaId;

      /**
     * 璁㈠崟鐘舵�侊紙寰呮姇鏀俱�佹姇鏀句腑銆佹姇鏀剧粨鏉熴�佸凡缁撴銆佸凡缁撶畻 锛�
     */
      private String status;

    
    public Long getId() {
        return id;
    }

      public OrderTask setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrgId() {
        return orgId;
    }

      public OrderTask setOrgId(Long orgId) {
          this.orgId = orgId;
          return this;
      }
    
    public String getOrgTag() {
        return orgTag;
    }

      public OrderTask setOrgTag(String orgTag) {
          this.orgTag = orgTag;
          return this;
      }
    
    public Long getOrderId() {
        return orderId;
    }

      public OrderTask setOrderId(Long orderId) {
          this.orderId = orderId;
          return this;
      }
    
    public String getTaskNumber() {
        return taskNumber;
    }

      public OrderTask setTaskNumber(String taskNumber) {
          this.taskNumber = taskNumber;
          return this;
      }
    
    public Long getCinemaId() {
        return cinemaId;
    }

      public OrderTask setCinemaId(Long cinemaId) {
          this.cinemaId = cinemaId;
          return this;
      }
    
    public String getStatus() {
        return status;
    }

      public OrderTask setStatus(String status) {
          this.status = status;
          return this;
      }

      public static final String ID = "id";

      public static final String ORG_ID = "org_id";

      public static final String ORG_TAG = "org_tag";

      public static final String ORDER_ID = "order_id";

      public static final String TASK_NUMBER = "task_number";

      public static final String CINEMA_ID = "cinema_id";

      public static final String STATUS = "status";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "OrderTask{" +
              "id=" + id +
                  ", orgId=" + orgId +
                  ", orgTag=" + orgTag +
                  ", orderId=" + orderId +
                  ", taskNumber=" + taskNumber +
                  ", cinemaId=" + cinemaId +
                  ", status=" + status +
              "}";
    }
}
