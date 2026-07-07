import axios from "axios";
import ElementUI from "element-ui";
import { Loading } from "element-ui";

let loadingInstance = null;

const service = axios.create({
  baseURL: "http://localhost:8080/api",
  timeout: 12000,
});

// 请求拦截
service.interceptors.request.use(
  (config) => {
    loadingInstance = Loading.service({
      lock: true,
      text: "数据加载中...",
      background: "rgba(0,0,0,0.1)",
    });
    const token = sessionStorage.getItem("token");
    if (token) config.headers.token = token;
    return config;
  },
  (err) => {
    loadingInstance?.close();
    return Promise.reject(err);
  }
);

// 响应拦截
service.interceptors.response.use(
  (res) => {
    loadingInstance?.close();
    const data = res.data;
    if (data.code !== 200) {
      ElementUI.Message.error(data.msg || "操作失败");
      // token过期跳转登录
      if (data.code === 401) {
        sessionStorage.clear();
        location.href = "/login";
      }
      return Promise.reject(data);
    }
    return data;
  },
  (err) => {
    loadingInstance?.close();
    ElementUI.Message.error("服务器连接失败");
    return Promise.reject(err);
  }
);

export default service;
