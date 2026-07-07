<template>
  <div>
    <h3 style="text-align: center; font-size: 24px; margin-bottom: 20px">
      全部可预约服务
    </h3>
    <el-input
      v-model="searchKey"
      placeholder="输入服务名称搜索"
      style="width: 320px; margin: 0 auto 20px; display: block"
    ></el-input>
    <el-table :data="filterList" border>
      <el-table-column label="服务名称" prop="service_name"></el-table-column>
      <el-table-column label="分类" prop="service_type"></el-table-column>
      <el-table-column
        label="单日最大名额"
        prop="service_max_num"
      ></el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button
            @click="$router.push(`/user/serviceDetail/${scope.row.service_id}`)"
            >查看详情</el-button
          >
          <el-button type="primary" @click="openDialog(scope.row)"
            >立即预约</el-button
          >
        </template>
      </el-table-column>
    </el-table>
    <el-dialog title="提交预约" :visible.sync="dialogVisible" width="50%">
      <el-form
        ref="reserveRef"
        :model="reserveForm"
        :rules="reserveRules"
        label-width="100px"
      >
        <el-form-item label="服务" prop="serviceName">
          <el-input v-model="reserveForm.serviceName" disabled></el-input>
        </el-form-item>
        <el-form-item label="预约日期" prop="date">
          <el-date-picker
            v-model="reserveForm.date"
            type="date"
            style="width: 100%"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="预约人数" prop="num">
          <el-input-number
            v-model="reserveForm.num"
            min="1"
            max="10"
          ></el-input-number>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitReserve">确认预约</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getServiceList } from "@/api/service";
export default {
  name: "ServiceList",
  data() {
    return {
      searchKey: "",
      dialogVisible: false,
      reserveForm: { serviceId: "", date: "", num: 1 },
      tableData: [],
      reserveRules: {
        date: [{ required: true, message: "请选择预约日期", trigger: "blur" }],
      },
    };
  },
  computed: {
    filterList() {
      return this.tableData.filter((item) =>
        item.service_name.includes(this.searchKey)
      );
    },
  },
  mounted() {
    // 页面加载拉取后端服务表数据
    this.fetchService();
  },
  methods: {
    async fetchService() {
      const res = await getServiceList();
      this.tableData = res.data;
    },
    openDialog(row) {
      this.reserveForm.serviceName = row.service_name;
      this.reserveForm.serviceId = row.service_id;
      this.dialogVisible = true;
    },
    submitReserve() {
      this.$refs.reserveRef.validate(async (valid) => {
        if (!valid) return;
        // 调用预约接口传给后端reservation表
        // const res = await addReserve(this.reserveForm)
        this.$message.success("预约提交成功，等待审核");
        this.dialogVisible = false;
        this.reserveForm = { serviceId: "", date: "", num: 1 };
      });
    },
  },
};
</script>
