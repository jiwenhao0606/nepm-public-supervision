<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">统计数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>AQI空气质量指数超标趋势统计</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">AQI空气质量指数超标趋势统计</h2>
      </div>
    </div>

    <div class="data-card">
      <div class="card-title">
        <el-icon><TrendCharts /></el-icon>
        <span>统计数据</span>
      </div>
      <div class="table-box">
        <el-table
          :data="aqiTrendTotalArr"
          :cell-style="{ padding: '8px' }"
          empty-text="暂无数据"
          style="width: 100%"
          v-loading="!aqiTrendTotalArr.length"
        >
          <el-table-column label="序号" width="90">
            <template #default="scope">
              {{scope.$index+1}}
            </template>
          </el-table-column>
          <el-table-column prop="month" label="月份" min-width="120" />
          <el-table-column prop="total" label="AQI空气指数指数超标数量" min-width="200" />
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { TrendCharts } from "@element-plus/icons-vue";

const axios = inject("axios");

const aqiTrendTotalArr = ref([]);

const init = () => {
  axios
    .post("statistics/listAqiTrendTotalStatis")
    .then((response) => {
      aqiTrendTotalArr.value = response.data;
    })
    .catch((error) => {
      console.log(error);
    });
};
init();
</script>

<style scoped>
.table-box {
  width: 100%;
  height: 520px;
  overflow: auto;
}
</style>
