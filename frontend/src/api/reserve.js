import request from "@/utils/request";
//待审核访客预约
export const getAuditListReq = () => request.get("/reserve/auditList");
//审核通过
export const passAuditReq = (resId) => request.post("/reserve/pass", { resId });
//审核驳回
export const rejectAuditReq = (resId) =>
  request.post("/reserve/reject", { resId });
//全部订单
export const getAllOrderReq = () => request.get("/reserve/allOrder");
