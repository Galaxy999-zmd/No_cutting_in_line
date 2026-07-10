import Vue from "vue";
import Vuex from "vuex";
Vue.use(Vuex);
export default new Vuex.Store({
  state: {
    // 删除token字段，Session由浏览器Cookie自动维护
    userRole: "",
  },
  mutations: {
    setRole(state, val) {
      state.userRole = val;
    },
  },
});
