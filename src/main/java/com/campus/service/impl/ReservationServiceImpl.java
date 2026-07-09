package com.campus.service.impl;

import com.campus.entity.Reservation;
import com.campus.mapper.ReservationMapper;
import com.campus.service.ReservationService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Resource
    private ReservationMapper reservationMapper;

    @Override
    public Reservation getById(Integer resId) {
        return reservationMapper.selectById(resId);
    }

    @Override
    public int addReservation(Reservation reservation) {
        return reservationMapper.insert(reservation);
    }

    @Override
    public int updateReservation(Reservation reservation) {
        return reservationMapper.update(reservation);
    }

    @Override
    public int deleteReservation(Integer resId) {
        return reservationMapper.deleteById(resId);
    }
}
