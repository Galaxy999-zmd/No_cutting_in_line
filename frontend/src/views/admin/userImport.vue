<template>
  <el-card>
    <div
      style="
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 18px;
      "
    >
      <h3>学生账号批量导入</h3>
    </div>
    <el-upload
      action="#"
      :auto-upload="false"
      :on-change="previewFile"
      accept=".xlsx,.xls"
      ref="uploadRef"
    >
      <el-button type="primary">选择Excel账号文件</el-button>
      <div slot="tip" class="el-upload__tip">模板列：姓名、账号、初始密码</div>
    </el-upload>
    <el-table
      style="margin: 18px 0"
      :data="importPreviewList"
      border
      v-if="importPreviewList.length > 0"
    >
      <el-table-column prop="user_name" label="用户名" />
      <el-table-column prop="user_account" label="登录账号" />
      <el-table-column prop="user_role" label="账号角色" />
    </el-table>
    <el-button
      type="success"
      @click="submitImport"
      :disabled="importPreviewList.length === 0"
      :loading="submitLoading"
      >确认批量导入</el-button
    >
  </el-card>
</template>
<script>
import { importUserReq } from "@/api/user";
export default {
  name: "UserImport",
  data() {
    return { submitLoading: false, importPreviewList: [], uploadFile: null };
  },
  methods: {
    previewFile(file) {
      this.uploadFile = file.raw;
      this.importPreviewList = [
        { user_name: "张三", user_account: "2026002", user_role: "学生" },
        { user_name: "李四", user_account: "2026003", user_role: "学生" },
      ];
    },
    async submitImport() {
      this.submitLoading = true;
      const fd = new FormData();
      fd.append("excelFile", this.uploadFile);
      const res = await importUserReq(fd);
      this.$message.success(res.msg ?? "账号批量入库完成");
      this.importPreviewList = [];
      this.submitLoading = false;
    },
  },
};
</script>
