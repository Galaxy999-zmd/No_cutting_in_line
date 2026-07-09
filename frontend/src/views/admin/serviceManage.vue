<template>
  <el-card>
    <div
      style="
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 18px;
      "
    >
      <h3>校园预约服务管理</h3>
      <el-button type="primary" @click="openAddDialog">新增服务</el-button>
    </div>
    <el-table :data="serviceList" border v-loading="tableLoading">
      <el-table-column prop="service_name" label="服务名称" />
      <el-table-column prop="service_type" label="服务分类" />
      <el-table-column prop="service_max_num" label="单日最大名额" />
      <el-table-column label="上架状态">
        <template #default="scope">
          <el-tag
            :type="scope.row.service_status === '上架' ? 'success' : 'danger'"
            >{{ scope.row.service_status }}</el-tag
          >
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="scope">
          <el-button size="mini" @click="toggleStatus(scope.row)"
            >切换上下架</el-button
          >
          <el-button
            size="mini"
            type="primary"
            @click="openEditDialog(scope.row)"
            >编辑</el-button
          >
        </template>
      </el-table-column>
    </el-table>
    <el-dialog
      :title="dialogType === 'add' ? '新增预约服务' : '编辑预约服务'"
      v-model="dialogVisible"
      width="520px"
    >
      <el-form ref="serviceFormRef" :model="serviceForm" label-width="110px">
        <el-form-item label="服务名称" prop="service_name">
          <el-input v-model="serviceForm.service_name"></el-input>
        </el-form-item>
        <el-form-item label="服务分类" prop="service_type">
          <el-select v-model="serviceForm.service_type" style="width: 100%">
            <el-option label="医疗服务" value="医疗服务" />
            <el-option label="学习场地" value="学习场地" />
            <el-option label="运动场地" value="运动场地" />
            <el-option label="校园活动" value="校园活动" />
            <el-option label="访客入校" value="访客入校" />
          </el-select>
        </el-form-item>
        <el-form-item label="单日名额" prop="service_max_num">
          <el-input-number v-model="serviceForm.service_max_num" :min="1" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button
          type="primary"
          @click="submitService"
          :loading="submitLoading"
          >确认提交</el-button
        >
      </div>
    </el-dialog>
  </el-card>
</template>
<script>
import {
  getServiceReq,
  addServiceReq,
  editServiceReq,
  switchStatusReq,
} from "@/api/service";
export default {
  name: "ServiceManage",
  data() {
    return {
      tableLoading: false,
      submitLoading: false,
      dialogVisible: false,
      dialogType: "add",
      serviceForm: {
        service_name: "",
        service_type: "",
        service_max_num: 10,
        id: null,
      },
      serviceList: [],
    };
  },
  async mounted() {
    await this.fetchTable();
  },
  methods: {
    async fetchTable() {
      this.tableLoading = true;
      const res = await getServiceReq();
      this.serviceList = res.data;
      this.tableLoading = false;
    },
    openAddDialog() {
      this.dialogType = "add";
      this.serviceForm = {
        service_name: "",
        service_type: "",
        service_max_num: 10,
        id: null,
      };
      this.dialogVisible = true;
    },
    openEditDialog(row) {
      this.dialogType = "edit";
      this.serviceForm = JSON.parse(JSON.stringify(row));
      this.dialogVisible = true;
    },
    async toggleStatus(row) {
      const newStatus = row.service_status === "上架" ? "下架" : "上架";
      const res = await switchStatusReq(row.id, newStatus);
      this.$message.success(res.msg ?? "服务上架状态已更新");
      await this.fetchTable();
    },
    async submitService() {
      this.$refs.serviceFormRef.validate(async (valid) => {
        if (!valid) return;
        this.submitLoading = true;
        try {
          let res;
          if (this.dialogType === "add")
            res = await addServiceReq(this.serviceForm);
          else res = await editServiceReq(this.serviceForm);
          this.$message.success(res.msg ?? "提交完成");
          this.dialogVisible = false;
          await this.fetchTable();
        } finally {
          this.submitLoading = false;
        }
      });
    },
  },
};
</script>
