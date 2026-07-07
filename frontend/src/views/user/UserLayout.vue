<template>
  <el-container style="height: 100vh">
    <el-aside width="200px" style="background: #001529">
      <el-menu
        router
        background-color="#001529"
        text-color="#fff"
        active-text-color="#409EFF"
      >
        <el-menu-item index="/user/home">首页</el-menu-item>
        <el-menu-item index="/user/service">服务预约</el-menu-item>
        <el-menu-item index="/user/myReserve">我的预约</el-menu-item>
        <el-menu-item index="/user/notice">通知公告</el-menu-item>
        <el-menu-item index="/user/comment">评价反馈</el-menu-item>
        <el-menu-item index="/user/profile">个人中心</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header
        style="
          display: flex;
          justify-content: flex-end;
          align-items: center;
          padding-right: 40px;
          border-bottom: 1px solid #eee;
        "
      >
        <el-dropdown>
          <span style="font-size: 16px">{{ userInfo.name }}</span>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </el-header>
      <el-main style="background: #f5f7fa; padding: 20px">
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>
<script>
export default {
  name: "UserLayout",
  computed: {
    userInfo() {
      return JSON.parse(sessionStorage.getItem("userInfo") || "{}");
    },
  },
  methods: {
    logout() {
      sessionStorage.clear();
      this.$router.push("/login");
      this.$message.success("已退出登录");
    },
  },
};
</script>
