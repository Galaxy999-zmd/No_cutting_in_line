package com.campus.controller;

import com.campus.entity.Notice;
import com.campus.entity.User;
import com.campus.service.NoticeService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/notice")
public class NoticeController {

    @Resource
    private NoticeService noticeService;

    // 登录判断工具
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 管理员判断工具
    private boolean isAdmin(HttpSession session) {
        Object userObj = session.getAttribute("loginUser");
        if (userObj == null) {
            return false;
        }
        User loginUser = (User) userObj;
        return "校园管理员".equals(loginUser.getUserRole()) || "超级管理员".equals(loginUser.getUserRole());
    }

    // 根据id查询通知（仅限查看自己的通知）
    @PostMapping("/getById")
    public Result<Notice> getById(@RequestBody Notice notice, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (notice == null || notice.getNoticeId() == null) {
            return Result.fail("通知ID不能为空");
        }
        Notice res = noticeService.getById(notice.getNoticeId());
        if (res == null) {
            return Result.fail("通知不存在");
        }
        // 只能查看自己的通知
        User loginUser = (User) session.getAttribute("loginUser");
        if (!res.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权查看他人的通知");
        }
        return Result.success(res);
    }

    // 新增通知（仅管理员，发布者ID从登录态获取）
    @PostMapping("/add")
    public Result<String> add(@RequestBody Notice notice, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        // 基础参数非空校验
        if (notice.getNoticeTitle() == null || notice.getNoticeTitle().trim().isEmpty()
                || notice.getNoticeContent() == null || notice.getNoticeContent().trim().isEmpty()) {
            return Result.fail("通知标题、内容不能为空");
        }
        // 从登录态获取发布者ID，覆盖前端传入值
        User loginUser = (User) session.getAttribute("loginUser");
        notice.setUserId(loginUser.getUserId());
        int res = noticeService.addNotice(notice);
        return res > 0 ? Result.success("通知发布成功") : Result.fail("通知发布失败");
    }

    // 修改通知（仅管理员）
    @PostMapping("/update")
    public Result<String> update(@RequestBody Notice notice, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        if (notice == null || notice.getNoticeId() == null) {
            return Result.fail("通知ID不能为空");
        }
        int res = noticeService.updateNotice(notice);
        return res > 0 ? Result.success("通知修改成功") : Result.fail("通知修改失败");
    }

    // 删除通知（仅管理员）
    @PostMapping("/delete")
    public Result<String> delete(@RequestBody Notice notice, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        if (notice == null || notice.getNoticeId() == null) {
            return Result.fail("通知ID不能为空");
        }
        int res = noticeService.deleteNotice(notice.getNoticeId());
        return res > 0 ? Result.success("通知删除成功") : Result.fail("通知删除失败");
    }

    // 查询当前登录用户的通知列表
    @GetMapping("/list")
    public Result<List<Notice>> list(HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        List<Notice> list = noticeService.selectByUserId(loginUser.getUserId());
        return Result.success(list);
    }

    // 标记通知为已读
    @PutMapping("/read/{id}")
    public Result<String> markRead(@PathVariable("id") Integer noticeId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        Notice exist = noticeService.getById(noticeId);
        if (exist == null) {
            return Result.fail("通知不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        if (!exist.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权操作他人的通知");
        }
        noticeService.markRead(noticeId);
        return Result.success("已标记为已读");
    }
}
