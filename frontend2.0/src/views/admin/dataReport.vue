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
import * as echarts from "echarts";
export default {
  data() {
    return {
      lineChartInstance: null,
      barChartInstance: null,
    };
  },
  async mounted() {
    await this.initChart();
    // 窗口尺寸变动自适应图表大小
    window.addEventListener("resize", () => {
      this.lineChartInstance?.resize();
      this.barChartInstance?.resize();
    });
  },
  beforeDestroy() {
    // 销毁实例、解绑监听防止内存泄漏
    this.lineChartInstance?.dispose();
    this.barChartInstance?.dispose();
    window.removeEventListener("resize");
  },
  methods: {
    async initChart() {
      // 折线图：七日预约趋势（静态样例，后续对接后端统计接口替换data）
      this.lineChartInstance = echarts.init(this.$refs.lineChart);
      this.lineChartInstance.setOption({
        title: { text: "七日预约趋势" },
        tooltip: { trigger: "axis" },
        xAxis: { data: ["7.1", "7.2", "7.3", "7.4", "7.5", "7.6", "7.7"] },
        yAxis: {},
        series: [{ type: "line", data: [12, 25, 18, 33, 22, 41, 29] }],
      });

      // 柱状图：各类服务预约总量（静态样例，后续对接后端统计接口替换data）
      this.barChartInstance = echarts.init(this.$refs.barChart);
      this.barChartInstance.setOption({
        title: { text: "各类服务预约总量" },
        tooltip: { trigger: "axis" },
        xAxis: { data: ["图书馆", "医务室", "体育馆"] },
        yAxis: {},
        series: [{ type: "bar", data: [120, 45, 88] }],
      });
    },
  },
};
</script>
