<template>
  <el-card>
    <h3 style="margin-bottom: 18px">访客入校预约审核面板</h3>
    <el-table :data="auditList" border v-loading="tableLoading">
      <el-table-column prop="user_name" label="预约学生" />
      <el-table-column prop="res_date" label="预约入校日期" />
      <el-table-column prop="visitor_type" label="访客类别" />
      <el-table-column
        prop="visitor_reason"
        label="来访事由"
        show-overflow-tooltip
      />
      <el-table-column label="审核状态">
        <el-tag type="warning">待审核</el-tag>
      </el-table-column>
      <el-table-column label="审核操作">
        <template #default="scope">
          <el-button size="mini" type="success" @click="passAudit(scope.row)"
            >通过</el-button
          >
          <el-button size="mini" type="danger" @click="rejectAudit(scope.row)"
            >驳回</el-button
          >
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script>
import { getAuditListReq, passAuditReq, rejectAuditReq } from "@/api/reserve";
export default {
  name: "ReserveAudit",
  data() {
    return { tableLoading: false, auditList: [] };
  },
  async mounted() {
    await this.fetchData();
  },
  methods: {
    async fetchData() {
      this.tableLoading = true;
      const res = await getAuditListReq();
      this.auditList = res.data;
      this.tableLoading = false;
    },
    async passAudit(row) {
      this.$confirm("确认批准本次访客入校申请？").then(async () => {
        const res = await passAuditReq(row.res_id);
        this.$message.success(res.msg ?? "审核通过，预约生效");
        await this.fetchData();
      });
    },
    async rejectAudit(row) {
      this.$confirm("确认驳回本次访客入校申请？").then(async () => {
        const res = await rejectAuditReq(row.res_id);
        this.$message.success(res.msg ?? "申请已驳回");
        await this.fetchData();
      });
    },
  },
};
</script>
