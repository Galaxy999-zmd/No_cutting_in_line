package com.campus.service;

import com.campus.entity.Evaluate;
import java.util.List;

public interface EvaluateService {

    Evaluate getById(Integer evaId);

    int addEvaluate(Evaluate evaluate);

    int updateEvaluate(Evaluate evaluate);

    int deleteEvaluate(Integer evaId);

    List<Evaluate> selectAll();
}
