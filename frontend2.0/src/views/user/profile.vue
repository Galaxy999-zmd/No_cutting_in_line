<template>
  <el-card style="max-width: 550px; margin: 0 auto; padding: 30px">
    <h2 style="text-align: center; margin-bottom: 20px">个人中心</h2>
    <el-form
      ref="profileRef"
      :model="userForm"
      :rules="profileRules"
      label-width="100"
    >
      <el-form-item label="姓名" prop="userName">
        <el-input v-model="userForm.userName"></el-input>
      </el-form-item>
      <el-form-item label="学号/账号" prop="userAccount">
        <el-input v-model="userForm.userAccount" disabled></el-input>
      </el-form-item>
      <el-form-item label="手机号" prop="userPhone">
        <el-input v-model="userForm.userPhone"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="save">保存信息</el-button>
        <el-button style="margin-left: 12px" @click="pwdDialog = true"
          >修改登录密码</el-button
        >
      </el-form-item>
    </el-form>
    <!-- 修改密码弹窗 -->
    <el-dialog title="修改密码" :visible.sync="pwdDialog" width="450px">
      <el-form
        ref="pwdRef"
        :model="pwdForm"
        :rules="pwdRules"
        label-width="100"
      >
        <el-form-item label="原密码" prop="oldPwd">
          <el-input v-model="pwdForm.oldPwd" show-password></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPwd">
          <el-input v-model="pwdForm.newPwd" show-password></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="pwdDialog = false">取消</el-button>
        <el-button type="primary" @click="updatePwd">确认修改</el-button>
      </div>
    </el-dialog>
  </el-card>
</template>

<script>
import userApi from "@/api/user";
export default {
  name: "UserProfile",
  data() {
    return {
      userForm: {},
      profileRules: {
        userName: [{ required: true, message: "姓名必填", trigger: "blur" }],
        userPhone: [{ required: true, message: "手机号必填", trigger: "blur" }],
      },
      pwdDialog: false,
      pwdForm: { oldPwd: "", newPwd: "" },
      pwdRules: {
        oldPwd: [{ required: true, message: "请输入原密码", trigger: "blur" }],
        newPwd: [
          { required: true, message: "请设置新密码", trigger: "blur" },
          { min: 6, message: "密码至少6位", trigger: "blur" },
        ],
      },
    };
  },
  mounted() {
    this.loadUserInfo();
  },
  methods: {
    async loadUserInfo() {
      // 查询全部用户，后端session自动限制只能查看本人信息
      const res = await userApi.getAllUser();
      if (res.data && res.data.length > 0) {
        this.userForm = res.data[0];
      }
    },
    save() {
      this.$refs.profileRef.validate(async (valid) => {
        if (!valid) return;
        // 传参格式适配后端updateInfo接口
        await userApi.updateInfo({
          userName: this.userForm.userName,
          userPhone: this.userForm.userPhone,
        });
        this.$message.success("个人信息已更新");
      });
    },
    updatePwd() {
      this.$refs.pwdRef.validate(async (valid) => {
        if (!valid) return;
        await userApi.updatePwd(this.pwdForm);
        this.$message.success("密码修改成功，请重新登录");
        // 调用退出登录清空session
        await userApi.logout();
        this.$router.push("/login");
      });
    },
  },
};
</script>
