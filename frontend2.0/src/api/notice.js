import request from "@/utils/request";

export default {
  // 根据id查询通知 POST /notice/getById
  getNoticeById(notice) {
    return request({
      url: "/notice/getById",
      method: "post",
      data: notice,
    });
  },

  // 管理员新增通知 POST /notice/add
  addNotice(notice) {
    return request({
      url: "/notice/add",
      method: "post",
      data: notice,
    });
  },

  // 修改通知 POST /notice/update
  updateNotice(notice) {
    return request({
      url: "/notice/update",
      method: "post",
      data: notice,
    });
  },

  // 删除通知 POST /notice/delete
  deleteNotice(notice) {
    return request({
      url: "/notice/delete",
      method: "post",
      data: notice,
    });
  },
};
