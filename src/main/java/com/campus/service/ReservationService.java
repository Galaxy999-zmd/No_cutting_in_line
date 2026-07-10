package com.campus.service;

import com.campus.entity.Reservation;
import java.util.List;

public interface ReservationService {

    /**
     * 根据预约ID查询预约
     */
    Reservation getById(Integer resId);

    /**
     * 新增预约
     */
    int addReservation(Reservation reservation);

    /**
     * 修改预约
     */
    int updateReservation(Reservation reservation);

    /**
     * 删除预约
     */
    int deleteReservation(Integer resId);

    /**
     * 管理员审核预约：将 待审核 改为 预约成功 或 预约失败
     * @param resId 预约ID
     * @param auditResult 审核结果："预约成功" 或 "预约失败"
     * @return 审核成功的记录数
     */
    int auditReservation(Integer resId, String auditResult);

    /**
     * 根据用户ID查询预约列表（按时间倒序）
     */
    List<Reservation> selectByUserId(Integer userId);

    /**
     * 根据状态查询预约列表
     */
    List<Reservation> selectByStatus(String status);

    /**
     * 查询所有预约列表
     */
    List<Reservation> selectAll();
}
