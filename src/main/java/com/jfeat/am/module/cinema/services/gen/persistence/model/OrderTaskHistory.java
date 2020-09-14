package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author Code generator
 * @since 2020-09-10
 */
@TableName("ca_order_task_history")
public class OrderTaskHistory extends Model<OrderTaskHistory> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 子订单id
     */
      private Long orderTaskId;

      /**
     * 执行人id
     */
      private Long operator;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

      /**
     * 影片名
     */
      private String filmName;

      /**
     * 影片id
     */
      private Long filmId;

      /**
     * 排期播放开始日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date fromFilmStartDate;

      /**
     * 排期播放结束日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date fromFilmEndDate;

      /**
     * 排期播放开始日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date toFilmStartDate;

      /**
     * 排期播放结束日期
     */
      private Date toFilmEndDate;

      /**
     * 广告时长 // 秒
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Integer fromDuration;

      /**
     * 广告时长 // 秒
     */
      private Integer toDuration;

      /**
     * 场次
     */
      private Integer fromRound;

      /**
     * 场次
     */
      private Integer toRound;

    
    public Long getId() {
        return id;
    }

      public OrderTaskHistory setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrderTaskId() {
        return orderTaskId;
    }

      public OrderTaskHistory setOrderTaskId(Long orderTaskId) {
          this.orderTaskId = orderTaskId;
          return this;
      }
    
    public Long getOperator() {
        return operator;
    }

      public OrderTaskHistory setOperator(Long operator) {
          this.operator = operator;
          return this;
      }
    
    public Date getCreateTime() {
        return createTime;
    }


    public OrderTaskHistory setCreateTime(Date createTime) {
          this.createTime = createTime;
          return this;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public OrderTaskHistory setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
          return this;
      }
    
    public String getFilmName() {
        return filmName;
    }

      public OrderTaskHistory setFilmName(String filmName) {
          this.filmName = filmName;
          return this;
      }
    
    public Long getFilmId() {
        return filmId;
    }

      public OrderTaskHistory setFilmId(Long filmId) {
          this.filmId = filmId;
          return this;
      }
    
    public Date getFromFilmStartDate() {
        return fromFilmStartDate;
    }

      public OrderTaskHistory setFromFilmStartDate(Date fromFilmStartDate) {
          this.fromFilmStartDate = fromFilmStartDate;
          return this;
      }
    
    public Date getFromFilmEndDate() {
        return fromFilmEndDate;
    }

      public OrderTaskHistory setFromFilmEndDate(Date fromFilmEndDate) {
          this.fromFilmEndDate = fromFilmEndDate;
          return this;
      }
    
    public Date getToFilmStartDate() {
        return toFilmStartDate;
    }

      public OrderTaskHistory setToFilmStartDate(Date toFilmStartDate) {
          this.toFilmStartDate = toFilmStartDate;
          return this;
      }
    
    public Date getToFilmEndDate() {
        return toFilmEndDate;
    }

      public OrderTaskHistory setToFilmEndDate(Date toFilmEndDate) {
          this.toFilmEndDate = toFilmEndDate;
          return this;
      }
    
    public Integer getFromDuration() {
        return fromDuration;
    }

      public OrderTaskHistory setFromDuration(Integer fromDuration) {
          this.fromDuration = fromDuration;
          return this;
      }
    
    public Integer getToDuration() {
        return toDuration;
    }

      public OrderTaskHistory setToDuration(Integer toDuration) {
          this.toDuration = toDuration;
          return this;
      }
    
    public Integer getFromRound() {
        return fromRound;
    }

      public OrderTaskHistory setFromRound(Integer fromRound) {
          this.fromRound = fromRound;
          return this;
      }
    
    public Integer getToRound() {
        return toRound;
    }

      public OrderTaskHistory setToRound(Integer toRound) {
          this.toRound = toRound;
          return this;
      }

      public static final String ID = "id";

      public static final String ORDER_TASK_ID = "order_task_id";

      public static final String OPERATOR = "operator";

      public static final String CREATE_TIME = "create_time";

      public static final String UPDATE_TIME = "update_time";

      public static final String FILM_NAME = "film_name";

      public static final String FILM_ID = "film_id";

      public static final String FROM_FILM_START_DATE = "from_film_start_date";

      public static final String FROM_FILM_END_DATE = "from_film_end_date";

      public static final String TO_FILM_START_DATE = "to_film_start_date";

      public static final String TO_FILM_END_DATE = "to_film_end_date";

      public static final String FROM_DURATION = "from_duration";

      public static final String TO_DURATION = "to_duration";

      public static final String FROM_ROUND = "from_round";

      public static final String TO_ROUND = "to_round";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "OrderTaskHistory{" +
              "id=" + id +
                  ", orderTaskId=" + orderTaskId +
                  ", operator=" + operator +
                  ", createTime=" + createTime +
                  ", updateTime=" + updateTime +
                  ", filmName=" + filmName +
                  ", filmId=" + filmId +
                  ", fromFilmStartDate=" + fromFilmStartDate +
                  ", fromFilmEndDate=" + fromFilmEndDate +
                  ", toFilmStartDate=" + toFilmStartDate +
                  ", toFilmEndDate=" + toFilmEndDate +
                  ", fromDuration=" + fromDuration +
                  ", toDuration=" + toDuration +
                  ", fromRound=" + fromRound +
                  ", toRound=" + toRound +
              "}";
    }
}
