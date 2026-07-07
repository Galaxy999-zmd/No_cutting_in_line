<template>
  <div>
    <h2>预约数据统计报表</h2>
    <el-row :gutter="20" style="margin-top: 30px">
      <el-col :span="12">
        <el-card>
          <div ref="lineChart" style="width: 100%; height: 350px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div ref="barChart" style="width: 100%; height: 350px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>
<script>
export default {
  mounted() {
    this.initChart();
  },
  methods: {
    initChart() {
      // 折线图：每日预约量
      const line = this.$echarts.init(this.$refs.lineChart);
      line.setOption({
        title: { text: "七日预约趋势" },
        xAxis: { data: ["7.1", "7.2", "7.3", "7.4", "7.5", "7.6", "7.7"] },
        yAxis: {},
        series: [{ type: "line", data: [12, 25, 18, 33, 22, 41, 29] }],
      });
      // 柱状图：各服务预约占比
      const bar = this.$echarts.init(this.$refs.barChart);
      bar.setOption({
        title: { text: "各类服务预约总量" },
        xAxis: { data: ["图书馆", "医务室", "体育馆"] },
        yAxis: {},
        series: [{ type: "bar", data: [120, 45, 88] }],
      });
    },
  },
};
</script>
