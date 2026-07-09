<template>
  <el-card>
    <h3 style="margin-bottom: 18px">全站预约订单总览</h3>
    <el-table :data="orderList" border v-loading="tableLoading">
      <el-table-column prop="user_name" label="预约用户" />
      <el-table-column prop="service_name" label="预约服务" />
      <el-table-column prop="res_date" label="预约日期" />
      <el-table-column prop="res_time_slot" label="预约时段" />
      <el-table-column prop="res_person_num" label="预约人数" />
      <el-table-column label="订单状态">
        <template #default="scope">
          <el-tag :type="statusTagMap[scope.row.res_status]">{{
            scope.row.res_status
          }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script>
import { getAllOrderReq } from "@/api/reserve";
export default {
  name: "OrderManage",
  data() {
    return {
      tableLoading: false,
      statusTagMap: {
        待审核: "warning",
        预约成功: "success",
        已取消: "danger",
        已完成: "info",
        已过期: "info",
      },
      orderList: [],
    };
  },
  async mounted() {
    this.tableLoading = true;
    const res = await getAllOrderReq();
    this.orderList = res.data;
    this.tableLoading = false;
  },
};
</script>
