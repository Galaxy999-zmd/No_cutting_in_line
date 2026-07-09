<template>
  <el-card>
    <h3 style="margin-bottom: 18px">用户评价内容管理</h3>
    <el-table :data="commentList" border v-loading="tableLoading">
      <el-table-column prop="user_name" label="评价用户" />
      <el-table-column prop="service_name" label="对应预约服务" />
      <el-table-column prop="eva_score" label="星级评分">
        <template #default="scope">
          <el-rate disabled v-model="scope.row.eva_score" />
        </template>
      </el-table-column>
      <el-table-column
        prop="eva_content"
        label="评价正文"
        show-overflow-tooltip
      />
      <el-table-column label="发布时间" prop="create_time" />
    </el-table>
  </el-card>
</template>
<script>
import { getCommentReq } from "@/api/comment";
export default {
  name: "CommentManage",
  data() {
    return {
      tableLoading: false,
      commentList: [],
    };
  },
  async mounted() {
    this.tableLoading = true;
    const res = await getCommentReq();
    this.commentList = res.data;
    this.tableLoading = false;
  },
};
</script>
