package com.campus.controller;

import com.campus.entity.Notice;
import com.campus.entity.User;
import com.campus.service.NoticeService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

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

    // 根据id查询通知（所有登录用户可查看）
    @PostMapping("/getById")
    public Result<Notice> getById(@RequestBody Notice notice, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (notice == null || notice.getNoticeId() == null) {
            return Result.fail("通知ID不能为空");
        }
        Notice res = noticeService.getById(notice.getNoticeId());
        return Result.success(res);
    }

    // 新增通知（仅管理员）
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
}
