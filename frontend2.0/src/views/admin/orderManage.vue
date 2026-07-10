<template>
  <el-card>
    <h3 style="margin-bottom: 18px">全站预约订单总览</h3>
    <el-table :data="orderList" border v-loading="tableLoading">
      <el-table-column prop="userName" label="预约用户" />
      <el-table-column prop="serviceName" label="预约服务" />
      <el-table-column prop="resDate" label="预约日期" />
      <el-table-column prop="resTimeSlot" label="预约时段" />
      <el-table-column prop="resPersonNum" label="预约人数" />
      <el-table-column label="订单状态">
        <template #default="scope">
          <el-tag :type="statusTagMap[scope.row.resStatus]">{{
            scope.row.resStatus
          }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script>
export default {
  name: "OrderManage",
  data() {
    return {
      tableLoading: false,
      statusTagMap: {
        待审核: "warning",
        预约成功: "success",
        预约失败: "danger",
        已完成: "info",
      },
      orderList: [],
    };
  },
  async mounted() {
    await this.loadOrderData();
  },
  methods: {
    async loadOrderData() {
      this.tableLoading = true;
      // 后端暂无全部订单批量接口，预留位置，后续新增接口替换此处
      this.orderList = [];
      this.tableLoading = false;
    },
  },
};
</script>
