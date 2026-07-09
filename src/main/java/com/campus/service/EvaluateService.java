package com.campus.service;

import com.campus.entity.Evaluate;

public interface EvaluateService {

    Evaluate getById(Integer evaId);

    int addEvaluate(Evaluate evaluate);

    int updateEvaluate(Evaluate evaluate);

    int deleteEvaluate(Integer evaId);
}
