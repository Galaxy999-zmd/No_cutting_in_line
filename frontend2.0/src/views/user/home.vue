<template>
  <div class="home-page">
    <div class="bg-layer"></div>
    <div class="content">
      <h2 class="title">欢迎使用校园服务预约系统</h2>
      <!-- gutter统一24，所有卡片间隔完全一致 -->
      <el-row :gutter="24" class="card-row">
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/service')"
          >
            <div class="card-text">医务室预约</div>
          </el-card>
        </el-col>
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/service')"
          >
            <div class="card-text">图书馆预约</div>
          </el-card>
        </el-col>
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/service')"
          >
            <div class="card-text">体育馆预约</div>
          </el-card>
        </el-col>
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/service')"
          >
            <div class="card-text">心理活动室</div>
          </el-card>
        </el-col>
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/visitorApply')"
          >
            <div class="card-text">校外人员入校预约</div>
          </el-card>
        </el-col>
        <el-col :span="6" :md="12" :sm="24">
          <el-card
            shadow="hover"
            class="card"
            @click="$router.push('/user/service')"
          >
            <div class="card-text">自习教室预约</div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
// 本页面仅静态导航卡片，无接口请求、无需修改逻辑，无需导入API
export default {
  name: "UserHome",
};
</script>

<style scoped>
.home-page {
  width: 100%;
  min-height: calc(100vh - 60px);
  position: relative;
  overflow: hidden;
}
.bg-layer {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #e0f7fa, #f3e5f5, #fff3e0);
  z-index: 1;
}
.content {
  position: relative;
  z-index: 2;
  padding: 60px 30px;
}
.title {
  text-align: center;
  font-size: 32px;
  color: #2c3e50;
  letter-spacing: 2px;
  margin-bottom: 50px;
}
.card-row {
  max-width: 1200px;
  margin: 0 auto;
}
/* 统一卡片尺寸、hover动效 */
.card {
  height: 140px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #ffffffdd;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
}
.card:hover {
  transform: translateY(-8px);
  background: #409effdd;
}
.card-text {
  font-size: 18px;
  color: #222;
  transition: 0.3s;
}
.card:hover .card-text {
  color: #fff;
  font-weight: 500;
}
</style>
