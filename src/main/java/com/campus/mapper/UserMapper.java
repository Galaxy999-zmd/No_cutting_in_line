package com.campus.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    User selectByAccount(@Param("account") String account);
    User selectByAccountAndPwd(@Param("account") String account, @Param("pwd") String pwd);

    // 根据ID查用户（修复修改密码报错）
    @Select("SELECT * FROM user WHERE user_id = #{userId}")
    User selectById(@Param("userId") Integer userId);

    // 1、账号启用/禁用
    @Update("UPDATE user SET user_status = #{userStatus} WHERE user_id = #{userId}")
    int updateStatus(@Param("userId") Integer userId, @Param("userStatus") String userStatus);

    // 2、修改姓名手机号
    @Update("UPDATE user SET user_name = #{userName}, user_phone = #{userPhone} WHERE user_id = #{userId}")
    int updateNamePhone(@Param("userId") Integer userId,
                        @Param("userName") String userName,
                        @Param("userPhone") String userPhone);

    // 3、修改密码
    @Update("UPDATE user SET user_pwd = #{newPwd} WHERE user_id = #{userId}")
    int updatePwd(@Param("userId") Integer userId, @Param("newPwd") String newPwd);
}
