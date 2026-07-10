package com.campus.service.impl;

import com.campus.entity.Notice;
import com.campus.mapper.NoticeMapper;
import com.campus.service.NoticeService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Resource
    private NoticeMapper noticeMapper;

    @Override
    public Notice getById(Integer noticeId) {
        return noticeMapper.selectById(noticeId);
    }

    @Override
    public int addNotice(Notice notice) {
        return noticeMapper.insert(notice);
    }

    @Override
    public int updateNotice(Notice notice) {
        return noticeMapper.update(notice);
    }

    @Override
    public int deleteNotice(Integer noticeId) {
        return noticeMapper.deleteById(noticeId);
    }

    @Override
    public List<Notice> selectByUserId(Integer userId) {
        return noticeMapper.selectByUserId(userId);
    }

    @Override
    public int markRead(Integer noticeId) {
        return noticeMapper.markRead(noticeId);
    }
}
