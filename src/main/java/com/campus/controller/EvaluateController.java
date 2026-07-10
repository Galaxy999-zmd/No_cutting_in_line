package com.campus.controller;

import com.campus.entity.Evaluate;
import com.campus.entity.User;
import com.campus.service.EvaluateService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/evaluate")
public class EvaluateController {

    @Resource
    private EvaluateService evaluateService;

    // 登录判断工具
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 根据id查询评价
    @PostMapping("/getById")
    public Result<Evaluate> getById(@RequestBody Evaluate evaluate, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (evaluate == null || evaluate.getEvaId() == null) {
            return Result.fail("评价ID不能为空");
        }
        Evaluate res = evaluateService.getById(evaluate.getEvaId());
        return Result.success(res);
    }

    // 新增评价（登录用户均可发布，用户ID从登录态获取）
    @PostMapping("/add")
    public Result<String> add(@RequestBody Evaluate evaluate, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        // 基础参数非空校验
        if (evaluate.getServiceId() == null
                || evaluate.getEvaContent() == null || evaluate.getEvaContent().trim().isEmpty()
                || evaluate.getEvaScore() == null) {
            return Result.fail("评价服务、评分、评价内容不能为空");
        }
        // 从登录态获取用户ID，覆盖前端传入值
        User loginUser = (User) session.getAttribute("loginUser");
        evaluate.setUserId(loginUser.getUserId());
        int res = evaluateService.addEvaluate(evaluate);
        return res > 0 ? Result.success("评价发布成功") : Result.fail("评价发布失败");
    }

    // 修改评价（仅本人可修改，用户ID从数据库校验）
    @PostMapping("/update")
    public Result<String> update(@RequestBody Evaluate evaluate, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (evaluate == null || evaluate.getEvaId() == null) {
            return Result.fail("评价ID不能为空");
        }
        // 从数据库查询原记录，校验是否本人
        Evaluate exist = evaluateService.getById(evaluate.getEvaId());
        if (exist == null) {
            return Result.fail("评价记录不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        if (!exist.getUserId().equals(loginUser.getUserId())) {
            return Result.fail("无权修改他人评价");
        }
        // 从登录态获取用户ID覆盖，防止前端伪造
        evaluate.setUserId(loginUser.getUserId());
        int res = evaluateService.updateEvaluate(evaluate);
        return res > 0 ? Result.success("评价修改成功") : Result.fail("评价修改失败");
    }

    // 删除评价（仅本人/管理员可删除，用户ID从数据库校验）
    @PostMapping("/delete")
    public Result<String> delete(@RequestBody Evaluate evaluate, HttpSession session){
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (evaluate == null || evaluate.getEvaId() == null) {
            return Result.fail("评价ID不能为空");
        }
        // 从数据库查询原记录
        Evaluate exist = evaluateService.getById(evaluate.getEvaId());
        if (exist == null) {
            return Result.fail("评价记录不存在");
        }
        User loginUser = (User) session.getAttribute("loginUser");
        // 本人或管理员可删除评价
        boolean isSelf = exist.getUserId().equals(loginUser.getUserId());
        boolean isAdmin = "校园管理员".equals(loginUser.getUserRole()) || "超级管理员".equals(loginUser.getUserRole());
        if (!isSelf && !isAdmin) {
            return Result.fail("无权删除他人评价");
        }
        int res = evaluateService.deleteEvaluate(evaluate.getEvaId());
        return res > 0 ? Result.success("评价删除成功") : Result.fail("评价删除失败");
    }
}