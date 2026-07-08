package com.campus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("service")
public class CampusService {
    /** 服务主键ID */
    @TableId(type = IdType.AUTO)
    private Integer serviceId;

    /** 服务名称 */
    private String serviceName;

    /** 一级分类：医疗服务/学习场地/运动场地/校园活动/访客入校 */
    private String serviceType;

    /** 二级细分类型 */
    private String serviceSubType;

    /** 最大预约名额/座位数 */
    private Integer serviceMaxNum;

    /** 预约时段规则（可预约日期、开放时段、提前预约天数限制） */
    private String serviceTimeRule;

    /** 是否需要审核：0无需审核，1需管理员审核（访客入校固定为1） */
    private Integer isAudit;

    /** 服务状态：上架/下架 */
    private String serviceStatus;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
