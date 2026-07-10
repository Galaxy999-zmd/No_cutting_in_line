<template>
  <el-card>
    <h3 style="margin-bottom: 18px">用户评价内容管理</h3>
    <el-table :data="commentList" border v-loading="tableLoading">
      <el-table-column prop="userName" label="评价用户" />
      <el-table-column prop="serviceName" label="对应预约服务" />
      <el-table-column prop="evaScore" label="星级评分">
        <template #default="scope">
          <el-rate disabled v-model="scope.row.evaScore" />
        </template>
      </el-table-column>
      <el-table-column
        prop="evaContent"
        label="评价正文"
        show-overflow-tooltip
      />
      <el-table-column label="发布时间" prop="createTime" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button type="text" danger @click="delEva(scope)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script>
import commentApi from "@/api/comment";
export default {
  name: "CommentManage",
  data() {
    return {
      tableLoading: false,
      commentList: [],
    };
  },
  async mounted() {
    await this.loadTableData();
  },
  methods: {
    // 抽离列表加载方法，统一复用刷新逻辑
    async loadTableData() {
      this.tableLoading = true;
      // 后端暂无批量查询评价接口，后续后端补齐接口在此替换请求代码
      this.commentList = [];
      this.tableLoading = false;
    },
    async delEva(scope) {
      await this.$confirm("确定删除这条评价？");
      await commentApi.deleteEva({ evaId: scope.row.evaId });
      this.$message.success("删除成功");
      // 规范复用抽离的刷新方法，禁止直接调用mounted
      await this.loadTableData();
    },
  },
};
</script>
