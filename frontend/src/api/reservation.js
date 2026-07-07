import request from "@/utils/request";
// 提交普通校内预约
export const addReserve = (data) => request.post("/reservation/add", data);
// 提交访客入校预约
export const addVisitorReserve = (data) =>
  request.post("/reservation/visitor", data);
// 我的全部预约订单
export const getMyReserve = () => request.get("/reservation/my");
// 取消预约
export const cancelReserve = (resId) =>
  request.put(`/reservation/cancel/${resId}`);
