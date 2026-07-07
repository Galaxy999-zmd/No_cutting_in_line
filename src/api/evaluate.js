import request from "@/utils/request";
// 提交评价
export const addEvaluate = (data) => request.post("/evaluate/add", data);
// 获取我的评价
export const getMyEvaluate = () => request.get("/evaluate/my");
