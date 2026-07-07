<template>
  <div style="padding: 20px">
    <h3 style="text-align: center; margin-bottom: 20px">我的预约记录</h3>
    <el-table :data="reserveList" border>
      <el-table-column label="服务名称" prop="service_name"></el-table-column>
      <el-table-column label="预约日期" prop="res_date"></el-table-column>
      <el-table-column label="预约时段" prop="res_time_slot"></el-table-column>
      <el-table-column label="人数" prop="res_person_num"></el-table-column>
      <el-table-column
        label="来访事由/备注"
        prop="visitor_reason"
      ></el-table-column>
      <el-table-column label="状态">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.res_status === '待审核'" type="warning"
            >待审核</el-tag
          >
          <el-tag v-if="scope.row.res_status === '预约成功'" type="success"
            >预约成功</el-tag
          >
          <el-tag v-if="scope.row.res_status === '已取消'" type="danger"
            >已取消</el-tag
          >
          <el-tag v-if="scope.row.res_status === '已完成'" type="info"
            >已完成</el-tag
          >
          <el-tag v-if="scope.row.res_status === '已过期'" type="gray"
            >已过期</el-tag
          >
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button
            v-if="['待审核', '预约成功'].includes(scope.row.res_status)"
            type="text"
            danger
            @click="cancelOrder(scope.row)"
            >取消预约</el-button
          >
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
<script>
import { getMyReserve, cancelReserve } from "@/api/reservation";
export default {
  name: "MyReserve",
  data() {
    return {
      todayCancelCount: 0,
      reserveList: [],
    };
  },
  mounted() {
    this.getList();
  },
  methods: {
    async getList() {
      // 从后端reservation表拉取当前用户全部订单
      const res = await getMyReserve();
      this.reserveList = res.data;
    },
    cancelOrder(row) {
      if (this.todayCancelCount >= 3)
        return this.$message.error("今日取消上限3次，无法操作");
      this.$confirm("取消后名额立即释放，确定？").then(async () => {
        await cancelReserve(row.res_id);
        this.todayCancelCount += 1;
        this.$message.success("取消成功");
        this.getList(); // 刷新订单列表
      });
    },
  },
};
</script>
