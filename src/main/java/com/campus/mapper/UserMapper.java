package com.campus.mapper;
import com.campus.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User selectByAccount(@Param("account") String account);
    User selectByAccountAndPwd(@Param("account") String account, @Param("pwd") String pwd);
    int insert(User user);
}
