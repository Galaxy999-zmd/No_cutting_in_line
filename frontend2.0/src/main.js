import Vue from "vue";
import App from "./App.vue";
import router from "./router";
import store from "./store"; // 🔥 添加这一行 - 导入 store
import ElementUI from "element-ui";
import "element-ui/lib/theme-chalk/index.css";
import "./assets/global.css";
import request from "@/utils/request";
import * as echarts from "echarts";

Vue.use(ElementUI);
Vue.prototype.$http = request;
Vue.prototype.$echarts = echarts;

Vue.config.productionTip = false;

new Vue({
  router,
  store, // 🔥 添加这一行 - 注入 store
  render: (h) => h(App),
}).$mount("#app");
