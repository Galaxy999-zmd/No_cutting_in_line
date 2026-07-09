package com.campus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 系统消息通知表实体类
 */
@Data
public class Notice {

    /**
     * 通知主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer noticeId;

    /**
     * 接收通知用户ID
     */
    private Integer userId;

    /**
     * 通知标题
     */
    private String noticeTitle;

    /**
     * 通知详情内容
     */
    private String noticeContent;

    /**
     * 通知类型：预约成功/预约取消/审核结果/到期提醒
     */
    private String noticeType;

    /**
     * 是否已读：0未读，1已读
     */
    private Integer isRead;

    /**
     * 通知生成时间
     */
    private LocalDateTime createTime;
}
