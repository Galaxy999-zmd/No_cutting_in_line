package com.campus.controller;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.campus.entity.CampusService;
import com.campus.service.CampusServiceService;
import com.campus.util.Result;
import com.campus.util.SessionAuthUtil;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/service")
public class ServiceController {

    @Resource
    private CampusServiceService campusServiceService;

    // 1. 查询全部一级服务分类
    @GetMapping("/getAllType")
    public Result<String[]> getAllType(HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        String[] types = {"医疗服务", "学习场地", "运动场地", "校园活动", "访客入校"};
        return Result.success(types);
    }

    // 2. 分页查询可用场馆列表（学生首页，仅展示“场馆可用”的服务）
    // 兼容前端 /service/list
    @GetMapping({"/listPage", "/list"})
    public Result<IPage<CampusService>> listPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "100") Integer pageSize,
            String serviceType,
            String keyword,
            @RequestParam(required = false) Integer admin,
            HttpSession session
    ) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        String statusFilter = (admin != null && admin == 1) ? null : "场馆可用";
        return campusServiceService.listPage(pageNum, pageSize, serviceType, keyword, statusFilter);
    }

    // 3. 根据id查询服务详情
    @GetMapping("/getById")
    public Result<CampusService> getById(Integer serviceId, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        return campusServiceService.getById(serviceId);
    }

    // 4. 管理员新增服务
    @PostMapping("/add")
    public Result<String> add(@RequestBody CampusService campusService, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (campusService.getServiceName() == null || campusService.getServiceName().trim().isEmpty()
                || campusService.getServiceMaxNum() == null
                || campusService.getServiceType() == null || campusService.getServiceType().trim().isEmpty()
                || campusService.getServiceTimeRule() == null || campusService.getServiceTimeRule().trim().isEmpty()) {
            return Result.fail(50005, "服务名称、最大预约名额、服务类型、预约时段规则不能为空");
        }
        return campusServiceService.add(campusService);
    }

    // 5. 管理员编辑服务（兼容前端 /edit）
    @PutMapping({"/update", "/edit"})
    public Result<String> update(@RequestBody CampusService campusService, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (campusService.getServiceId() == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        return campusServiceService.update(campusService);
    }

    // 6. 修改场馆状态：场馆可用 / 场馆暂不可用
    // 兼容前端 /status（前端传 JSON body {id, status}）
    @PutMapping({"/updateStatus", "/status"})
    public Result<String> updateStatus(@RequestBody Map<String, Object> params, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        Integer serviceId = params.get("id") != null ? Integer.valueOf(params.get("id").toString()) : null;
        String serviceStatus = params.get("status") != null ? params.get("status").toString() : null;
        if (serviceId == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        if (serviceStatus == null || serviceStatus.trim().isEmpty()) {
            return Result.fail(50005, "服务状态不能为空");
        }
        if (!"场馆可用".equals(serviceStatus) && !"场馆暂不可用".equals(serviceStatus)) {
            return Result.fail("状态仅支持：场馆可用、场馆暂不可用");
        }
        CampusService cs = new CampusService();
        cs.setServiceId(serviceId);
        cs.setServiceStatus(serviceStatus);
        campusServiceService.update(cs);
        return Result.success("状态修改完成");
    }

    // 7. 删除场馆（置为“场馆暂不可用”，用户不再能查询或预约）
    @DeleteMapping("/delete")
    public Result<String> delete(Integer serviceId, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (serviceId == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        CampusService cs = new CampusService();
        cs.setServiceId(serviceId);
        cs.setServiceStatus("场馆暂不可用");
        campusServiceService.update(cs);
        return Result.success("场馆已删除，用户不可见且不可预约");
    }

    // 8. 获取剩余预约名额
    @GetMapping("/getRemainNum")
    public Result<Integer> getRemainNum(Integer serviceId, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        return campusServiceService.getRemainNum(serviceId);
    }

    // 9. 获取时段规则
    @GetMapping("/getTimeRule")
    public Result<String> getTimeRule(Integer serviceId, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (serviceId == null) {
            return Result.fail(50005, "服务ID不能为空");
        }
        return campusServiceService.getTimeRule(serviceId);
    }
    // ========== 1.医务室相关配置 ==========
    // 新增科室
    @PostMapping("/service/medical/department/add")
    public Result<String> addMedicalDept(HttpSession session, @RequestParam String deptName) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        campusServiceService.addMedicalDept(deptName);
        return Result.success("科室新增成功");
    }

    // 设置医务室单日最大预约限额
    @PutMapping("/service/medical/limit")
    public Result<String> setMedicalDayLimit(HttpSession session,
                                             @RequestParam Integer serviceId,
                                             @RequestParam Integer dayMaxNum) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (serviceId == null || dayMaxNum == null) {
            return Result.fail(50005, "服务ID、限额不能为空");
        }
        campusServiceService.setMedicalDayMax(serviceId, dayMaxNum);
        return Result.success("限额设置完成");
    }

    // ========== 2.图书馆配置 ==========
    // 单人自习座位最大预约时长
    @PutMapping("/service/lib/seat/config")
    public Result<String> setLibSeatHour(HttpSession session,
                                         @RequestParam Integer serviceId,
                                         @RequestParam Integer maxHour) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (serviceId == null || maxHour == null) {
            return Result.fail(50005, "参数不能为空");
        }
        campusServiceService.setLibSeatMaxHour(serviceId, maxHour);
        return Result.success("座位时长配置完成");
    }

    // 研讨室多人预约时长限制
    @PutMapping("/service/lib/room/config")
    public Result<String> setLibRoomHour(HttpSession session,
                                         @RequestParam Integer serviceId,
                                         @RequestParam Integer maxHour) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (serviceId == null || maxHour == null) {
            return Result.fail(50005, "参数不能为空");
        }
        campusServiceService.setLibRoomMaxHour(serviceId, maxHour);
        return Result.success("研讨室时长配置完成");
    }

    // ==========3.体育馆场地配置 ==========
    // 新增运动场地
    @PostMapping("/service/stadium/court/add")
    public Result<String> addStadiumCourt(HttpSession session, @RequestParam String courtName) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        campusServiceService.addStadiumCourt(courtName);
        return Result.success("场地新增成功");
    }

    // 场地单日预约次数上限
    @PutMapping("/service/stadium/court/limit")
    public Result<String> setCourtDayMax(HttpSession session,
                                         @RequestParam Integer courtId,
                                         @RequestParam Integer dayMax) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (courtId == null || dayMax == null) {
            return Result.fail(50005, "参数不能为空");
        }
        campusServiceService.setCourtDayMaxNum(courtId, dayMax);
        return Result.success("场地限额设置完成");
    }

    // ==========通用后台批量操作接口 ==========
    // 批量将场馆置为暂不可用
    @PutMapping("/service/batch/offline")
    public Result<String> batchOffline(HttpSession session, @RequestParam List<Integer> idList) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        if (idList == null || idList.size() == 0) {
            return Result.fail(50005, "至少选择一个服务");
        }
        campusServiceService.batchOfflineService(idList);
        return Result.success("批量删除完成");
    }

    // 根据一级分类查询所有服务（学生、管理员均可访问，无管理员拦截）
    @GetMapping("/service/list/type")
    public Result<List<CampusService>> listByType(@RequestParam String serviceType) {
        List<CampusService> list = campusServiceService.listByType(serviceType);
        return Result.success(list);
    }

}
