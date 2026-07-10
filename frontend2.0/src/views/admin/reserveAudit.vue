<template>
  <el-card>
    <h3 style="margin-bottom: 18px">访客入校预约审核面板</h3>
    <el-table :data="auditList" border v-loading="tableLoading">
      <el-table-column prop="userName" label="预约学生" />
      <el-table-column prop="resDate" label="预约入校日期" />
      <el-table-column prop="visitorType" label="访客类别" />
      <el-table-column
        prop="visitorReason"
        label="来访事由"
        show-overflow-tooltip
      />
      <el-table-column label="审核状态">
        <template #default="scope">
          <el-tag :type="statusTagMap[scope.row.resStatus]">
            {{ scope.row.resStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审核操作">
        <template #default="scope">
          <el-button
            size="mini"
            type="success"
            @click="passAudit(scope.row)"
            v-if="scope.row.resStatus === '待审核'"
            >通过</el-button
          >
          <el-button
            size="mini"
            type="danger"
            @click="rejectAudit(scope.row)"
            v-if="scope.row.resStatus === '待审核'"
            >驳回</el-button
          >
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script>
import reserveApi from "@/api/reserve";
export default {
  name: "ReserveAudit",
  data() {
    return {
      tableLoading: false,
      auditList: [],
      statusTagMap: {
        待审核: "warning",
        预约成功: "success",
        预约失败: "danger",
        已完成: "info",
      },
    };
  },
  async mounted() {
    await this.fetchData();
  },
  methods: {
    async fetchData() {
      this.tableLoading = true;
      // 后端暂无待审核预约分页接口，后续新增接口替换此处
      this.auditList = [];
      this.tableLoading = false;
    },
    async passAudit(row) {
      this.$confirm("确认批准本次访客入校申请？").then(async () => {
        await reserveApi.auditRes({ resId: row.resId, resStatus: "预约成功" });
        this.$message.success("审核通过，预约生效");
        await this.fetchData();
      });
    },
    async rejectAudit(row) {
      this.$confirm("确认驳回本次访客入校申请？").then(async () => {
        await reserveApi.auditRes({ resId: row.resId, resStatus: "预约失败" });
        this.$message.success("申请已驳回");
        await this.fetchData();
      });
    },
  },
};
</script>
