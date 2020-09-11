package com.jfeat.am.module.cinema.services.gen.persistence.model;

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
 * @since 2020-09-10
 */
@TableName("ca_order_task_schedule")
public class OrderTaskSchedule extends Model<OrderTaskSchedule> {

    private static final long serialVersionUID=1L;

      @TableId(value = "id", type = IdType.AUTO)
      private Long id;

      /**
     * 瀛愯鍗昳d
     */
      private Long orderTaskId;

      /**
     * 褰辩墖鍚�
     */
      private String filmName;

      /**
     * 褰辩墖鎶曟斁鐘舵�侊紙鏈姇鏀撅紝宸叉姇鏀撅紝宸叉嫆缁濓級
     */
      private String status;

      /**
     * 鎺掓湡鎾斁寮�濮嬫棩鏈�
     */
      private Date filmStartDate;

      /**
     * 鎺掓湡鎾斁缁撴潫鏃ユ湡
     */
      private Date filmEndDate;

      /**
     * 鍦烘 (姣忓ぉ)
     */
      private Integer round;

      /**
     * 褰卞巺鏁�
     */
      private Integer roomNumber;

      /**
     * 鎶曟斁鏃堕棿 // 鍏蜂綋鏃堕棿
     */
      private Date castShowTime;

      /**
     * 骞垮憡鏃堕暱 // 绉�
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
