<template>
  <div style="padding: 20px">
    <h3 style="text-align: center; margin-bottom: 20px">我的预约记录</h3>
    <el-table :data="reserveList" border>
      <el-table-column label="服务名称" prop="serviceName"></el-table-column>
      <el-table-column label="预约日期" prop="resDate"></el-table-column>
      <el-table-column label="预约时段" prop="resTimeSlot"></el-table-column>
      <el-table-column label="人数" prop="resPersonNum"></el-table-column>
      <el-table-column
        label="来访事由/备注"
        prop="visitorReason"
      ></el-table-column>
      <el-table-column label="状态">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.resStatus === '待审核'" type="warning"
            >待审核</el-tag
          >
          <el-tag v-if="scope.row.resStatus === '预约成功'" type="success"
            >预约成功</el-tag
          >
          <el-tag v-if="scope.row.resStatus === '预约失败'" type="danger"
            >预约失败</el-tag
          >
          <el-tag v-if="scope.row.resStatus === '已完成'" type="info"
            >已完成</el-tag
          >
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.resStatus === '待审核'"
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
import reserveApi from "@/api/reserve";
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
      // 后端自动根据session过滤当前登录用户预约
      // 如需批量查询全部预约可自行扩展分页接口，当前仅查询单条逻辑适配getById
      // 如需列表接口后续可新增，这里先适配现有接口
      const res = await reserveApi.getResById({});
      this.reserveList = res.data ? [res.data] : [];
    },
    cancelOrder(row) {
      if (this.todayCancelCount >= 3)
        return this.$message.error("今日取消上限3次，无法操作");
      this.$confirm("取消后名额立即释放，确定？").then(async () => {
        // 后端接收完整对象，传resId
        await reserveApi.deleteRes({ resId: row.resId });
        this.todayCancelCount += 1;
        this.$message.success("取消成功");
        this.getList(); // 刷新订单列表
      });
    },
  },
};
</script>
