<template>
  <div class="login-box">
    <el-card class="login-card">
      <h2 align="center">校园综合服务预约系统</h2>
      <el-radio-group
        v-model="roleType"
        style="
          margin-bottom: 24px;
          display: flex;
          justify-content: center;
          gap: 32px;
        "
      >
        <el-radio label="student">校内学生</el-radio>
        <el-radio label="admin">系统管理员</el-radio>
      </el-radio-group>
      <el-form
        ref="loginFormRef"
        :model="loginForm"
        :rules="loginRules"
        label-width="80px"
      >
        <el-form-item label="账号" prop="account">
          <el-input
            v-model="loginForm.account"
            placeholder="学号/管理账号"
          ></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="pwd">
          <el-input
            v-model="loginForm.pwd"
            show-password
            placeholder="输入登录密码"
          ></el-input>
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            style="width: 100%; height: 44px; font-size: 16px"
            @click="handleLogin"
            :loading="loginLoading"
            >登录系统</el-button
          >
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import userApi from "@/api/user";

export default {
  name: "LoginPage",
  data() {
    return {
      loginLoading: false,
      roleType: "student",
      loginForm: {
        account: "",
        pwd: "",
      },
      loginRules: {
        account: [{ required: true, message: "账号不能为空", trigger: "blur" }],
        pwd: [{ required: true, message: "密码不能为空", trigger: "blur" }],
      },
    };
  },
  methods: {
    async handleLogin() {
      this.$refs.loginFormRef.validate(async (valid) => {
        if (!valid) return;
        this.loginLoading = true;
        try {
          const res = await userApi.login({
            account: this.loginForm.account,
            pwd: this.loginForm.pwd,
          });

          // 🔥 修复：添加安全检查
          if (res.code === 200 && res.data) {
            // 1. 保存到 localStorage（持久化备份）
            localStorage.setItem("userRole", res.data.userRole || "");
            localStorage.setItem("userInfo", JSON.stringify(res.data));

            // 2. 保存到 Vuex（添加安全检查）
            if (this.$store && typeof this.$store.commit === "function") {
              this.$store.commit("setUserInfo", res.data);
            } else {
              console.warn("Vuex store 未初始化，使用 localStorage 存储");
            }

            this.$message.success(res.msg || "登录成功");

            // 3. 根据角色跳转（兼容多种角色格式）
            const role = res.data.userRole || "";
            this.redirectByRole(role);
          } else {
            this.$message.error(res.msg || "登录失败，请重试");
          }
        } catch (error) {
          console.error("登录错误:", error);
          this.$message.error(error.message || "登录失败，请检查网络连接");
        } finally {
          this.loginLoading = false;
        }
      });
    },
    // 🔥 新增：角色路由跳转方法
    redirectByRole(role) {
      // 定义角色路由映射（支持多种角色命名方式）
      const roleMap = {
        // 普通用户角色
        普通用户: "/user/home",
        student: "/user/home",
        STUDENT: "/user/home",
        // 管理员角色
        admin: "/admin/serviceManage",
        ADMIN: "/admin/serviceManage",
        系统管理员: "/admin/serviceManage",
      };

      const targetPath = roleMap[role] || "/user/home";
      this.$router.push(targetPath);

      console.log(`用户角色: ${role}, 跳转到: ${targetPath}`);
    },
  },
};
</script>

<style scoped>
.login-box {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #d0e8ff, #e8e0ff);
  display: flex;
  justify-content: center;
  align-items: center;
}
.login-card {
  width: 460px;
  padding: 20px;
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.87);
}
</style>
