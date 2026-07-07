<template>
  <el-card style="max-width: 650px; margin: 0 auto; padding: 30px">
    <h2 style="text-align: center; margin-bottom: 20px">预约评价反馈</h2>
    <el-form ref="commRef" :model="form" :rules="commRules" label-width="110">
      <el-form-item label="预约订单" prop="resId">
        <el-select
          v-model="form.resId"
          placeholder="选择已完成预约订单"
          style="width: 100%"
        >
          <el-option
            v-for="item in finishOrderList"
            :key="item.res_id"
            :label="`${item.service_name} ${item.res_date}`"
            :value="item.res_id"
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
import { getMyReserve } from "@/api/reservation";
import { addEvaluate } from "@/api/evaluate";
export default {
  name: "CommentPage",
  data() {
    return {
      form: { resId: "", evaScore: 5, evaContent: "" },
      commRules: {
        resId: [{ required: true, message: "请选择订单", trigger: "change" }],
        evaContent: [
          { required: true, message: "请填写评价内容", trigger: "blur" },
        ],
      },
      finishOrderList: [],
    };
  },
  mounted() {
    // 只加载已完成的订单用于评价
    this.getFinishOrder();
  },
  methods: {
    async getFinishOrder() {
      const res = await getMyReserve();
      // 筛选状态为已完成的订单
      this.finishOrderList = res.data.filter(
        (item) => item.res_status === "已完成"
      );
    },
    submit() {
      this.$refs.commRef.validate(async (valid) => {
        if (!valid) return;
        await addEvaluate({
          res_id: this.form.resId,
          eva_score: this.form.evaScore,
          eva_content: this.form.evaContent,
        });
        this.$message.success("评价提交完成");
        this.form = { resId: "", evaScore: 5, evaContent: "" };
        this.getFinishOrder();
      });
    },
  },
};
</script>
