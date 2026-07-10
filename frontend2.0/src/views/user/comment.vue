<template>
  <el-card style="max-width: 650px; margin: 0 auto; padding: 30px">
    <h2 style="text-align: center; margin-bottom: 20px">预约评价反馈</h2>
    <el-form ref="commRef" :model="form" :rules="commRules" label-width="110">
      <el-form-item label="预约订单" prop="serviceId">
        <el-select
          v-model="form.serviceId"
          placeholder="选择已完成预约订单"
          style="width: 100%"
        >
          <el-option
            v-for="item in finishOrderList"
            :key="item.resId"
            :label="`${item.serviceName} ${item.resDate}`"
            :value="item.serviceId"
          ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="服务评分" prop="evaScore">
        <el-rate v-model="form.evaScore" max="5"></el-rate>
      </el-form-item>
      <el-form-item label="评价内容" prop="evaContent">
        <el-input
          v-model="form.evaContent"
          type="textarea"
          :maxlength="1000"
          show-word-limit
          placeholder="写下你的使用感受"
        ></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" style="width: 100%" @click="submit"
          >提交评价</el-button
        >
      </el-form-item>
    </el-form>
  </el-card>
</template>
<script>
// 修正导入：统一默认导出对象导入，废弃解构导入、废弃reservation/evaluate冗余文件
import reserveApi from "@/api/reserve";
import commentApi from "@/api/comment";
export default {
  name: "CommentPage",
  data() {
    return {
      form: { serviceId: "", evaScore: 5, evaContent: "" },
      commRules: {
        serviceId: [
          { required: true, message: "请选择订单", trigger: "change" },
        ],
        evaContent: [
          { required: true, message: "请填写评价内容", trigger: "blur" },
        ],
      },
      finishOrderList: [],
    };
  },
  mounted() {
    this.getFinishOrder();
  },
  methods: {
    async getFinishOrder() {
      // 后端接口自动过滤当前登录用户预约记录
      const res = await reserveApi.getResById({});
      // 筛选可评价的完成订单
      this.finishOrderList = res.data.filter(
        (item) => item.resStatus === "预约成功"
      );
    },
    submit() {
      this.$refs.commRef.validate(async (valid) => {
        if (!valid) return;
        // 后端Evaluate实体字段：serviceId、evaScore、evaContent，userId后端从session自动填充
        await commentApi.addEva({
          serviceId: this.form.serviceId,
          evaScore: this.form.evaScore,
          evaContent: this.form.evaContent,
        });
        this.$message.success("评价提交完成");
        this.form = { serviceId: "", evaScore: 5, evaContent: "" };
        this.getFinishOrder();
      });
    },
  },
};
</script>
