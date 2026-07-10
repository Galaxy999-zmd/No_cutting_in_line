import request from "@/utils/request";

export default {
  // 根据id查询预约详情 POST /reservation/getById
  getResById(reservation) {
    return request({
      url: "/reservation/getById",
      method: "post",
      data: reservation,
    });
  },

  // 新增预约 POST /reservation/add
  addRes(reservation) {
    return request({
      url: "/reservation/add",
      method: "post",
      data: reservation,
    });
  },

  // 修改预约 POST /reservation/update
  updateRes(reservation) {
    return request({
      url: "/reservation/update",
      method: "post",
      data: reservation,
    });
  },

  // 删除预约 POST /reservation/delete
  deleteRes(reservation) {
    return request({
      url: "/reservation/delete",
      method: "post",
      data: reservation,
    });
  },

  // 管理员审核预约 POST /reservation/audit
  auditRes(req) {
    return request({
      url: "/reservation/audit",
      method: "post",
      data: req,
    });
  },
};
