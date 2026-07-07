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
    meta: { roles: ["admin"] },
    children: [
      {
        path: "serviceManage",
        component: () => import("@/views/admin/serviceManage.vue"),
      },
      {
        path: "orderManage",
        component: () => import("@/views/admin/orderManage.vue"),
      },
      {
        path: "reserveAudit",
        component: () => import("@/views/admin/reserveAudit.vue"),
      },
      {
        path: "commentManage",
        component: () => import("@/views/admin/commentManage.vue"),
      },
      {
        path: "dataReport",
        component: () => import("@/views/admin/dataReport.vue"),
      },
    ],
  },
  // 超级管理员路由
  {
    path: "/super",
    component: () => import("@/views/superAdmin/SuperLayout.vue"),
    meta: { roles: ["superAdmin"] },
    children: [
      {
        path: "userImport",
        component: () => import("@/views/superAdmin/userImport.vue"),
      },
      {
        path: "resetPwd",
        component: () => import("@/views/superAdmin/resetPwd.vue"),
      },
      {
        path: "permission",
        component: () => import("@/views/superAdmin/permissionManage.vue"),
      },
    ],
  },
];

const router = new VueRouter({
  mode: "history",
  base: process.env.BASE_URL,
  routes,
});

// 全局权限守卫
router.beforeEach((to, from, next) => {
  const token = sessionStorage.getItem("token");
  const userInfo = JSON.parse(sessionStorage.getItem("userInfo") || "{}");
  const userRole = userInfo.role;

  // 未登录跳转登录
  if (!token && to.path !== "/login") return next("/login");
  // 登录页已登录直接跳对应首页
  if (token && to.path === "/login") {
    if (userRole === "student") return next("/user/home");
    if (userRole === "admin") return next("/admin/serviceManage");
    if (userRole === "superAdmin") return next("/super/userImport");
  }
  // 校验角色是否允许访问当前页面
  if (to.meta?.roles && !to.meta.roles.includes(userRole)) {
    Vue.prototype.$message.error("无访问权限");
    if (userRole === "student") return next("/user/home");
    if (userRole === "admin") return next("/admin/serviceManage");
    if (userRole === "superAdmin") return next("/super/userImport");
  }
  next();
});

export default router;
