import axios from "axios";
import ElementUI from "element-ui";

const service = axios.create({
  baseURL: "/api",
  timeout: 10000,
  withCredentials: true, // 关键：携带Session Cookie，后端鉴权依赖
});

// 请求拦截器
service.interceptors.request.use(
  (config) => {
    return config;
  },
  (err) => {
    return Promise.reject(err);
  }
);

// 响应拦截器
service.interceptors.response.use(
  (res) => {
    const data = res.data;
    // 业务失败弹窗提示
    if (data.code !== 200) {
      ElementUI.Message.error(data.msg || "操作失败");
      return Promise.reject(data);
    }
    return data;
  },
  (err) => {
    ElementUI.Message.error("网络请求失败，请检查后端服务");
    return Promise.reject(err);
  }
);

export default service;
