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
            :key="item.user_account"
            :label="`${item.user_name}（账号：${item.user_account}）`"
            :value="item.user_account"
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
import { resetPwdReq, getUserListReq } from "@/api/user";
export default {
  name: "ResetPwd",
  data() {
    return { submitLoading: false, selectAccount: "", userList: [] };
  },
  async mounted() {
    const res = await getUserListReq();
    this.userList = res.data;
  },
  methods: {
    async resetPwd() {
      if (!this.selectAccount) return this.$message.warning("请先挑选账号");
      this.$confirm("重置后密码统一变为123456，用户需要自行修改，确认？").then(
        async () => {
          this.submitLoading = true;
          const res = await resetPwdReq(this.selectAccount);
          this.$message.success(
            res.msg ?? `账号${this.selectAccount}密码重置完毕`
          );
          this.selectAccount = "";
          this.submitLoading = false;
        }
      );
    },
  },
};
</script>
