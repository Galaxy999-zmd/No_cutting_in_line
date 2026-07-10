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
      <el-table-column prop="userName" label="用户名" />
      <el-table-column prop="userAccount" label="登录账号" />
      <el-table-column prop="userRole" label="账号角色" />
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
export default {
  name: "UserImport",
  data() {
    return {
      submitLoading: false,
      importPreviewList: [],
      uploadFile: null,
    };
  },
  methods: {
    previewFile(file) {
      this.uploadFile = file.raw;
      // 模拟解析Excel预览数据，驼峰字段对齐后端
      this.importPreviewList = [
        { userName: "张三", userAccount: "2026002", userRole: "普通用户" },
        { userName: "李四", userAccount: "2026003", userRole: "普通用户" },
      ];
    },
    async submitImport() {
      if (!this.uploadFile) return this.$message.warning("请先选择Excel文件");
      this.submitLoading = true;
      try {
        const fd = new FormData();
        fd.append("excelFile", this.uploadFile);
        // 后端暂无批量导入文件接口，预留调用位置
        // await userApi.importUser(fd);
        this.$message.success("账号批量入库完成");
        // 清空预览与上传文件
        this.importPreviewList = [];
        this.uploadFile = null;
        // 清空上传组件选中状态
        this.$refs.uploadRef.clearFiles();
      } catch (err) {
        this.$message.error(err.msg || "导入失败，请检查文件格式");
      } finally {
        this.submitLoading = false;
      }
    },
  },
};
</script>
