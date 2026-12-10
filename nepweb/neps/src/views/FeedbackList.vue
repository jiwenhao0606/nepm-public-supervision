<template>
  <div class="feedback-page">
    <!-- 顶部导航 -->
    <header class="page-header">
      <div class="header-left">
        <el-button text @click="router.push('/selectGrid')">
          <el-icon :size="18"><ArrowLeft /></el-icon>
        </el-button>
        <div class="header-info">
          <h2 class="header-title">历史反馈信息列表</h2>
          <span class="header-count">共 {{ aqiFeedbackArr.length }} 条记录</span>
        </div>
      </div>
      <div class="header-actions">
        <el-tooltip content="选择网格">
          <el-button text circle @click="router.push('/selectGrid')">
            <el-icon :size="18"><Grid /></el-icon>
          </el-button>
        </el-tooltip>
        <el-tooltip content="退出登录">
          <el-button text circle @click="logout">
            <el-icon :size="18"><SwitchButton /></el-icon>
          </el-button>
        </el-tooltip>
      </div>
    </header>

    <!-- 内容区 -->
    <main class="page-body">
      <div class="content-card">
        <div class="card-heading">
          <svg viewBox="0 0 24 24" width="20" height="20" fill="#43a047"><path d="M19 3H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-5 14H7v-2h7v2zm3-4H7v-2h10v2zm0-4H7V7h10v2z"/></svg>
          <span>反馈记录</span>
          <el-tag v-if="aqiFeedbackArr.length" type="success" effect="plain" size="small" class="count-tag">
            {{ aqiFeedbackArr.length }} 条
          </el-tag>
        </div>
        <div class="table-wrap">
          <el-table :data="aqiFeedbackArr" style="width: 100%" border stripe v-loading="loading" empty-text="暂无反馈记录">
            <el-table-column label="AQI等级" width="110" align="center">
              <template #default="scope">
                <span class="aqi-badge" :style="{ color: scope.row.aqi?.color, borderColor: scope.row.aqi?.color + '40', background: scope.row.aqi?.color + '12' }">
                  {{ scope.row.aqi?.chineseExplain }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="反馈时间" width="180">
              <template #default="scope">
                <span class="time-cell">{{ scope.row.afDate }} {{ scope.row.afTime }}</span>
              </template>
            </el-table-column>
            <el-table-column label="所在省" width="100">
              <template #default="scope">
                <span class="text-cell">{{ scope.row.gridProvince?.provinceName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="所在市" width="100">
              <template #default="scope">
                <span class="text-cell">{{ scope.row.gridCity?.cityName }}</span>
              </template>
            </el-table-column>
            <el-table-column label="地址" min-width="150">
              <template #default="scope">
                <span class="text-cell">{{ scope.row.address }}</span>
              </template>
            </el-table-column>
            <el-table-column label="反馈信息" min-width="200">
              <template #default="scope">
                <el-popover placement="left" :width="320" trigger="click">
                  <template #reference>
                    <el-link type="primary" :underline="false" class="info-link">
                      {{ scope.row.information?.substring(0, 20) }}{{ scope.row.information?.length > 20 ? '...' : '' }}
                    </el-link>
                  </template>
                  <div class="info-popover">
                    <div class="popover-title">反馈详情</div>
                    <div class="popover-body">{{ scope.row.information }}</div>
                  </div>
                </el-popover>
              </template>
            </el-table-column>
            <el-table-column label="状态" width="80" align="center">
              <template #default="scope">
                <el-tag v-if="scope.row.state==1" type="success" effect="plain" size="small">已指派</el-tag>
                <el-tag v-else type="info" effect="plain" size="small">未指派</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, inject, onMounted } from "vue";
import { useRouter } from "vue-router";
import { ArrowLeft, Grid, SwitchButton } from "@element-plus/icons-vue";
import { getSessionStorage, removeSessionStorage } from "../common.js";

const router = useRouter();
const axios = inject("axios");

const aqiFeedbackArr = ref([]);
const loading = ref(false);

const supervisor = getSessionStorage('supervisor');

const loadFeedbackList = () => {
  loading.value = true;
  axios
    .post("aqiFeedback/listAqiFeedbackByTelId", { telId: supervisor.telId })
    .then((response) => {
      aqiFeedbackArr.value = response.data;
    })
    .catch((error) => {
      alert(error.message || '获取反馈列表失败！');
    })
    .finally(() => {
      loading.value = false;
    });
};

const logout = () => {
  removeSessionStorage("supervisor");
  router.push("/login");
};

onMounted(() => {
  loadFeedbackList();
});
</script>

<style scoped>
.feedback-page {
  min-height: 100vh;
  background: #f0f4f0;
  display: flex;
  flex-direction: column;
}

/* Header */
.page-header {
  background: #ffffff;
  padding: 0 24px;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  box-shadow: 0 1px 4px rgba(0,0,0,0.04);
  border-bottom: 1px solid var(--eps-border);
  position: sticky;
  top: 0;
  z-index: 10;
}
.header-left {
  display: flex;
  align-items: center;
  gap: 10px;
}
.header-left :deep(.el-button) {
  color: #2e7d32;
}
.header-info {
  display: flex;
  flex-direction: column;
  gap: 1px;
}
.header-title {
  font-size: 18px;
  font-weight: 700;
  color: #1b5e20;
}
.header-count {
  font-size: 11px;
  color: #94a3b8;
}
.header-actions {
  display: flex;
  align-items: center;
  gap: 4px;
}
.header-actions :deep(.el-button) {
  color: #64748b;
}
.header-actions :deep(.el-button:hover) {
  color: #2e7d32;
}

/* Content */
.page-body {
  flex: 1;
  padding: 20px;
  max-width: 1000px;
  margin: 0 auto;
  width: 100%;
  box-sizing: border-box;
}

.content-card {
  background: #ffffff;
  border-radius: 16px;
  border: 1px solid var(--eps-border);
  box-shadow: var(--eps-shadow);
  overflow: hidden;
}

.card-heading {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 16px 20px;
  font-size: 15px;
  font-weight: 700;
  color: #1b5e20;
  border-bottom: 1px solid #e8f5e9;
  background: #fafff5;
}
.card-heading svg {
  flex-shrink: 0;
}
.count-tag {
  margin-left: auto;
}

.table-wrap {
  padding: 0;
}

/* Table Styling */
:deep(.el-table) {
  border: none !important;
  border-radius: 0 !important;
}
:deep(.el-table th.el-table__cell) {
  background-color: #f8fafc;
  color: #2e7d32;
  font-weight: 600;
  font-size: 13px;
  padding: 12px 0;
}
:deep(.el-table td.el-table__cell) {
  font-size: 13px;
  color: #475569;
  padding: 10px 0;
}
:deep(.el-table--striped .el-table__body tr.el-table__row--striped td.el-table__cell) {
  background-color: #fafcfa;
}
:deep(.el-table__body tr:hover > td.el-table__cell) {
  background-color: #f1f8f0;
}

.aqi-badge {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 3px 12px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
  border: 1px solid;
  white-space: nowrap;
  min-width: 48px;
}

.time-cell {
  font-size: 13px;
  color: #64748b;
}
.text-cell {
  font-size: 13px;
  color: #475569;
}

.info-link {
  font-size: 13px;
  color: #43a047 !important;
  cursor: pointer;
}
.info-popover {
  padding: 4px;
}
.popover-title {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 8px;
  padding-bottom: 6px;
  border-bottom: 1px solid #e2e8f0;
}
.popover-body {
  font-size: 13px;
  line-height: 1.7;
  color: #475569;
  max-height: 200px;
  overflow-y: auto;
  white-space: pre-wrap;
}

/* Responsive */
@media screen and (max-width: 600px) {
  .page-body {
    padding: 12px;
  }
  .content-card {
    border-radius: 12px;
  }
  .card-heading {
    padding: 14px 16px;
  }
}
</style>
