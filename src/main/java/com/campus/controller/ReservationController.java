package com.campus.controller;

import com.campus.entity.Reservation;
import com.campus.entity.Notice;
import com.campus.entity.User;
import com.campus.service.ReservationService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Resource
    private ReservationService reservationService;

    @Resource
    private com.campus.mapper.NoticeMapper noticeMapper;

    // 登录判断工具
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 根据id查询预约详情（仅限查询本人的预约记录）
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
        if (res == null) {
            return Result.fail("预约记录不存在");
        }
        // 只能查看自己的预约记录
        User loginUser = (User) session.getAttribute("loginUser");
        if (!res.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权查看他人的预约记录");
        }
        return Result.success(res);
    }

    // 新增预约（用户ID从登录态获取，禁止前端传入）
    // 兼容前端 /visitor
    @PostMapping({"/add", "/visitor"})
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
        // 从登录态获取用户ID，覆盖前端传入值，保证数据安全
        User loginUser = (User) session.getAttribute("loginUser");
        reservation.setUserId(loginUser.getUserId());
        // 预约提交后默认为待审核状态，由管理员审核后发送预约结果通知
        reservation.setResStatus("待审核");
        int res = reservationService.addReservation(reservation);
        if (res > 0) {
            return Result.success("预约成功");
        } else if (res == -1) {
            return Result.fail("预约人数超出服务最大名额，预约失败");
        } else {
            return Result.fail("预约失败");
        }
    }

    // 修改预约（用户ID从登录态获取，禁止前端传入）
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
        // 从数据库查询原记录，校验是否本人
        Reservation exist = reservationService.getById(reservation.getResId());
        if (exist == null) {
            return Result.fail("预约记录不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        if (!exist.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权修改他人预约记录");
        }
        // 从登录态获取用户ID覆盖，防止前端伪造
        reservation.setUserId(loginUser.getUserId());
        int res = reservationService.updateReservation(reservation);
        return res > 0 ? Result.success("修改成功") : Result.fail("修改失败");
    }

    // 删除预约（用户ID从登录态获取，禁止前端传入）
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
        // 从数据库查询原记录，校验是否本人
        Reservation exist = reservationService.getById(reservation.getResId());
        if (exist == null) {
            return Result.fail("预约记录不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        if (!exist.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权删除他人预约记录");
        }
        int res = reservationService.deleteReservation(reservation.getResId());
        return res > 0 ? Result.success("删除成功") : Result.fail("删除失败");
    }

    // 管理员审核预约（将待审核改为预约成功或预约失败，并自动发送通知）
    @PostMapping("/audit")
    public Result<String> audit(@RequestBody Reservation req, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        boolean isAdmin = "校园管理员".equals(loginUser.getUserRole())
                || "超级管理员".equals(loginUser.getUserRole());
        if (!isAdmin) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (req.getResId() == null) {
            return Result.fail("预约ID不能为空");
        }
        if (req.getResStatus() == null || req.getResStatus().trim().isEmpty()) {
            return Result.fail("审核结果不能为空");
        }
        String auditResult = req.getResStatus();
        if (!"预约成功".equals(auditResult) && !"预约失败".equals(auditResult)) {
            return Result.fail("审核结果仅支持：预约成功、预约失败");
        }
        // 查询原记录，校验状态是否为待审核
        Reservation exist = reservationService.getById(req.getResId());
        if (exist == null) {
            return Result.fail("预约记录不存在");
        }
        if (!"待审核".equals(exist.getResStatus())) {
            return Result.fail("当前状态不允许审核，仅待审核状态的预约可以审核");
        }
        // 执行审核
        int rows = reservationService.auditReservation(req.getResId(), auditResult);
        if (rows <= 0) {
            return Result.fail("审核失败");
        }
        // 创建通知发送给预约用户
        Notice notice = new Notice();
        notice.setUserId(exist.getUserId());
        notice.setNoticeTitle("预约审核结果");
        String content = "您的预约（" + exist.getResDate() + " " + exist.getResTimeSlot() + "）";
        if ("预约成功".equals(auditResult)) {
            content += "已通过审核，请按时到场。";
            notice.setNoticeType("预约成功");
        } else {
            content += "未通过审核。";
            notice.setNoticeType("审核结果");
        }
        notice.setNoticeContent(content);
        notice.setIsRead(0);
        noticeMapper.insert(notice);
        return Result.success("审核完成，通知已发送");
    }

    // 查询当前登录用户的预约列表（兼容前端 /my）
    @GetMapping("/my")
    public Result<List<Reservation>> getMyReservations(HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        List<Reservation> list = reservationService.selectByUserId(loginUser.getUserId());
        return Result.success(list);
    }

    // 兼容前端 /reserve/allOrder（查询所有预约列表，管理员用）
    @GetMapping("/allOrder")
    public Result<List<Reservation>> getAllOrder(HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        List<Reservation> list = reservationService.selectAll();
        return Result.success(list);
    }

    // 兼容前端 /reserve/auditList（查询待审核预约列表，管理员用）
    @GetMapping("/auditList")
    public Result<List<Reservation>> getAuditList(HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        List<Reservation> list = reservationService.selectByStatus("待审核");
        return Result.success(list);
    }

    // 取消预约（兼容前端 PUT /cancel/{id}）
    @PutMapping("/cancel/{id}")
    public Result<String> cancel(@PathVariable("id") Integer resId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        Reservation exist = reservationService.getById(resId);
        if (exist == null) {
            return Result.fail("预约记录不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        if (!exist.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权取消他人预约");
        }
        reservationService.auditReservation(resId, "已取消");
        return Result.success("预约已取消");
    }

    // 兼容前端 /reserve/pass
    @PostMapping("/pass")
    public Result<String> auditPass(@RequestBody Map<String, Object> params, HttpSession session) {
        Integer resId = params.get("resId") != null ? Integer.valueOf(params.get("resId").toString()) : null;
        Reservation req = new Reservation();
        req.setResId(resId);
        req.setResStatus("预约成功");
        return audit(req, session);
    }

    // 兼容前端 /reserve/reject
    @PostMapping("/reject")
    public Result<String> auditReject(@RequestBody Map<String, Object> params, HttpSession session) {
        Integer resId = params.get("resId") != null ? Integer.valueOf(params.get("resId").toString()) : null;
        Reservation req = new Reservation();
        req.setResId(resId);
        req.setResStatus("预约失败");
        return audit(req, session);
    }
}
