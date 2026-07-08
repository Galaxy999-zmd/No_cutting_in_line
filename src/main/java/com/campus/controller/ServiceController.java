package com.campus.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.campus.entity.CampusService;
import com.campus.entity.User;
import com.campus.service.CampusServiceService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/service")
public class ServiceController {

    @Resource
    private CampusServiceService campusServiceService;

    // 工具：判断是否登录
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 工具：判断是否管理员
    private boolean isAdmin(HttpSession session) {
        Object userObj = session.getAttribute("loginUser");
        if (userObj == null) {
            return false;
        }
        User loginUser = (User) userObj;
        return "校园管理员".equals(loginUser.getUserRole()) || "超级管理员".equals(loginUser.getUserRole());
    }

    // 1. 查询全部一级服务分类
    @GetMapping("/getAllType")
    public Result<String[]> getAllType(HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        String[] types = {"医疗服务", "学习场地", "运动场地", "校园活动", "访客入校"};
        return Result.success(types);
    }

    // 2. 分页查询上架服务列表（学生首页）
    @GetMapping("/listPage")
    public Result<IPage<CampusService>> listPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            String serviceType,
            String keyword,
            HttpSession session
    ) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        return campusServiceService.listPage(pageNum, pageSize, serviceType, keyword, "上架");
    }

    // 3. 根据id查询服务详情
    @GetMapping("/getById")
    public Result<CampusService> getById(Integer serviceId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail("服务ID不能为空");
        }
        return campusServiceService.getById(serviceId);
    }

    // 4. 管理员新增服务
    @PostMapping("/add")
    public Result<String> add(@RequestBody CampusService campusService, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        if (campusService.getServiceName() == null || campusService.getServiceName().trim().isEmpty()
                || campusService.getServiceMaxNum() == null
                || campusService.getServiceType() == null || campusService.getServiceType().trim().isEmpty()
                || campusService.getServiceTimeRule() == null || campusService.getServiceTimeRule().trim().isEmpty()) {
            return Result.fail("服务名称、最大预约名额、服务类型、预约时段规则不能为空");
        }
        return campusServiceService.add(campusService);
    }

    // 5. 管理员编辑服务
    @PutMapping("/update")
    public Result<String> update(@RequestBody CampusService campusService, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        if (campusService.getServiceId() == null) {
            return Result.fail("服务ID不能为空");
        }
        return campusServiceService.update(campusService);
    }

    // 6. 修改服务上下架状态
    @PutMapping("/updateStatus")
    public Result<String> updateStatus(Integer serviceId, String serviceStatus, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        // 防全表更新校验
        if (serviceId == null) {
            return Result.fail("服务ID不能为空");
        }
        if (serviceStatus == null || serviceStatus.trim().isEmpty()) {
            return Result.fail("服务状态不能为空");
        }
        CampusService cs = new CampusService();
        cs.setServiceId(serviceId);
        cs.setServiceStatus(serviceStatus);
        campusServiceService.update(cs);
        return Result.success("状态修改完成");
    }

    // 7. 逻辑删除（下架代替真实删除）
    @DeleteMapping("/delete")
    public Result<String> delete(Integer serviceId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (!isAdmin(session)) {
            return Result.fail("无管理员操作权限");
        }
        if (serviceId == null) {
            return Result.fail("服务ID不能为空");
        }
        CampusService cs = new CampusService();
        cs.setServiceId(serviceId);
        cs.setServiceStatus("下架");
        campusServiceService.update(cs);
        return Result.success("服务已下架");
    }

    // 8. 获取剩余预约名额
    @GetMapping("/getRemainNum")
    public Result<Integer> getRemainNum(Integer serviceId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail("服务ID不能为空");
        }
        return campusServiceService.getRemainNum(serviceId);
    }

    // 9. 获取时段规则
    @GetMapping("/getTimeRule")
    public Result<String> getTimeRule(Integer serviceId, HttpSession session) {
        if (!isLogin(session)) {
            return Result.fail("请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail("服务ID不能为空");
        }
        return campusServiceService.getTimeRule(serviceId);
    }
}
