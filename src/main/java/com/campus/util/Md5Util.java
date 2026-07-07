package com.campus.util;
import cn.hutool.crypto.digest.DigestUtil;

public class Md5Util {
    // 密码MD5加密
    public static String encrypt(String password) {
        return DigestUtil.md5Hex(password);
    }
}
