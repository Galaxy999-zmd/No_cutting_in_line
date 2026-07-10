package com.campus.service;

import com.campus.entity.Notice;
import java.util.List;

public interface NoticeService {

    Notice getById(Integer noticeId);

    int addNotice(Notice notice);

    int updateNotice(Notice notice);

    int deleteNotice(Integer noticeId);

    List<Notice> selectByUserId(Integer userId);

    int markRead(Integer noticeId);
}
