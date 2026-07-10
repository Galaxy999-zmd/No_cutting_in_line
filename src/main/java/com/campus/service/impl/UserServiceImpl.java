package com.campus.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.entity.User;
import com.campus.mapper.UserMapper;
import com.campus.service.UserService;
import com.campus.util.Md5Util;
import com.campus.util.Result;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;

@Service
// 恢复继承MP父类
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public Result<User> login(String account, String pwd) {
        if (account == null || account.trim().isEmpty()) {
            return Result.fail("账号不能为空");
        }
        if (pwd == null || pwd.trim().isEmpty()) {
            return Result.fail("密码不能为空");
        }
        User user = userMapper.selectByAccount(account);
        if(user == null) return Result.fail("账号不存在");
        if("禁用".equals(user.getUserStatus())) return Result.fail("账号已被禁用，请联系管理员");
        String md5Pwd = Md5Util.encrypt(pwd);
        if(!user.getUserPwd().equals(md5Pwd)){
            return Result.fail("密码错误");
        }
        // 禁用校验：账号被禁用则不允许登录
        if ("禁用".equals(user.getUserStatus())) {
            return Result.fail("该账号已被禁用，请联系管理员");
        }
        user.setUserPwd(null);
        return Result.success(user);
    }

    @Override
    public Result<String> register(User user) {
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
        user.setUserRole("普通用户");
        // 使用MP自带insert
        this.save(user);
        return Result.success(null, "注册成功");
    }

    @Override
    public Result<Void> logout(HttpSession session) {
        if(session != null) {
            session.invalidate();
        }
        return Result.success(null, "登出成功");
    }

//    @Override
//    public Result<String> updateUserInfo(Integer userId, String userName, String userPhone) {
//        User updateUser = new User();
//        updateUser.setUserId(userId);
//        updateUser.setUserName(userName);
//        updateUser.setUserPhone(userPhone);
//        boolean success = this.updateById(updateUser);
//        return success ? Result.success("个人信息修改成功") : Result.fail("修改失败");
//    }
    @Override
    public Result<String> updateUserInfo(Integer userId, String userName, String userPhone) {
        int rows = userMapper.updateNamePhone(userId, userName, userPhone);
        return rows > 0 ? Result.success("个人信息修改成功") : Result.fail("修改失败");
    }



//    @Override
//    public Result<String> updatePwd(Integer userId, String oldPwd, String newPwd) {
//        User user = this.getById(userId);
//        String oldMd5 = Md5Util.encrypt(oldPwd);
//        if(!user.getUserPwd().equals(oldMd5)){
//            return Result.fail("原密码输入错误");
//        }
//        User updateUser = new User();
//        updateUser.setUserId(userId);
//        updateUser.setUserPwd(Md5Util.encrypt(newPwd));
//        this.updateById(updateUser);
//        return Result.success("密码修改成功");
//    }
//@Override
//public Result<String> updatePwd(Integer userId, String oldPwd, String newPwd) {
//    User user = this.getById(userId);
//    String oldMd5 = Md5Util.encrypt(oldPwd);
//    if(!user.getUserPwd().equals(oldMd5)){
//        return Result.fail("原密码输入错误");
//    }
//    String newMd5 = Md5Util.encrypt(newPwd);
//    userMapper.updatePwd(userId, newMd5);
//    return Result.success("密码修改成功");
//}
@Override
public Result<String> updatePwd(Integer userId, String oldPwd, String newPwd) {
    // 替换 this.getById 为自定义mapper查询
    User user = userMapper.selectById(userId);
    String oldMd5 = Md5Util.encrypt(oldPwd);
    if(!user.getUserPwd().equals(oldMd5)){
        return Result.fail("原密码输入错误");
    }
    String newMd5 = Md5Util.encrypt(newPwd);
    userMapper.updatePwd(userId, newMd5);
    return Result.success("密码修改成功");
}



    @Override
    public Result<List<User>> getAllUser() {
        List<User> userList = this.list();
        for(User u : userList){
            u.setUserPwd(null);
        }
        return Result.success(userList);
    }

    @Override
    public Result<String> addAdminUser(User user) {
        User exist = userMapper.selectByAccount(user.getUserAccount());
        if (exist != null) {
            return Result.fail("该账号已存在，无法新增");
        }
        String md5Pwd = Md5Util.encrypt(user.getUserPwd());
        user.setUserPwd(md5Pwd);
        user.setUserStatus("正常");
        this.save(user);
        return Result.success("账号创建完成");
    }

    // 原来的旧代码（删掉）
    /*
    @Override
    public Result<String> updateUser(User user) {
        boolean success = this.updateById(user);
        return success ? Result.success("修改成功") : Result.fail("修改失败：该用户不存在");
    }
    */

    // 替换成下面这段新代码
    @Override
    public Result<String> updateUser(User user) {
        // 只更新账号状态，角色功能已删除，不会传入userRole
        int affectRows = userMapper.updateStatus(user.getUserId(), user.getUserStatus());
        if (affectRows > 0) {
            return Result.success("账号状态修改成功");
        } else {
            return Result.fail("修改失败：该用户不存在");
        }
    }
}
