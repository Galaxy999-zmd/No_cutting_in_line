package com.campus.service.impl;
import com.campus.entity.User;
import com.campus.mapper.UserMapper;
import com.campus.service.UserService;
import com.campus.util.Md5Util;
import com.campus.util.Result;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public Result<User> login(String account, String pwd) {
        // 新增：非空判断
        if (account == null || account.trim().isEmpty()) {
            return Result.fail("账号不能为空");
        }
        if (pwd == null || pwd.trim().isEmpty()) {
            return Result.fail("密码不能为空");
        }

        User user = userMapper.selectByAccount(account);
        if(user == null) return Result.fail("账号不存在");
        String md5Pwd = Md5Util.encrypt(pwd);
        if(!user.getUserPwd().equals(md5Pwd)){
            return Result.fail("密码错误");
        }
        // 新增：清空密码，隐藏敏感信息
        user.setUserPwd(null);
        return Result.success(user);
    }

    @Override
    public Result<String> register(User user) {
        // 可选：注册也加上账号密码非空校验
        if(user.getUserAccount() == null || user.getUserAccount().trim().isEmpty()){
            return Result.fail("账号不能为空");
        }
        if(user.getUserPwd() == null || user.getUserPwd().trim().isEmpty()){
            return Result.fail("密码不能为空");
        }
        if(user.getUserName() == null || user.getUserName().trim().isEmpty()){
            return Result.fail("姓名不能为空");
        }

        User exist = userMapper.selectByAccount(user.getUserAccount());
        if(exist != null) return Result.fail("账号已被注册");
        String md5 = Md5Util.encrypt(user.getUserPwd());
        user.setUserPwd(md5);
        userMapper.insert(user);
        return Result.success("注册成功");
    }
}
