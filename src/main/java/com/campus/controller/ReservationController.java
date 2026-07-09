package com.campus.controller;

import com.campus.entity.Reservation;
import com.campus.entity.User;
import com.campus.service.ReservationService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Resource
    private ReservationService reservationService;

    // 登录判断工具
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 根据id查询预约详情
    @PostMapping("/getById")
    public Result<Reservation> getById(@RequestBody Reservation reservation, HttpSession session){
        // 登录拦截
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        // 参数校验
        if (reservation == null || reservation.getResId() == null) {
            return Result.fail("预约ID不能为空");
        }
        Reservation res = reservationService.getById(reservation.getResId());
        return Result.success(res);
    }

    // 新增预约
    @PostMapping("/add")
    public Result<String> add(@RequestBody Reservation reservation, HttpSession session){
        // 登录拦截
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        // 基础参数非空校验（修复LocalDate无法trim的报错）
        if (reservation.getServiceId() == null
                || reservation.getResDate() == null
                || reservation.getResTimeSlot() == null || reservation.getResTimeSlot().trim().isEmpty()
                || reservation.getResPersonNum() == null
                || reservation.getVisitorReason() == null || reservation.getVisitorReason().trim().isEmpty()) {
            return Result.fail("预约信息不完整，请完善必填内容");
        }
        int res = reservationService.addReservation(reservation);
        if (res > 0) {
            return Result.success("预约成功");
        } else if (res == -1) {
            return Result.fail("预约人数超出服务最大名额，预约失败");
        } else {
            return Result.fail("预约失败");
        }
    }

    // 修改预约
    @PostMapping("/update")
    public Result<String> update(@RequestBody Reservation reservation, HttpSession session){
        // 登录拦截
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        // 必须携带预约ID
        if (reservation == null || reservation.getResId() == null) {
            return Result.fail("预约ID不能为空");
        }
        // 只能修改自己的预约
        User loginUser = (User) session.getAttribute("loginUser");
        if (!reservation.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权修改他人预约记录");
        }
        int res = reservationService.updateReservation(reservation);
        return res > 0 ? Result.success("修改成功") : Result.fail("修改失败");
    }

    // 删除预约
    @PostMapping("/delete")
    public Result<String> delete(@RequestBody Reservation reservation, HttpSession session){
        // 登录拦截
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        // 必须携带预约ID
        if (reservation == null || reservation.getResId() == null) {
            return Result.fail("预约ID不能为空");
        }
        // 只能删除自己的预约
        User loginUser = (User) session.getAttribute("loginUser");
        if (!reservation.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权删除他人预约记录");
        }
        int res = reservationService.deleteReservation(reservation.getResId());
        return res > 0 ? Result.success("删除成功") : Result.fail("删除失败");
    }
}
