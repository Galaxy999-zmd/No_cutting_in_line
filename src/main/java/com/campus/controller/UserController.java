package com.campus.controller;
import com.campus.entity.User;
import com.campus.service.UserService;
import com.campus.util.Result;
import com.campus.util.SessionAuthUtil;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    // 登录接口（适配前端传参字段名 username/password）
    @PostMapping("/login")
    public Result<User> login(@RequestBody Map<String,String> params, HttpServletRequest request){
        // 手动获取参数，适配底层Service接口
        String account = params.get("username");
        String pwd = params.get("password");

        // 补齐判空！！这就是你500报错的根源
        if(account == null || account.trim().isEmpty()){
            return Result.fail("账号不能为空");
        }
        if(pwd == null || pwd.trim().isEmpty()){
            return Result.fail("密码不能为空");
        }

        Result<User> loginResult = userService.login(account,pwd);

        // 登录成功存入session
        if (loginResult.getCode() == 200) {
            User loginUser = loginResult.getData();
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", loginUser);
        }
        return loginResult;
    }

    // 注册接口（改为管理员专用，学生由管理员录入）
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user, HttpSession session){
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        return userService.addAdminUser(user);
    }

    // 1、退出登录接口
    @PostMapping("/logout")
    public Result<String> logout(HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "当前未登录，无需退出");
        }
        session.invalidate();
        return Result.success("退出登录成功");
    }

    // 2、修改个人信息（兼容前端 /profile/edit）
    @PutMapping({"/updateInfo", "/profile/edit"})
    public Result<String> updateInfo(HttpSession session, @RequestBody Map<String,String> params) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = SessionAuthUtil.getLoginUser(session);
        // 兼容前端 snake_case 字段名
        String userName = params.getOrDefault("user_name", params.get("userName"));
        String userPhone = params.getOrDefault("user_phone", params.get("userPhone"));
        return userService.updateUserInfo(loginUser.getUserId(), userName, userPhone);
    }

    // 3、修改密码（兼容前端 /password/update）
    @PutMapping({"/updatePwd", "/password/update"})
    public Result<String> updatePwd(HttpSession session, @RequestBody Map<String,String> params) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = SessionAuthUtil.getLoginUser(session);
        String oldPwd = params.get("oldPwd");
        String newPwd = params.get("newPwd");
        return userService.updatePwd(loginUser.getUserId(), oldPwd, newPwd);
    }

    // 4、管理员：查询全部用户（兼容前端 /list）
    @GetMapping({"/super/user/list", "/list"})
    public Result<List<User>> getAllUser(HttpSession session) {
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "仅管理员可访问");
        }
        return userService.getAllUser();
    }

    // 5、获取当前登录用户个人信息（兼容前端 /profile）
    @GetMapping("/profile")
    public Result<User> getProfile(HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        User loginUser = SessionAuthUtil.getLoginUser(session);
        return Result.success(loginUser);
    }

    // 6、管理员重置用户密码（兼容前端 /resetPwd）
    @PostMapping("/resetPwd")
    public Result<String> resetPwd(@RequestBody Map<String,String> params, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        String account = params.get("account");
        if (account == null || account.trim().isEmpty()) {
            return Result.fail("账号不能为空");
        }
        // 重置为默认密码 123456
        User user = new User();
        user.setUserAccount(account);
        user.setUserPwd("123456");
        return userService.addAdminUser(user);
    }

    // 新增系统账号（管理员创建学生/校园管理员/超级管理员）
    @PostMapping("/admin/add")
    public Result<String> addUser(@RequestBody User user, HttpSession session) {
        // 登录校验
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        // 所有管理员均可操作
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        // 参数判空
        if (user.getUserAccount() == null || user.getUserAccount().trim().isEmpty()) {
            return Result.fail("账号不能为空");
        }
        if (user.getUserPwd() == null || user.getUserPwd().trim().isEmpty()) {
            return Result.fail("密码不能为空");
        }
        // 替换List.of 兼容低版本JDK
        String role = user.getUserRole();
        if (role == null || !("普通用户".equals(role) || "校园管理员".equals(role) || "超级管理员".equals(role))) {
            return Result.fail("角色仅支持：普通用户、校园管理员、超级管理员");
        }
        return userService.addAdminUser(user);
    }

    // 修改用户角色
//    @PutMapping("/admin/updateRole")
//    public Result<String> updateUserRole(@RequestParam Integer userId, @RequestParam String userRole, HttpSession session) {
//        if (!SessionAuthUtil.isLogin(session)) {
//            return Result.fail(50001, "请先登录系统");
//        }
//        if (!SessionAuthUtil.isAnyAdmin(session)) {
//            return Result.fail(50002, "无管理员操作权限");
//        }
//        // 替换List.of
//        if (userId == null || userRole == null || !("普通用户".equals(userRole) || "校园管理员".equals(userRole) || "超级管理员".equals(userRole))) {
//            return Result.fail("参数非法，角色仅支持：普通用户、校园管理员、超级管理员");
//        }
//        User updateUser = new User();
//        updateUser.setUserId(userId);
//        updateUser.setUserRole(userRole);
//        // 删除多余重复的 userService.updateById(updateUser);
//        Result<String> updateRes = userService.updateUser(updateUser);
//        return updateRes;
//    }

    // 启用/禁用账号
    @PutMapping("/admin/updateStatus")
    public Result<String> updateUserStatus(@RequestParam Integer userId, @RequestParam String userStatus, HttpSession session) {
        if (!SessionAuthUtil.isLogin(session)) {
            return Result.fail(50001, "请先登录系统");
        }
        if (!SessionAuthUtil.isAnyAdmin(session)) {
            return Result.fail(50002, "无管理员操作权限");
        }
        // 替换List.of
        if (userId == null || !("正常".equals(userStatus) || "禁用".equals(userStatus))) {
            return Result.fail("参数非法，状态仅支持：正常、禁用");
        }
        User updateUser = new User();
        updateUser.setUserId(userId);
        updateUser.setUserStatus(userStatus);
        // 修正调用统一封装方法updateUser
        Result<String> updateRes = userService.updateUser(updateUser);
        return updateRes;
    }

}
