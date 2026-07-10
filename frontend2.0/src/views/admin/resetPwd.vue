<template>
  <el-card>
    <h3>用户密码一键重置</h3>
    <el-form label-width="110px" style="margin-top: 16px">
      <el-form-item label="挑选目标账号">
        <el-select
          v-model="selectAccount"
          placeholder="选择要重置密码的账号"
          style="width: 360px"
        >
          <el-option
            v-for="item in userList"
            :key="item.userAccount"
            :label="`${item.userName}（账号：${item.userAccount}）`"
            :value="item.userAccount"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="warning" @click="resetPwd" :loading="submitLoading"
          >重置密码（默认：123456）</el-button
        >
      </el-form-item>
    </el-form>
  </el-card>
</template>
<script>
import userApi from "@/api/user";
export default {
  name: "ResetPwd",
  data() {
    return { submitLoading: false, selectAccount: "", userList: [] };
  },
  async mounted() {
    await this.loadUserList();
  },
  methods: {
    async loadUserList() {
      const res = await userApi.getAllUser();
      this.userList = res.data || [];
    },
    async resetPwd() {
      if (!this.selectAccount) return this.$message.warning("请先挑选账号");
      this.$confirm("重置后密码统一变为123456，用户需要自行修改，确认？").then(
        async () => {
          this.submitLoading = true;
          // 后端重置密码接口，传入账号，默认新密码123456
          await userApi.updatePwd({
            userAccount: this.selectAccount,
            newPwd: "123456",
          });
          this.$message.success(`账号${this.selectAccount}密码重置完毕`);
          this.selectAccount = "";
          this.submitLoading = false;
          // 刷新账号列表
          await this.loadUserList();
        }
      );
    },
  },
};
</script>
