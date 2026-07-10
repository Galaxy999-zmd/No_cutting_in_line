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
        <!-- 后端登录接口不再接收姓名字段，移除对应表单项 -->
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
// 修正导入方式：改用整体对象导入，适配默认导出格式，消除导出找不到警告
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
          // 按后端接口规范传参，无需前端传递role、name
          const res = await userApi.login({
            account: this.loginForm.account,
            pwd: this.loginForm.pwd,
          });
          // Session Cookie自动鉴权，删除本地token缓存逻辑，仅Vuex缓存角色做前端菜单控制
          this.$store.commit("setRole", res.data.userRole);
          this.$message.success(res.msg || "登录成功");
          const role = res.data.userRole;
          // 适配后端角色枚举做路由跳转
          if (role === "普通用户") this.$router.push("/user/home");
          else this.$router.push("/admin/serviceManage");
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
