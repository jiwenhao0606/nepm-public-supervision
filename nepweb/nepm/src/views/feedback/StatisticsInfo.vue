<template>
  <div class="page-container">
    <!-- 页面标题栏 -->
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">确认AQI数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>确认AQI数据详情</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">确认AQI数据详情</h2>
      </div>
      <div class="header-extra">
        <el-button type="primary" plain @click="back">
          <el-icon><Back /></el-icon>
          返回列表
        </el-button>
      </div>
    </div>

    <!-- 详情卡片 -->
    <div class="data-card">
      <div class="card-title">
        <el-icon><Document /></el-icon>
        <span>基本信息</span>
      </div>
      <el-descriptions
        :column="1"
        border
      >
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">确认AQI数据编号</div>
          </template>
          {{statistics.id}}
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">确认信息所在地址</div>
          </template>
          <el-tag size="small" type="info" effect="plain">{{statistics.gridProvince.provinceName}}</el-tag>&nbsp;
          <el-tag size="small" type="info" effect="plain">{{statistics.gridCity.cityName}}</el-tag>&nbsp;
          <el-tag size="small" type="info" effect="plain">{{statistics.address}}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">确认AQI等级</div>
          </template>
          <el-tag size="small" type="warning" effect="plain">{{statistics.aqi.chineseExplain}}</el-tag>&nbsp;
          <el-tag size="small" type="warning" effect="plain">{{statistics.aqi.aqiExplain}}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">确认日期时间</div>
          </template>
          <el-tag size="small" type="success" effect="plain">{{statistics.confirmDate}}</el-tag>&nbsp;
          <el-tag size="small" type="success" effect="plain">{{statistics.confirmTime}}</el-tag>&nbsp;
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">网格员信息</div>
          </template>
          <el-tag size="small" type="info" effect="plain">{{statistics.gridMember.gmName}}</el-tag>&nbsp;
          <el-tag size="small" type="info" effect="plain">{{statistics.gridMember.tel}}</el-tag>&nbsp;
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">公众监督员信息</div>
          </template>
          <el-tag size="small" type="info" effect="plain">{{statistics.supervisor.realName}}</el-tag>&nbsp;
          <el-tag size="small" type="info" effect="plain">{{statistics.supervisor.sex==1?'男':'女'}}</el-tag>&nbsp;
          <el-tag size="small" type="info" effect="plain">{{statistics.supervisor.birthday}}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item>
          <template #label>
            <div class="cell-item">公众监督员反馈信息描述</div>
          </template>
          {{statistics.information}}
        </el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { useRouter, useRoute } from "vue-router";
import { Back, Document } from "@element-plus/icons-vue";

const route = useRoute();
const router = useRouter();
const axios = inject('axios');

const statistics = ref({
  supervisor:{},
  gridProvince: {},
  gridCity: {},
  aqi: {},
  gridMember: {}
});

const init = ()=>{
  axios
    .post("statistics/getStatisticsById", {
      id: route.query.id
    })
    .then((response) => {
      statistics.value = response.data;
    })
    .catch((error) => {
      console.log(error);
    });
}
init();

const back = ()=>{
  router.go(-1);
}
</script>

<style scoped>
.header-extra .el-button {
  border-radius: 8px;
  padding: 0 16px;
  height: 36px;
}
.header-extra .el-icon {
  margin-right: 4px;
}
</style>