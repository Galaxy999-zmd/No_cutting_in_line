import request from "@/utils/request";

// 登录 传 user_account / user_name / user_pwd / user_role
export const login = (data) => request.post("/user/login", data);
// 获取当前登录用户信息
export const getUserInfo = () => request.get("/user/info");
// 修改个人信息（姓名、手机号）
export const updateUserInfo = (data) => request.put("/user/update", data);
// 修改密码
export const updatePwd = (data) => request.put("/user/password", data);
