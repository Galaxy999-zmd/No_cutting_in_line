package com.campus.controller;

import com.campus.entity.Notice;
import com.campus.service.NoticeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

@RestController
@RequestMapping("/notice")
public class NoticeController {

    @Resource
    private NoticeService noticeService;

    // 根据id查询（POST JSON）
    @PostMapping("/getById")
    public Notice getById(@RequestBody Notice notice){
        return noticeService.getById(notice.getNoticeId());
    }

    // 新增通知
    @PostMapping("/add")
    public int add(@RequestBody Notice notice){
        return noticeService.addNotice(notice);
    }

    // 修改通知
    @PostMapping("/update")
    public int update(@RequestBody Notice notice){
        return noticeService.updateNotice(notice);
    }

    // 删除通知（POST JSON）
    @PostMapping("/delete")
    public int delete(@RequestBody Notice notice){
        return noticeService.deleteNotice(notice.getNoticeId());
    }
}
