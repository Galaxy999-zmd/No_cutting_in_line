package com.campus.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Reservation {

    /**
     * 预约主键ID
     */
    @TableId
    private Integer resId;

    /**
     * 预约人用户ID
     */
    private Integer userId;

    /**
     * 预约服务ID
     */
    private Integer serviceId;

    /**
     * 预约日期
     */
    private LocalDate resDate;

    /**
     * 预约时段（例：09:00-10:00）
     */
    private String resTimeSlot;

    /**
     * 预约人数/占用座位数
     */
    private Integer resPersonNum;

    /**
     * 访客类型（仅访客入校使用：亲友/校友/外来人员）
     */
    private String visitorType;

    /**
     * 来访事由（仅访客入校填写）
     */
    private String visitorReason;

    /**
     * 预约状态：待审核/预约成功/已取消/已完成/已过期
     */
    private String resStatus;

    /**
     * 预约提交时间
     */
    private LocalDateTime createTime;

    /**
     * 订单更新时间
     */
    private LocalDateTime updateTime;
}