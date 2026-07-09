package com.campus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.entity.User;
import com.campus.util.Result;
import javax.servlet.http.HttpSession;
import java.util.List;

// 恢复继承IService，必须保留，否则this.save/list/getById全部报错
public interface UserService extends IService<User> {
    // 原有登录注册方法保留
    Result<User> login(String account, String pwd);
    Result<String> register(User user);

    // 业务方法
    Result<Void> logout(HttpSession session);
    Result<String> updateUserInfo(Integer userId, String userName, String userPhone);
    Result<String> updatePwd(Integer userId, String oldPwd, String newPwd);
    Result<List<User>> getAllUser();
    Result<String> addAdminUser(User user);
    Result<String> updateUser(User user);
    // 删掉这一行多余的：Result<String> updateUserById(Integer userId, String userRole, String userStatus);
}
