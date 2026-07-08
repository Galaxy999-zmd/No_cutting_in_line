package com.campus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.entity.CampusService;
import com.campus.mapper.CampusServiceMapper;
import com.campus.service.CampusServiceService;
import com.campus.util.Result;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class CampusServiceServiceImpl extends ServiceImpl<CampusServiceMapper, CampusService> implements CampusServiceService {

    @Resource
    private CampusServiceMapper campusServiceMapper;

    @Override
    public Result<CampusService> getById(Integer serviceId) {
        CampusService data = campusServiceMapper.selectById(serviceId);
        return Result.success(data);
    }

    @Override
    public Result<IPage<CampusService>> listPage(Integer pageNum, Integer pageSize, String serviceType, String keyword, String serviceStatus) {
        Page<CampusService> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<CampusService> wrapper = new LambdaQueryWrapper<>();
        // 分类筛选
        if (serviceType != null && !serviceType.isEmpty()) {
            wrapper.eq(CampusService::getServiceType, serviceType);
        }
        // 名称模糊搜索
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(CampusService::getServiceName, keyword);
        }
        // 状态筛选（上架/下架）
        if (serviceStatus != null && !serviceStatus.isEmpty()) {
            wrapper.eq(CampusService::getServiceStatus, serviceStatus);
        }
        IPage<CampusService> pageResult = campusServiceMapper.selectPage(page, wrapper);
        return Result.success(pageResult);
    }

    @Override
    public Result<String> add(CampusService campusService) {
        // 数据库自动填充创建、更新时间，无需手动set
        campusServiceMapper.insert(campusService);
        return Result.success("新增服务成功");
    }

    @Override
    public Result<String> update(CampusService campusService) {
        campusServiceMapper.updateById(campusService);
        return Result.success("修改服务成功");
    }

    @Override
    public Result<Integer> getRemainNum(Integer serviceId) {
        // 临时逻辑，后端B写完预约表再完善真实剩余名额计算
        CampusService campusService = campusServiceMapper.selectById(serviceId);
        Integer maxNum = campusService.getServiceMaxNum();
        return Result.success(maxNum);
    }

    @Override
    public Result<String> getTimeRule(Integer serviceId) {
        CampusService campusService = campusServiceMapper.selectById(serviceId);
        return Result.success(campusService.getServiceTimeRule());
    }
}
