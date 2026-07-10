import request from "@/utils/request";

export default {
  // 根据id查询评价 POST /evaluate/getById
  getEvaById(evaluate) {
    return request({
      url: "/evaluate/getById",
      method: "post",
      data: evaluate,
    });
  },

  // 新增评价 POST /evaluate/add
  addEva(evaluate) {
    return request({
      url: "/evaluate/add",
      method: "post",
      data: evaluate,
    });
  },

  // 修改评价 POST /evaluate/update
  updateEva(evaluate) {
    return request({
      url: "/evaluate/update",
      method: "post",
      data: evaluate,
    });
  },

  // 删除评价 POST /evaluate/delete
  deleteEva(evaluate) {
    return request({
      url: "/evaluate/delete",
      method: "post",
      data: evaluate,
    });
  },
};
