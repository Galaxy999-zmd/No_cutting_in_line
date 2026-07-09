import axios from "axios";
import ElementUI from "element-ui";

const service = axios.create({
  baseURL: "http://localhost:8080/api",
  timeout: 8000,
});

// 请求拦截：自动携带token
service.interceptors.request.use((config) => {
  const token = sessionStorage.getItem("token");
  if (token) config.headers.Authorization = token;
  return config;
});

// 响应拦截 适配 {code,msg,data} 格式
service.interceptors.response.use(
  (response) => {
    const res = response.data;
    // 业务码200代表成功，直接返回data；非200弹窗报错
    if (res.code === 200) {
      return res;
    } else {
      ElementUI.Message.error(res.msg || "操作失败");
      return Promise.reject(res);
    }
  },
  (err) => {
    // 网络/500/404异常捕获
    ElementUI.Message.error(
      err.response?.data?.msg ?? "接口请求异常，请检查后端服务"
    );
    return Promise.reject(err);
  }
);

export default service;
