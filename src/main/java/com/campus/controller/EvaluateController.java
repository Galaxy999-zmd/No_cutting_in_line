package com.campus.controller;

import com.campus.entity.Evaluate;
import com.campus.service.EvaluateService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/evaluate")
public class EvaluateController {

    @Resource
    private EvaluateService evaluateService;

    // 根据id查询（POST JSON）
    @PostMapping("/getById")
    public Evaluate getById(@RequestBody Evaluate evaluate){
        return evaluateService.getById(evaluate.getEvaId());
    }

    // 新增评价
    @PostMapping("/add")
    public int add(@RequestBody Evaluate evaluate){
        return evaluateService.addEvaluate(evaluate);
    }

    // 修改评价
    @PostMapping("/update")
    public int update(@RequestBody Evaluate evaluate){
        return evaluateService.updateEvaluate(evaluate);
    }

    // 删除评价（POST JSON）
    @PostMapping("/delete")
    public int delete(@RequestBody Evaluate evaluate){
        return evaluateService.deleteEvaluate(evaluate.getEvaId());
    }
}
