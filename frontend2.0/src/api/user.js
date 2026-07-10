import request from "@/utils/request";

export default {
  // 登录 POST /user/login
  login(params) {
    return request({
      url: "/user/login",
      method: "post",
      data: params,
    });
  },

  // 管理员新增账号 POST /user/admin/add
  addUser(user) {
    return request({
      url: "/user/admin/add",
      method: "post",
      data: user,
    });
  },

  // 退出登录 POST /user/logout
  logout() {
    return request({
      url: "/user/logout",
      method: "post",
    });
  },

  // 修改个人信息 PUT /user/updateInfo
  updateInfo(params) {
    return request({
      url: "/user/updateInfo",
      method: "put",
      data: params,
    });
  },

  // 修改密码 PUT /user/updatePwd
  updatePwd(params) {
    return request({
      url: "/user/updatePwd",
      method: "put",
      data: params,
    });
  },

  // 管理员查询全部用户 GET /user/super/user/list
  getAllUser() {
    return request({
      url: "/user/super/user/list",
      method: "get",
    });
  },

  // 启用/禁用账号 PUT /user/admin/updateStatus
  updateUserStatus(userId, userStatus) {
    return request({
      url: "/user/admin/updateStatus",
      method: "put",
      params: { userId, userStatus },
    });
  },
};
