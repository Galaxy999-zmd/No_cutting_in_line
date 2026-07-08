package com.campus.service;

import com.campus.entity.Reservation;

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
}
