package com.campus.util;

import com.campus.entity.User;
import javax.servlet.http.HttpSession;

public class SessionAuthUtil {

    // 存储登录用户的Session固定key
    private static final String LOGIN_USER_KEY = "loginUser";

    // 1. 判断用户是否登录
    public static boolean isLogin(HttpSession session) {
        if (session == null) {
            return false;
        }
        User loginUser = (User) session.getAttribute(LOGIN_USER_KEY);
        return loginUser != null;
    }

    // 2. 获取当前登录用户对象
    public static User getLoginUser(HttpSession session) {
        if (!isLogin(session)) {
            return null;
        }
        return (User) session.getAttribute(LOGIN_USER_KEY);
    }

    // 3. 判断是否是校园管理员（校园服务管理员）
    public static boolean isCampusAdmin(HttpSession session) {
        User user = getLoginUser(session);
        if (user == null) return false;
        return "校园管理员".equals(user.getUserRole());
    }

    // 4. 判断是否超级管理员
    public static boolean isSuperAdmin(HttpSession session) {
        User user = getLoginUser(session);
        if (user == null) return false;
        return "超级管理员".equals(user.getUserRole());
    }

    // 5. 判断任意管理员（校园管理员+超级管理员）
    public static boolean isAnyAdmin(HttpSession session) {
        return isCampusAdmin(session) || isSuperAdmin(session);
    }
}
