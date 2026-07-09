import request from "@/utils/request";
//获取服务列表（两个别名兼容不同页面导入命名）
export const getServiceReq = () => request.get("/service/list");
export const getServiceList = () => request.get("/service/list");
//新增服务
export const addServiceReq = (data) => request.post("/service/add", data);
//编辑服务
export const editServiceReq = (data) => request.put("/service/edit", data);
//切换上下架
export const switchStatusReq = (id, status) =>
  request.put("/service/status", { id, status });
