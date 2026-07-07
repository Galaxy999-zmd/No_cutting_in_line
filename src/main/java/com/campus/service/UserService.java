package com.campus.service;
import com.campus.entity.User;
import com.campus.util.Result;

public interface UserService {
    Result<User> login(String account, String pwd);
    Result<String> register(User user);
}
