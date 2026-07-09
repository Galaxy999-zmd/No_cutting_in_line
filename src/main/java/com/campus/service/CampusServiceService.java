package com.campus.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.campus.entity.CampusService;
import com.campus.util.Result;
import java.util.List;

public interface CampusServiceService {
    // 根据id查询单条服务
    Result<CampusService> getById(Integer serviceId);

    // 分页查询服务列表
    Result<IPage<CampusService>> listPage(Integer pageNum, Integer pageSize, String serviceType, String keyword, String serviceStatus);

    // 新增校园服务
    Result<String> add(CampusService campusService);

    // 编辑校园服务
    Result<String> update(CampusService campusService);

    // 获取当前服务剩余可预约名额（提供给后端B调用）
    Result<Integer> getRemainNum(Integer serviceId);

    // 获取服务预约时段规则（提供给后端B调用）
    Result<String> getTimeRule(Integer serviceId);

    // ========== 新增：医务室相关配置方法 ==========
    void addMedicalDept(String deptName);
    void setMedicalDayMax(Integer serviceId, Integer dayMaxNum);

    // ========== 新增：图书馆相关配置方法 ==========
    void setLibSeatMaxHour(Integer serviceId, Integer maxHour);
    void setLibRoomMaxHour(Integer serviceId, Integer maxHour);

    // ========== 新增：体育馆相关配置方法 ==========
    void addStadiumCourt(String courtName);
    void setCourtDayMaxNum(Integer courtId, Integer dayMax);

    // ========== 新增：批量、分类查询通用方法 ==========
    void batchOfflineService(List<Integer> idList);
    List<CampusService> listByType(String serviceType);
}
