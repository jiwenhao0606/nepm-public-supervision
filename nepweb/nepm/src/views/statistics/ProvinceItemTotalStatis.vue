<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">统计数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>省分组分项检查统计</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">省分组分项检查统计</h2>
      </div>
    </div>

    <div class="data-card">
      <div class="card-title">
        <el-icon><TrendCharts /></el-icon>
        <span>统计数据</span>
      </div>
      <div class="table-box">
        <el-table
          :data="provinceItemTotalArr"
          :cell-style="{ padding: '8px' }"
          empty-text="暂无数据"
          style="width: 100%"
          v-loading="!provinceItemTotalArr.length"
        >
          <el-table-column prop="provinceId" label="省编号" width="90" />
          <el-table-column prop="provinceAbbr" label="省简称" min-width="100" />
          <el-table-column prop="provinceName" label="省名称" min-width="120" />
          <el-table-column prop="so2Total" label="SO2超标累计" min-width="120" />
          <el-table-column prop="coTotal" label="CO超标累计" min-width="120" />
          <el-table-column prop="spmTotal" label="PM2.5超标累计" min-width="130" />
          <el-table-column prop="aqiTotal" label="AQI超标累计" min-width="120" />
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { TrendCharts } from "@element-plus/icons-vue";

const axios = inject("axios");

const provinceItemTotalArr = ref([]);

const init = () => {
  axios
    .post("statistics/listProvinceItemTotalStatis")
    .then((response) => {
      provinceItemTotalArr.value = response.data;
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