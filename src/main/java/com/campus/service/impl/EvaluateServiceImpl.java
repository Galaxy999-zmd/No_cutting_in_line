package com.campus.service.impl;

import com.campus.entity.Evaluate;
import com.campus.mapper.EvaluateMapper;
import com.campus.service.EvaluateService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class EvaluateServiceImpl implements EvaluateService {

    @Resource
    private EvaluateMapper evaluateMapper;

    @Override
    public Evaluate getById(Integer evaId) {
        return evaluateMapper.selectById(evaId);
    }

    @Override
    public int addEvaluate(Evaluate evaluate) {
        return evaluateMapper.insert(evaluate);
    }

    @Override
    public int updateEvaluate(Evaluate evaluate) {
        return evaluateMapper.update(evaluate);
    }

    @Override
    public int deleteEvaluate(Integer evaId) {
        return evaluateMapper.deleteById(evaId);
    }

    @Override
    public List<Evaluate> selectAll() {
        return evaluateMapper.selectAll();
    }
}
