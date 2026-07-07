import request from "@/utils/request";
// 获取当前用户通知
export const getNoticeList = () => request.get("/notice/list");
// 标记通知已读
export const readNotice = (noticeId) => request.put(`/notice/read/${noticeId}`);
