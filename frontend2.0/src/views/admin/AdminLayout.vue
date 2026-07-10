<template>
  <el-container style="height: 100vh">
    <el-aside width="230px" style="background: #112038">
      <div class="sidebar-title">系统管理员后台面板</div>
      <el-menu
        default-active="$route.path"
        router
        background-color="#112038"
        text-color="#dddddd"
        active-text-color="#409EFF"
      >
        <!-- 原有管理员业务菜单 -->
        <el-menu-item index="/admin/serviceManage">
          <i class="el-icon-s-tools"></i>
          <span>服务内容管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/reserveAudit">
          <i class="el-icon-s-check"></i>
          <span>预约订单审核</span>
        </el-menu-item>
        <el-menu-item index="/admin/orderManage">
          <i class="el-icon-s-order"></i>
          <span>全部预约记录</span>
        </el-menu-item>
        <el-menu-item index="/admin/commentManage">
          <i class="el-icon-chat-dot-round"></i>
          <span>用户评价管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/dataReport">
          <i class="el-icon-data-line"></i>
          <span>预约数据报表</span>
        </el-menu-item>
        <!-- 原先超级管理员并入的3项运维菜单 -->
        <el-menu-item index="/admin/userImport">
          <i class="el-icon-upload2"></i>
          <span>账号批量导入</span>
        </el-menu-item>
        <el-menu-item index="/admin/resetPwd">
          <i class="el-icon-key"></i>
          <span>用户密码重置</span>
        </el-menu-item>
        <el-menu-item index="/admin/permissionManage">
          <i class="el-icon-setting"></i>
          <span>账号启用/禁用</span>
        </el-menu-item>
        <!-- 退出登录，改用点击事件而非直接路由跳转 -->
        <el-menu-item @click="handleLogout">
          <i class="el-icon-back"></i>
          <span>退出登录</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-main style="background: #f3f6fa">
      <router-view />
    </el-main>
  </el-container>
</template>

<script>
import userApi from "@/api/user";
export default {
  name: "AdminLayout",
  methods: {
    async handleLogout() {
      await userApi.logout();
      this.$message.success("退出成功");
      this.$router.push("/login");
    },
  },
};
</script>

<style scoped>
.sidebar-title {
  height: 62px;
  line-height: 62px;
  text-align: center;
  color: #ffffff;
  font-size: 17px;
  font-weight: bold;
  border-bottom: 1px solid #283852;
}
</style>
