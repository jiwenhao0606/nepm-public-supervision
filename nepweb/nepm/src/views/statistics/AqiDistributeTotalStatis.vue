<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">统计数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>AQI空气质量指数级别分布统计</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">AQI空气质量指数级别分布统计</h2>
      </div>
    </div>

    <div class="data-card">
      <div class="card-title">
        <el-icon><TrendCharts /></el-icon>
        <span>统计数据</span>
      </div>
      <div class="table-box">
        <el-table
          :data="aqiDistributeTotalArr"
          :cell-style="{ padding: '8px' }"
          empty-text="暂无数据"
          style="width: 100%"
          v-loading="!aqiDistributeTotalArr.length"
        >
          <el-table-column prop="aqiId" label="AQI指数等级" min-width="140" />
          <el-table-column prop="aqiExplain" label="AQI指数等级描述" min-width="180" />
          <el-table-column prop="total" label="AQI指数等级分布统计" min-width="160" />
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { TrendCharts } from "@element-plus/icons-vue";

const axios = inject("axios");

const aqiDistributeTotalArr = ref([]);

const init = () => {
  axios
    .post("statistics/listAqiDistributeTotalStatis")
    .then((response) => {
      aqiDistributeTotalArr.value = response.data;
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
