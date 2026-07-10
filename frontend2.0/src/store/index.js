import Vue from "vue";
import Vuex from "vuex";

Vue.use(Vuex);

export default new Vuex.Store({
  state: {
    userRole: "",
    userInfo: null, // 新增：存储完整用户信息
  },
  mutations: {
    // 原有的设置角色
    setRole(state, val) {
      state.userRole = val;
      localStorage.setItem("userRole", val); // 同时存到 localStorage
    },
    // 新增：设置用户信息（兼容 setUserInfo 调用）
    setUserInfo(state, userInfo) {
      state.userInfo = userInfo;
      if (userInfo && userInfo.userRole) {
        state.userRole = userInfo.userRole;
        localStorage.setItem("userRole", userInfo.userRole);
      }
      localStorage.setItem("userInfo", JSON.stringify(userInfo));
    },
  },
  getters: {
    getUserRole: (state) => state.userRole,
    getUserInfo: (state) => state.userInfo,
  },
});
