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
      <el-table-column label="服务名称" prop="serviceName"></el-table-column>
      <el-table-column label="分类" prop="serviceType"></el-table-column>
      <el-table-column
        label="单日最大名额"
        prop="serviceMaxNum"
      ></el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button
            @click="
              $router.push({
                path: '/user/serviceDetail',
                query: { serviceId: scope.row.serviceId },
              })
            "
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
        <el-form-item label="服务ID" prop="serviceId">
          <el-input v-model="reserveForm.serviceId" disabled></el-input>
        </el-form-item>
        <el-form-item label="预约日期" prop="resDate">
          <el-date-picker
            v-model="reserveForm.resDate"
            type="date"
            style="width: 100%"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="预约人数" prop="resPersonNum">
          <el-input-number
            v-model="reserveForm.resPersonNum"
            min="1"
            max="10"
          ></el-input-number>
        </el-form-item>
        <el-form-item label="来访事由" prop="visitorReason">
          <el-input
            v-model="reserveForm.visitorReason"
            placeholder="填写入校事由"
          ></el-input>
        </el-form-item>
        <el-form-item label="预约时段" prop="resTimeSlot">
          <el-input
            v-model="reserveForm.resTimeSlot"
            placeholder="填写预约时段"
          ></el-input>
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
import serviceApi from "@/api/service";
import reserveApi from "@/api/reserve";
export default {
  name: "ServiceList",
  data() {
    return {
      searchKey: "",
      dialogVisible: false,
      reserveForm: {
        serviceId: "",
        resDate: "",
        resPersonNum: 1,
        visitorReason: "",
        resTimeSlot: "",
      },
      tableData: [],
      reserveRules: {
        serviceId: [
          { required: true, message: "请选择服务", trigger: "change" },
        ],
        resDate: [
          { required: true, message: "请选择预约日期", trigger: "blur" },
        ],
        resPersonNum: [
          { required: true, message: "请填写预约人数", trigger: "blur" },
        ],
        visitorReason: [
          { required: true, message: "来访事由不能为空", trigger: "blur" },
        ],
        resTimeSlot: [
          { required: true, message: "预约时段不能为空", trigger: "blur" },
        ],
      },
    };
  },
  computed: {
    filterList() {
      return this.tableData.filter((item) =>
        item.serviceName.includes(this.searchKey)
      );
    },
  },
  mounted() {
    this.fetchService();
  },
  methods: {
    async fetchService() {
      // 分页查询可用场馆，pageNum=1,pageSize=10
      const res = await serviceApi.listPage(1, 10, "", this.searchKey);
      this.tableData = res.data.records || [];
    },
    openDialog(row) {
      this.reserveForm.serviceId = row.serviceId;
      this.dialogVisible = true;
    },
    submitReserve() {
      this.$refs.reserveRef.validate(async (valid) => {
        if (!valid) return;
        await reserveApi.addRes(this.reserveForm);
        this.$message.success("预约提交成功，等待审核");
        this.dialogVisible = false;
        // 重置表单
        this.reserveForm = {
          serviceId: "",
          resDate: "",
          resPersonNum: 1,
          visitorReason: "",
          resTimeSlot: "",
        };
      });
    },
  },
};
</script>
