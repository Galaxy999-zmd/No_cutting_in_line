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
        <el-form-item label="姓名" prop="name">
          <el-input
            v-model="loginForm.name"
            placeholder="请输入真实姓名"
          ></el-input>
        </el-form-item>
        <el-form-item label="账号" prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="学号/管理账号"
          ></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="loginForm.password"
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
import { loginReq } from "@/api/user";
export default {
  name: "LoginPage",
  data() {
    return {
      loginLoading: false,
      roleType: "student",
      loginForm: {
        name: "",
        username: "",
        password: "",
      },
      loginRules: {
        name: [{ required: true, message: "姓名不能为空", trigger: "blur" }],
        username: [
          { required: true, message: "账号不能为空", trigger: "blur" },
        ],
        password: [
          { required: true, message: "密码不能为空", trigger: "blur" },
        ],
      },
    };
  },
  methods: {
    async handleLogin() {
      this.$refs.loginFormRef.validate(async (valid) => {
        if (!valid) return;
        this.loginLoading = true;
        try {
          const res = await loginReq({
            ...this.loginForm,
            role: this.roleType,
          });
          sessionStorage.setItem("token", res.data.token);
          sessionStorage.setItem("userInfo", JSON.stringify(res.data.userInfo));
          // 读取后端返回的提示文案
          this.$message.success(res.msg || "登录成功");
          const role = res.data.userInfo.role;
          if (role === "student") this.$router.push("/user/home");
          if (role === "admin") this.$router.push("/admin/serviceManage");
        } finally {
          this.loginLoading = false;
        }
      });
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
