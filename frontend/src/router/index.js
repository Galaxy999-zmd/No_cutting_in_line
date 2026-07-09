import Vue from "vue";
import VueRouter from "vue-router";
Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    redirect: "/login",
  },
  {
    path: "/login",
    name: "LoginPage",
    component: () => import("@/views/LoginPage.vue"),
  },
  // 学生端路由
  {
    path: "/user",
    component: () => import("@/views/user/UserLayout.vue"),
    meta: { roles: ["student"] },
    children: [
      {
        path: "home",
        name: "UserHome",
        component: () => import("@/views/user/home.vue"),
      },
      {
        path: "service",
        name: "ServiceList",
        component: () => import("@/views/user/service.vue"),
      },
      {
        path: "serviceDetail/:id",
        name: "ServiceDetail",
        component: () => import("@/views/user/serviceDetail.vue"),
      },
      {
        path: "myReserve",
        name: "MyReserve",
        component: () => import("@/views/user/myReserve.vue"),
      },
      {
        path: "notice",
        name: "NoticeList",
        component: () => import("@/views/user/notice.vue"),
      },
      {
        path: "profile",
        name: "UserProfile",
        component: () => import("@/views/user/profile.vue"),
      },
      {
        path: "comment",
        name: "CommentPage",
        component: () => import("@/views/user/comment.vue"),
      },
      // 新增访客入校路由，和卡片跳转地址一致
      {
        path: "visitorApply",
        name: "VisitorApply",
        component: () => import("@/views/user/visitorApply.vue"),
      },
    ],
  },
  // 普通管理员路由
  {
    path: "/admin",
    component: () => import("@/views/admin/AdminLayout.vue"),
    meta: { role: "admin" },
    children: [
      {
        path: "serviceManage",
        component: () => import("@/views/admin/serviceManage.vue"),
      },
      {
        path: "reserveAudit",
        component: () => import("@/views/admin/reserveAudit.vue"),
      },
      {
        path: "orderManage",
        component: () => import("@/views/admin/orderManage.vue"),
      },
      {
        path: "commentManage",
        component: () => import("@/views/admin/commentManage.vue"),
      },
      {
        path: "dataReport",
        component: () => import("@/views/admin/dataReport.vue"),
      },
      // 并入的3个运维页面
      {
        path: "userImport",
        component: () => import("@/views/admin/userImport.vue"),
      },
      {
        path: "resetPwd",
        component: () => import("@/views/admin/resetPwd.vue"),
      },
      {
        path: "permissionManage",
        component: () => import("@/views/admin/permissionManage.vue"),
      },
    ],
  },
];

const router = new VueRouter({
  mode: "history",
  base: process.env.BASE_URL,
  routes,
});
router.beforeEach((to, from, next) => {
  const token = sessionStorage.getItem("token");
  // 未登录强制跳转登录页
  if (!token && to.path !== "/login") return next("/login");
  // 登录页已登录直接跳首页
  if (token && to.path === "/login") {
    const userInfo = JSON.parse(sessionStorage.getItem("userInfo"));
    return userInfo.role === "student"
      ? next("/user/home")
      : next("/admin/serviceManage");
  }
  // 管理员路由权限校验
  if (to.path.startsWith("/admin")) {
    const userInfo = JSON.parse(sessionStorage.getItem("userInfo"));
    if (userInfo.role !== "admin") return next("/login");
  }
  // 学生路由权限校验
  if (to.path.startsWith("/user")) {
    const userInfo = JSON.parse(sessionStorage.getItem("userInfo"));
    if (userInfo.role !== "student") return next("/login");
  }
  next();
});

export default router;
