package com.campus.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Integer userId;
    private String userAccount;
    private String userPwd;
    private String userName;
    private String userRole;
    private String userPhone;
    private String userStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
