<template>
  <div class="page-container">
    <!-- 顶部导航栏 -->
    <header class="top-header">
      <div class="header-left">
        <div class="logo-icon">
          <el-icon :size="20"><Monitor /></el-icon>
        </div>
        <span class="header-title">AQI 环境监测反馈系统</span>
        <el-divider direction="vertical" />
        <span class="header-subtitle">反馈任务列表</span>
      </div>
      <div class="header-right">
        <el-tooltip content="刷新列表" placement="bottom">
          <el-button text circle class="icon-btn" @click="loadFeedbackList">
            <el-icon :size="17"><Refresh /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip content="退出登录" placement="bottom">
          <el-button text circle class="icon-btn" @click="logout">
            <el-icon :size="17"><SwitchButton /></el-icon>
          </el-button>
        </el-tooltip>
      </div>
    </header>

    <!-- 内容区域 -->
    <main class="content-wrapper">
      <!-- 数据概览条 -->
      <div class="overview-bar">
        <div class="overview-item">
          <span class="overview-label">待检测任务</span>
          <span class="overview-value">{{ aqiFeedbackArr.length }}</span>
          <span class="overview-unit">条</span>
        </div>
        <div class="overview-divider"></div>
        <div class="overview-item">
          <span class="overview-label">当前网格员</span>
          <span class="overview-value name-text">{{ gridMember?.gmName || '-' }}</span>
        </div>
      </div>

      <!-- 表格卡片 -->
      <div class="table-card" v-loading="loading" element-loading-text="加载中...">
        <div class="card-header">
          <div class="card-title">
            <span class="title-bar"></span>
            <span>反馈任务清单</span>
          </div>
          <span class="card-tip">点击「去检测」处理对应反馈</span>
        </div>

        <el-table
          :data="aqiFeedbackArr"
          stripe
          class="feedback-table"
          empty-text="暂无待检测的反馈任务"
          :row-style="{ height: '56px' }"
        >
          <el-table-column label="序号" width="70" align="center" type="index">
            <template #default="scope">
              <span class="index-num">{{ scope.$index + 1 }}</span>
            </template>
          </el-table-column>

          <el-table-column label="AQI等级" width="110" align="center">
            <template #default="scope">
              <div class="aqi-badge" :style="{ background: scope.row.aqi?.color + '20', color: scope.row.aqi?.color }">
                <span class="badge-dot" :style="{ background: scope.row.aqi?.color }"></span>
                {{ scope.row.aqi?.chineseExplain }}
              </div>
            </template>
          </el-table-column>

          <el-table-column label="所在地区" width="180">
            <template #default="scope">
              <div class="region-text">
                <span class="province">{{ scope.row.gridProvince?.provinceName }}</span>
                <span class="city">{{ scope.row.gridCity?.cityName }}</span>
              </div>
            </template>
          </el-table-column>

          <el-table-column label="反馈日期" width="130">
            <template #default="scope">
              <span class="date-text">{{ scope.row.afDate }}</span>
            </template>
          </el-table-column>

          <el-table-column label="详细地址" min-width="180" show-overflow-tooltip>
            <template #default="scope">
              <span class="address-text">{{ scope.row.address }}</span>
            </template>
          </el-table-column>

          <el-table-column label="操作" width="130" align="center" fixed="right">
            <template #default="scope">
              <el-button
                type="primary"
                size="small"
                class="action-btn"
                @click="toFeedbackInfo(scope.row.afId)"
              >
                <el-icon><ArrowRight /></el-icon>
                <span>去检测</span>
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, inject, onMounted } from "vue";
import { useRouter } from "vue-router";
import { SwitchButton, Refresh, Monitor, ArrowRight } from "@element-plus/icons-vue";
import { getSessionStorage, removeSessionStorage } from "../common.js";

const router = useRouter();
const axios = inject("axios");

const aqiFeedbackArr = ref([]);
const loading = ref(false);

const gridMember = getSessionStorage('gridMember');

const loadFeedbackList = () => {
  loading.value = true;
  axios
    .post("aqiFeedback/listAqiFeedbackByGmId", { gmId: gridMember.gmId, state: 1 })
    .then((response) => {
      aqiFeedbackArr.value = response.data;
    })
    .catch((error) => {
      alert(error.message || "获取反馈列表失败！");
    })
    .finally(() => {
      loading.value = false;
    });
};

const toFeedbackInfo = (afId) => {
  router.push(`/feedbackInfo?afId=${afId}`);
};

const logout = () => {
  removeSessionStorage("gridMember");
  router.push("/login");
};

onMounted(() => {
  loadFeedbackList();
});
</script>

<style scoped>
/* 页面容器 */
.page-container {
  min-height: 100vh;
  background: linear-gradient(180deg, #f0f4f8 0%, #f7f9fc 100%);
}

/* ========== 顶部导航 ========== */
.top-header {
  height: 60px;
  padding: 0 32px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(90deg, #1e293b 0%, #334155 100%);
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.header-left {
  display: flex;
  align-items: center;
  gap: 14px;
}

.logo-icon {
  width: 36px;
  height: 36px;
  border-radius: 8px;
  background: linear-gradient(135deg, #3b82f6, #60a5fa);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  box-shadow: 0 2px 8px rgba(59, 130, 246, 0.4);
}

.header-title {
  font-size: 17px;
  font-weight: 600;
  color: #ffffff;
  letter-spacing: 0.5px;
}

.header-subtitle {
  font-size: 14px;
  color: #94a3b8;
  font-weight: 400;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 8px;
}

.icon-btn {
  color: #cbd5e1;
  transition: all 0.25s ease;
}
.icon-btn:hover {
  color: #ffffff;
  background: rgba(255, 255, 255, 0.1);
}

/* ========== 内容区 ========== */
.content-wrapper {
  padding: 24px 32px;
  max-width: 1100px;
  margin: 0 auto;
}

/* 数据概览条 */
.overview-bar {
  background: #ffffff;
  border-radius: 12px;
  padding: 20px 28px;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 32px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.04);
}

.overview-item {
  display: flex;
  align-items: baseline;
  gap: 8px;
}

.overview-label {
  font-size: 14px;
  color: #64748b;
}

.overview-value {
  font-size: 26px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1;
}

.overview-unit {
  font-size: 13px;
  color: #94a3b8;
}

.name-text {
  font-size: 18px;
  font-weight: 600;
  color: #3b82f6;
}

.overview-divider {
  width: 1px;
  height: 32px;
  background: #e2e8f0;
}

/* ========== 表格卡片 ========== */
.table-card {
  background: #ffffff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.06);
  transition: box-shadow 0.3s ease;
}
.table-card:hover {
  box-shadow: 0 6px 28px rgba(0, 0, 0, 0.08);
}

.card-header {
  padding: 18px 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-bottom: 1px solid #f1f5f9;
}

.card-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

.title-bar {
  width: 4px;
  height: 18px;
  border-radius: 2px;
  background: linear-gradient(180deg, #3b82f6, #60a5fa);
}

.card-tip {
  font-size: 13px;
  color: #94a3b8;
}

/* ========== 表格样式 ========== */
.feedback-table {
  font-size: 14px;
}

.feedback-table :deep(.el-table__header th) {
  background: #f8fafc;
  color: #475569;
  font-weight: 500;
  font-size: 13px;
  border-bottom: 1px solid #e2e8f0;
}

.feedback-table :deep(.el-table__row) {
  transition: all 0.2s ease;
}

.feedback-table :deep(.el-table__row:hover > td) {
  background-color: #f8fafc !important;
}

.feedback-table :deep(.el-table td) {
  border-bottom: 1px solid #f1f5f9;
}

/* 序号 */
.index-num {
  display: inline-block;
  width: 26px;
  height: 26px;
  line-height: 26px;
  text-align: center;
  border-radius: 6px;
  background: #f1f5f9;
  color: #64748b;
  font-size: 13px;
  font-weight: 500;
}

/* AQI等级徽章 */
.aqi-badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 500;
}

.badge-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
}

/* 地区文字 */
.region-text {
  display: flex;
  align-items: center;
  gap: 6px;
}

.province {
  color: #1e293b;
  font-weight: 500;
}

.city {
  color: #64748b;
  font-size: 13px;
}

/* 日期文字 */
.date-text {
  color: #475569;
  font-family: 'Monaco', 'Consolas', monospace;
  font-size: 13px;
}

/* 地址文字 */
.address-text {
  color: #334155;
}

/* 操作按钮 */
.action-btn {
  border-radius: 6px;
  padding: 0 14px;
  font-weight: 500;
  transition: all 0.25s ease;
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.action-btn:hover {
  transform: translateX(2px);
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.35);
}
</style>