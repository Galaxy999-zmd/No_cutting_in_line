<template>
  <div class="login-box">
    <el-card class="login-card">
      <h2 align="center">校园综合服务预约系统</h2>
      <el-radio-group
        v-model="roleType"
        style="margin-bottom: 24px; display: flex; justify-content: center"
      >
        <el-radio label="student">校内学生</el-radio>
        <el-radio label="admin">系统管理员</el-radio>
        <el-radio label="superAdmin">超级管理员</el-radio>
      </el-radio-group>
      <el-form
        ref="loginRef"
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
            >登录系统</el-button
          >
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>
<script>
import { login } from "@/api/user";
export default {
  name: "LoginPage",
  data() {
    return {
      roleType: "student",
      loginForm: { name: "", username: "", password: "" },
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
        try {
          // 传参匹配后端user表字段
          const res = await login({
            user_name: this.loginForm.name,
            user_account: this.loginForm.username,
            user_pwd: this.loginForm.password,
            user_role: this.roleType,
          });
          // 后端返回token + 用户信息
          sessionStorage.setItem("token", res.data.token);
          sessionStorage.setItem("userInfo", JSON.stringify(res.data));
          this.$message.success("登录成功");
          // 根据角色跳转
          if (res.data.user_role === "学生") this.$router.push("/user/home");
          if (res.data.user_role === "管理员")
            this.$router.push("/admin/serviceManage");
          if (res.data.user_role === "超级管理员")
            this.$router.push("/super/userImport");
        } catch (err) {
          this.$message.error(err.msg || "账号密码或身份不匹配，登录失败");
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
  background: #ffffffdd;
}
</style>
