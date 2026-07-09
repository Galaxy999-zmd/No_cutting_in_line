package com.campus.controller;
import com.campus.entity.User;
import com.campus.service.UserService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    // 新增 HttpServletRequest 参数
    @PostMapping("/login")
    public Result<User> login(@RequestBody Map<String,String> params, HttpServletRequest request){
        // 手动获取参数，适配底层Service接口
        String account = params.get("account");
        String pwd = params.get("pwd");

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

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user){
        return userService.register(user);
    }
}
