import request from "@/utils/request";
//账号登录
export const loginReq = (data) => request.post("/user/login", data);
//密码重置（管理员运维）
export const resetPwdReq = (account) =>
  request.post("/user/resetPwd", { account });
//角色修改
export const updateRoleReq = (account, role) =>
  request.post("/user/updateRole", { account, role });
//Excel批量导入账号
export const importUserReq = (formData) =>
  request.post("/user/batchImport", formData);
//拉取账号列表（管理员运维）
export const getUserListReq = () => request.get("/user/list");

//学生个人资料相关接口（解决当前警告）
export const getUserInfo = () => request.get("/user/profile");
export const updateUserInfo = (data) => request.put("/user/profile/edit", data);
export const updatePwd = (data) => request.put("/user/password/update", data);
