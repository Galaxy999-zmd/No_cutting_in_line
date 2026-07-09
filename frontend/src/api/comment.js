import request from "@/utils/request";
//评价列表
export const getCommentReq = () => request.get("/comment/list");
