package com.campus.controller;

import com.campus.entity.Reservation;
import com.campus.service.ReservationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Resource
    private ReservationService reservationService;

    // 根据id查询（POST JSON）
    @PostMapping("/getById")
    public Reservation getById(@RequestBody Reservation reservation){
        return reservationService.getById(reservation.getResId());
    }

    // 新增预约
    @PostMapping("/add")
    public int add(@RequestBody Reservation reservation){
        return reservationService.addReservation(reservation);
    }

    // 修改预约
    @PostMapping("/update")
    public int update(@RequestBody Reservation reservation){
        return reservationService.updateReservation(reservation);
    }

    // 删除预约（POST JSON）
    @PostMapping("/delete")
    public int delete(@RequestBody Reservation reservation){
        return reservationService.deleteReservation(reservation.getResId());
    }
}
