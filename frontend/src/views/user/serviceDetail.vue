<template>
  <el-card shadow="hover" style="max-width: 700px; margin: 0 auto">
    <h2>{{ info.name }}</h2>
    <el-divider></el-divider>
    <el-descriptions :column="1" border>
      <el-descriptions-item label="服务分类">{{
        info.type
      }}</el-descriptions-item>
      <el-descriptions-item label="单日限额"
        >{{ info.maxNum }}人</el-descriptions-item
      >
      <el-descriptions-item label="服务介绍">{{
        info.desc
      }}</el-descriptions-item>
    </el-descriptions>
    <div style="margin-top: 24px; text-align: center">
      <el-button @click="$router.back()">返回列表</el-button>
      <el-button type="primary" @click="openReserve">立即预约</el-button>
    </div>
  </el-card>
</template>
<script>
export default {
  name: "ServiceDetail",
  data() {
    return {
      info: {},
    };
  },
  mounted() {
    const id = this.$route.params.id;
    // 模拟接口获取详情
    const list = [
      {
        id: 1,
        name: "医务室就诊",
        type: "医疗",
        maxNum: 20,
        desc: "校内师生日常问诊、开药服务，每日限额20人",
      },
      {
        id: 2,
        name: "图书馆自习位",
        type: "学习",
        maxNum: 50,
        desc: "图书馆自习区域座位预约，全天可使用",
      },
    ];
    this.info = list.find((item) => item.id == id);
  },
  methods: {
    openReserve() {
      this.$router.push("/user/service");
    },
  },
};
</script>
