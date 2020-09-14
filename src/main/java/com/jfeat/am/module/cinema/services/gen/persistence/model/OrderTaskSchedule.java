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
@TableName("ca_order_task_schedule")
public class OrderTaskSchedule extends Model<OrderTaskSchedule> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 子订单id
     */
      private Long orderTaskId;

      /**
     * 影片名
     */
      private String filmName;

      /**
     * 影片投放状态（未投放，已投放，已拒绝）
     */
      private String status;

      /**
     * 排期播放开始日期
     */
      private Date filmStartDate;

      /**
     * 排期播放结束日期
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date filmEndDate;

      /**
     * 场次 (每天)
     */
      private Integer round;

      /**
     * 影厅数
     */
      private Integer roomNumber;

      /**
     * 投放时间 // 具体时间
     */
      @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
      private Date castShowTime;

      /**
     * 广告时长 // 秒
     */
      private Integer duration;

    
    public Long getId() {
        return id;
    }

      public OrderTaskSchedule setId(Long id) {
          this.id = id;
          return this;
      }
    
    public Long getOrderTaskId() {
        return orderTaskId;
    }

      public OrderTaskSchedule setOrderTaskId(Long orderTaskId) {
          this.orderTaskId = orderTaskId;
          return this;
      }
    
    public String getFilmName() {
        return filmName;
    }

      public OrderTaskSchedule setFilmName(String filmName) {
          this.filmName = filmName;
          return this;
      }
    
    public String getStatus() {
        return status;
    }

      public OrderTaskSchedule setStatus(String status) {
          this.status = status;
          return this;
      }
    
    public Date getFilmStartDate() {
        return filmStartDate;
    }

      public OrderTaskSchedule setFilmStartDate(Date filmStartDate) {
          this.filmStartDate = filmStartDate;
          return this;
      }
    
    public Date getFilmEndDate() {
        return filmEndDate;
    }

      public OrderTaskSchedule setFilmEndDate(Date filmEndDate) {
          this.filmEndDate = filmEndDate;
          return this;
      }
    
    public Integer getRound() {
        return round;
    }

      public OrderTaskSchedule setRound(Integer round) {
          this.round = round;
          return this;
      }
    
    public Integer getRoomNumber() {
        return roomNumber;
    }

      public OrderTaskSchedule setRoomNumber(Integer roomNumber) {
          this.roomNumber = roomNumber;
          return this;
      }
    
    public Date getCastShowTime() {
        return castShowTime;
    }

      public OrderTaskSchedule setCastShowTime(Date castShowTime) {
          this.castShowTime = castShowTime;
          return this;
      }
    
    public Integer getDuration() {
        return duration;
    }

      public OrderTaskSchedule setDuration(Integer duration) {
          this.duration = duration;
          return this;
      }

      public static final String ID = "id";

      public static final String ORDER_TASK_ID = "order_task_id";

      public static final String FILM_NAME = "film_name";

      public static final String STATUS = "status";

      public static final String FILM_START_DATE = "film_start_date";

      public static final String FILM_END_DATE = "film_end_date";

      public static final String ROUND = "round";

      public static final String ROOM_NUMBER = "room_number";

      public static final String CAST_SHOW_TIME = "cast_show_time";

      public static final String DURATION = "duration";

      @Override
    protected Serializable pkVal() {
          return this.id;
      }

    @Override
    public String toString() {
        return "OrderTaskSchedule{" +
              "id=" + id +
                  ", orderTaskId=" + orderTaskId +
                  ", filmName=" + filmName +
                  ", status=" + status +
                  ", filmStartDate=" + filmStartDate +
                  ", filmEndDate=" + filmEndDate +
                  ", round=" + round +
                  ", roomNumber=" + roomNumber +
                  ", castShowTime=" + castShowTime +
                  ", duration=" + duration +
              "}";
    }
}
