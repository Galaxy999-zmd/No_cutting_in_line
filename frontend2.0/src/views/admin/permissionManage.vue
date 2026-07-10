<template>
  <el-card>
    <h3>账号启用/禁用管理</h3>
    <el-table
      :data="userList"
      border
      style="margin: 18px 0"
      v-loading="tableLoading"
    >
      <el-table-column prop="userName" label="用户名" />
      <el-table-column prop="userAccount" label="账号" />
      <el-table-column label="当前角色">
        <template #default="scope">
          <el-tag
            :type="scope.row.userRole === '普通用户' ? 'info' : 'primary'"
          >
            {{ scope.row.userRole }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="账号状态">
        <template #default="scope">
          <el-tag
            :type="scope.row.userStatus === '正常' ? 'success' : 'danger'"
          >
            {{ scope.row.userStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="scope">
          <el-button
            size="mini"
            type="warning"
            @click="toggleStatus(scope.row)"
          >
            {{ scope.row.userStatus === "正常" ? "禁用账号" : "启用账号" }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script>
import userApi from "@/api/user";
export default {
  name: "PermissionManage",
  data() {
    return {
      tableLoading: false,
      userList: [],
    };
  },
  async mounted() {
    await this.fetchList();
  },
  methods: {
    async fetchList() {
      this.tableLoading = true;
      const res = await userApi.getAllUser();
      this.userList = res.data || [];
      this.tableLoading = false;
    },
    async toggleStatus(row) {
      const newStatus = row.userStatus === "正常" ? "禁用" : "正常";
      this.$confirm(`确认将用户「${row.userName}」状态改为${newStatus}？`).then(
        async () => {
          await userApi.updateUserStatus(row.userId, newStatus);
          this.$message.success("账号状态修改成功");
          await this.fetchList();
        }
      );
    },
  },
};
</script>
