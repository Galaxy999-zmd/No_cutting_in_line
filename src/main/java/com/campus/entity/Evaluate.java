package com.campus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户服务评价表实体类
 */
@Data
public class Evaluate {

    /**
     * 评价主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer evaId;

    /**
     * 关联预约订单ID
     */
    private Integer resId;

    /**
     * 评价用户ID
     */
    private Integer userId;

    /**
     * 关联服务ID
     */
    private Integer serviceId;

    /**
     * 评价文字内容
     */
    private String evaContent;

    /**
     * 评分1-5星，为空代表无星级打分
     */
    private Integer evaScore;

    /**
     * 评价提交时间
     */
    private LocalDateTime createTime;
}
