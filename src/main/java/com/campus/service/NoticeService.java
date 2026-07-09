package com.campus.service;

import com.campus.entity.Notice;

public interface NoticeService {

    Notice getById(Integer noticeId);

    int addNotice(Notice notice);

    int updateNotice(Notice notice);

    int deleteNotice(Integer noticeId);
}
