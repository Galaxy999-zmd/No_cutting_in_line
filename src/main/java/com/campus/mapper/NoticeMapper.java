package com.campus.mapper;

import com.campus.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

public interface NoticeMapper {

    @Select("select * from notice where notice_id = #{noticeId}")
    Notice selectById(@Param("noticeId") Integer noticeId);

    @Insert("insert into notice(user_id, notice_title, notice_content, notice_type, is_read, create_time) " +
            "values(#{userId},#{noticeTitle},#{noticeContent},#{noticeType},#{isRead},now())")
    int insert(Notice notice);

    @Update("update notice set user_id=#{userId},notice_title=#{noticeTitle},notice_content=#{noticeContent}," +
            "notice_type=#{noticeType},is_read=#{isRead} where notice_id=#{noticeId}")
    int update(Notice notice);

    @Delete("delete from notice where notice_id = #{noticeId}")
    int deleteById(@Param("noticeId") Integer noticeId);

    @Select("select * from notice where user_id = #{userId} order by create_time desc")
    List<Notice> selectByUserId(@Param("userId") Integer userId);

    @Update("update notice set is_read = 1 where notice_id = #{noticeId}")
    int markRead(@Param("noticeId") Integer noticeId);
}
