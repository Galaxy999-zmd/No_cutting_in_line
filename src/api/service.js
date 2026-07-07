import request from "@/utils/request";
// 获取全部上架服务
export const getServiceList = () => request.get("/service/list");
// 服务详情
export const getServiceDetail = (serviceId) =>
  request.get(`/service/${serviceId}`);
