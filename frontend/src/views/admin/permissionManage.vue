<template>
  <el-card>
    <h3>用户角色权限修改</h3>
    <el-table
      :data="userList"
      border
      style="margin: 18px 0"
      v-loading="tableLoading"
    >
      <el-table-column prop="user_name" label="用户名" />
      <el-table-column prop="user_account" label="账号" />
      <el-table-column label="当前角色">
        <template #default="scope">
          <el-tag :type="scope.row.user_role === '学生' ? 'info' : 'primary'">{{
            scope.row.user_role
          }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="scope">
          <el-button size="mini" type="primary" @click="switchRole(scope.row)"
            >切换角色权限</el-button
          >
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script>
import { getUserListReq, updateRoleReq } from "@/api/user";
export default {
  name: "PermissionManage",
  data() {
    return { tableLoading: false, userList: [] };
  },
  async mounted() {
    await this.fetchList();
  },
  methods: {
    async fetchList() {
      this.tableLoading = true;
      const res = await getUserListReq();
      this.userList = res.data;
      this.tableLoading = false;
    },
    async switchRole(row) {
      const targetRole = row.user_role === "学生" ? "管理员" : "学生";
      this.$confirm(`将「${row.user_name}」角色互换，确认？`).then(async () => {
        const res = await updateRoleReq(row.user_account, targetRole);
        this.$message.success(res.msg ?? "角色权限更新成功");
        await this.fetchList();
      });
    },
  },
};
</script>
