<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">统计数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>其他数据统计</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">其他数据统计</h2>
      </div>
    </div>

    <div class="data-card">
      <div class="card-title">
        <el-icon><PieChart /></el-icon>
        <span>统计概览</span>
      </div>
      <el-descriptions
        :column="1"
        border
      >
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">空气质量检测总数量</div>
          </template>
          {{aqiCount}}
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">空气质量检测良好数量</div>
          </template>
          {{aqiGoodCount}}
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">省网格覆盖率</div>
          </template>
          {{provinceCoverage}}%
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">大城市网格覆盖率</div>
          </template>
          {{cityCoverage}}%
        </el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { PieChart } from "@element-plus/icons-vue";

const axios = inject("axios");

const aqiCount = ref(0);
const aqiGoodCount = ref(0);
const provinceCoverage = ref(0);
const cityCoverage = ref(0);

const init = () => {
  axios
    .post("statistics/getAqiCount")
    .then((response) => { aqiCount.value = response.data; })
    .catch((error) => { console.log(error); });

  axios
    .post("statistics/getAqiGoodCount")
    .then((response) => { aqiGoodCount.value = response.data; })
    .catch((error) => { console.log(error); });

  axios
    .post("statistics/getProvinceCoverage")
    .then((response) => { provinceCoverage.value = response.data; })
    .catch((error) => { console.log(error); });

  axios
    .post("statistics/getCityCoverage")
    .then((response) => { cityCoverage.value = response.data; })
    .catch((error) => { console.log(error); });
};
init();
</script>

<style scoped>
.data-card {
  max-width: 700px;
}
</style>
