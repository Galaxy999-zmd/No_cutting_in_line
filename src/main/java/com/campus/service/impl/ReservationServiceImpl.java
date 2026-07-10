package com.campus.service.impl;

import com.campus.entity.Notice;
import com.campus.entity.Reservation;
import com.campus.mapper.NoticeMapper;
import com.campus.mapper.ReservationMapper;
import com.campus.service.ReservationService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Resource
    private ReservationMapper reservationMapper;

    @Resource
    private NoticeMapper noticeMapper;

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

    @Override
    public int auditReservation(Integer resId, String auditResult) {
        return reservationMapper.updateStatus(resId, auditResult);
    }

    @Override
    public List<Reservation> selectByUserId(Integer userId) {
        return reservationMapper.selectByUserId(userId);
    }

    @Override
    public List<Reservation> selectByStatus(String status) {
        return reservationMapper.selectByStatus(status);
    }

    @Override
    public List<Reservation> selectAll() {
        return reservationMapper.selectAll();
    }
}
