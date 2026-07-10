<template>
  <el-card shadow="hover" style="max-width: 700px; margin: 0 auto">
    <h2>{{ info.serviceName }}</h2>
    <el-divider></el-divider>
    <el-descriptions :column="1" border>
      <el-descriptions-item label="服务分类">{{
        info.serviceType
      }}</el-descriptions-item>
      <el-descriptions-item label="单日限额"
        >{{ info.serviceMaxNum }}人</el-descriptions-item
      >
      <el-descriptions-item label="时段规则">{{
        info.serviceTimeRule
      }}</el-descriptions-item>
    </el-descriptions>
    <div style="margin-top: 24px; text-align: center">
      <el-button @click="$router.back()">返回列表</el-button>
      <el-button type="primary" @click="openReserve">立即预约</el-button>
    </div>
  </el-card>
</template>

<script>
import serviceApi from "@/api/service";
export default {
  name: "ServiceDetail",
  data() {
    return {
      info: {},
    };
  },
  async mounted() {
    // 从路由query获取serviceId，匹配页面跳转传参方式
    const serviceId = this.$route.query.serviceId;
    if (!serviceId) return;
    // 调用后端真实详情接口
    const res = await serviceApi.getServiceById(serviceId);
    this.info = res.data || {};
  },
  methods: {
    openReserve() {
      this.$router.push("/user/service");
    },
  },
};
</script>
