package com.campus.controller;
import com.campus.entity.User;
import com.campus.service.UserService;
import com.campus.util.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody Map<String,String> params){
        String account = params.get("account");
        String pwd = params.get("pwd");
        return userService.login(account,pwd);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user){
        return userService.register(user);
    }
}
