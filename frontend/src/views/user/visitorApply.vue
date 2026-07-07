<template>
  <div class="visitor-page">
    <el-card class="apply-card" shadow="hover">
      <h2 class="page-title">校外人员入校预约</h2>
      <el-form
        ref="applyRef"
        :model="form"
        :rules="applyRules"
        label-width="120px"
      >
        <el-form-item label="来访人姓名" prop="visitName">
          <el-input
            v-model="form.visitName"
            placeholder="填写来访人真实姓名"
          ></el-input>
        </el-form-item>
        <el-form-item label="访客类型" prop="visitorType">
          <el-select
            v-model="form.visitorType"
            placeholder="选择访客身份"
            style="width: 100%"
          >
            <el-option label="亲友" value="亲友"></el-option>
            <el-option label="校友" value="校友"></el-option>
            <el-option label="外来办事人员" value="外来人员"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="来访日期" prop="resDate">
          <el-date-picker
            v-model="form.resDate"
            type="date"
            style="width: 100%"
            placeholder="选择入校日期"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="来访时段" prop="timeSlot">
          <el-select
            v-model="form.timeSlot"
            style="width: 100%"
            placeholder="选择入校时段"
          >
            <el-option label="08:00-12:00" value="08:00-12:00"></el-option>
            <el-option label="14:00-18:00" value="14:00-18:00"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="随行人数" prop="resPersonNum">
          <el-input-number
            v-model="form.resPersonNum"
            min="1"
            max="8"
          ></el-input-number>
          <span style="color: #999; font-size: 13px; margin-left: 10px"
            >最多8人同行</span
          >
        </el-form-item>
        <el-form-item label="来访事由" prop="visitorReason">
          <el-input
            v-model="form.visitorReason"
            type="textarea"
            rows="4"
            :maxlength="300"
            show-word-limit
            placeholder="来访目的不超过300字"
          ></el-input>
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            style="width: 100%; height: 46px; font-size: 16px"
            @click="submitApply"
            >提交入校预约</el-button
          >
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { addVisitorReserve } from "@/api/reservation";
export default {
  name: "VisitorApply",
  data() {
    return {
      form: {
        visitName: "",
        visitorType: "",
        resDate: "",
        timeSlot: "",
        resPersonNum: 1,
        visitorReason: "",
      },
      applyRules: {
        visitName: [
          { required: true, message: "来访姓名不能为空", trigger: "blur" },
        ],
        visitorType: [
          { required: true, message: "请选择访客类型", trigger: "change" },
        ],
        resDate: [
          { required: true, message: "请选择来访日期", trigger: "blur" },
        ],
        timeSlot: [
          { required: true, message: "请选择入校时段", trigger: "change" },
        ],
        visitorReason: [
          { required: true, message: "请填写来访事由", trigger: "blur" },
        ],
      },
    };
  },
  methods: {
    async submitApply() {
      this.$refs.applyRef.validate(async (valid) => {
        if (!valid) return;
        try {
          // 传给后端reservation表对应字段
          await addVisitorReserve({
            visitor_type: this.form.visitorType,
            res_date: this.form.resDate,
            res_time_slot: this.form.timeSlot,
            res_person_num: this.form.resPersonNum,
            visitor_reason: this.form.visitorReason,
          });
          this.$message.success("校外入校预约提交成功，等待管理员审核");
          this.form = {
            visitName: "",
            visitorType: "",
            resDate: "",
            timeSlot: "",
            resPersonNum: 1,
            visitorReason: "",
          };
        } catch (err) {
          this.$message.error(err.msg || "提交失败，请重试");
        }
      });
    },
  },
};
</script>

<style scoped>
.visitor-page {
  width: 100%;
  min-height: calc(100vh - 60px);
  background: linear-gradient(135deg, #e0f7fa, #f3e5f5, #fff3e0);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 40px 20px;
}
.apply-card {
  width: 620px;
  padding: 30px;
  border-radius: 16px;
  background: #ffffffdd;
}
.page-title {
  text-align: center;
  font-size: 26px;
  color: #2c3e50;
  margin-bottom: 35px;
}
.el-form-item {
  margin-bottom: 26px;
}
</style>
