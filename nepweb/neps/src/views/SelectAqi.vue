<template>
  <div class="aqi-page">
    <!-- 顶部导航 -->
    <header class="page-header">
      <div class="header-left">
        <el-button text @click="router.push('/selectGrid')">
          <el-icon :size="18"><ArrowLeft /></el-icon>
        </el-button>
        <h2 class="header-title">填写反馈</h2>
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

    <!-- 主内容 -->
    <main class="page-body">
      <!-- 位置摘要 -->
      <section class="location-bar">
        <div class="location-icon">
          <el-icon :size="20"><Location /></el-icon>
        </div>
        <div class="location-info">
          <span class="location-label">当前位置</span>
          <span class="location-value">{{ route.query.address || '未选择地址' }}</span>
        </div>
        <el-button text @click="router.push('/selectGrid')" class="location-change">
          修改
        </el-button>
      </section>

      <!-- AQI 等级选择（核心操作前置） -->
      <section class="content-card aqi-selector-card">
        <div class="card-heading compact">
          <span>请选择预估的 AQI 等级</span>
        </div>
        <div class="aqi-grid">
          <div
            v-for="aqi in aqiArr"
            :key="aqi.aqiId"
            class="aqi-level-card"
            :class="{ active: aqiId === aqi.aqiId }"
            :style="{ '--aqi-color': aqi.color, '--aqi-bg': aqi.color + '12' }"
            @click="aqiId = aqi.aqiId"
          >
            <div class="aqi-level-dot" :style="{ backgroundColor: aqi.color }"></div>
            <div class="aqi-level-name">{{ aqi.chineseExplain }}</div>
            <div class="aqi-level-desc">{{ aqi.aqiExplain }}</div>
          </div>
        </div>
      </section>

      <!-- 反馈信息 + 提交 -->
      <section class="content-card feedback-card">
        <div class="card-heading compact">
          <span>反馈信息</span>
          <span class="selected-aqi-preview" v-if="selectedAqi">
            已选：
            <span class="aqi-dot-small" :style="{ backgroundColor: selectedAqi.color }"></span>
            {{ selectedAqi.chineseExplain }}
          </span>
        </div>
        <div class="feedback-body">
          <el-input
            v-model="information"
            type="textarea"
            :rows="4"
            placeholder="请详细描述您观察到的环境情况，例如气味、烟尘、能见度、排放来源等..."
            maxlength="500"
            show-word-limit
            class="feedback-textarea"
          />
          <el-button type="primary" size="large" class="submit-btn" @click="add" :loading="submitting">
            提 交 反 馈
          </el-button>
        </div>
      </section>

      <!-- 底部双栏：AI 智能体 + AQI 参考 -->
      <section class="bottom-grid">
        <!-- AI 智能体 -->
        <div class="content-card ai-card">
          <div class="card-heading compact">
            <span>AI 智能体辅助</span>
            <el-tag v-if="aiResult.suggestedAqiName" type="success" effect="plain" size="small">
              建议：{{ aiResult.suggestedAqiName }}
            </el-tag>
          </div>
          <div class="ai-body">
            <el-input
              v-model="aiPrompt"
              type="textarea"
              :rows="2"
              placeholder="描述现场现象，AI 帮您分析..."
              maxlength="500"
              show-word-limit
              class="ai-input"
            />
            <div class="ai-actions">
              <el-button type="primary" @click="askAi" :loading="aiLoading" size="small">
                <el-icon><MagicStick /></el-icon>
                智能分析
              </el-button>
              <el-button @click="applyAiResult" :disabled="!aiResult.answer" size="small">
                <el-icon><EditPen /></el-icon>
                填入反馈
              </el-button>
            </div>
            <el-alert v-if="aiError" :title="aiError" type="error" show-icon class="ai-error" />
            <div v-if="aiResult.answer" class="ai-result-box">
              {{ aiResult.answer }}
            </div>
          </div>
        </div>

        <!-- AQI 参考表 -->
        <div class="content-card reference-card">
          <div class="card-heading compact">
            <span>AQI 等级参考</span>
          </div>
          <div class="reference-body">
            <div class="reference-row" v-for="aqi in aqiArr" :key="aqi.aqiId">
              <div class="reference-color" :style="{ backgroundColor: aqi.color }"></div>
              <div class="reference-text">
                <div class="reference-level">{{ aqi.chineseExplain }} · {{ aqi.aqiExplain }}</div>
                <div class="reference-impact">{{ aqi.healthImpact }}</div>
              </div>
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>

<script setup>
import { ref, inject, onMounted, computed } from "vue";
import { useRouter, useRoute } from "vue-router";
import { ArrowLeft, Grid, SwitchButton, MagicStick, EditPen, Location } from "@element-plus/icons-vue";
import { getSessionStorage, getCurDate, getCurTime, removeSessionStorage } from "../common.js";

const router = useRouter();
const route = useRoute();
const axios = inject("axios");

const aqiArr = ref([]);
const aqiId = ref(0);
const information = ref("");
const submitting = ref(false);
const aiPrompt = ref("");
const aiLoading = ref(false);
const aiResult = ref({});
const aiError = ref("");
const supervisor = getSessionStorage('supervisor');

const selectedAqi = computed(() => {
  return aqiArr.value.find((aqi) => Number(aqi.aqiId) === Number(aqiId.value));
});

const loadAqiList = () => {
  axios
    .post("aqi/listAqiAll")
    .then((response) => {
      aqiArr.value = response.data;
      if (aqiArr.value.length > 0) {
        aqiId.value = aqiArr.value[0].aqiId;
      }
    })
    .catch((error) => {
      alert(error.message || '获取AQI列表失败！');
    });
};

const askAi = () => {
  const description = aiPrompt.value.trim() || information.value.trim();
  if (!description) {
    aiError.value = "请先填写现场描述或反馈信息！";
    return;
  }

  const selected = selectedAqi.value;
  aiLoading.value = true;
  aiError.value = "";
  aiResult.value = {};

  axios
    .post("ai/analyzeAqi", {
      address: route.query.address || "",
      information: description,
      selectedAqiId: aqiId.value,
      selectedAqiName: selected ? selected.chineseExplain : ""
    })
    .then((response) => {
      aiResult.value = response.data || {};
      if (!aiResult.value.answer && aiResult.value.feedbackText) {
        aiResult.value.answer = aiResult.value.feedbackText;
      }
    })
    .catch((error) => {
      aiError.value = error.message || "AI智能体分析失败！";
    })
    .finally(() => {
      aiLoading.value = false;
    });
};

const applyAiResult = () => {
  const suggestedAqiId = Number(aiResult.value.suggestedAqiId);
  if (suggestedAqiId > 0) {
    aqiId.value = suggestedAqiId;
  }
  information.value = aiResult.value.feedbackText || aiResult.value.answer || information.value;
};

const add = () => {
  if (!information.value.trim()) {
    alert("反馈信息不能为空！");
    return;
  }

  let param = {
    telId: supervisor.telId,
    provinceId: route.query.provinceId,
    cityId: route.query.cityId,
    address: route.query.address,
    information: information.value,
    estimatedGrade: aqiId.value,
    afDate: getCurDate(),
    afTime: getCurTime(),
    state: 0
  };

  submitting.value = true;
  axios
    .post("aqiFeedback/saveAqiFeedback", param)
    .then((response) => {
      if (response.data && response.data.afId) {
        router.push('/feedbackList');
      } else {
        alert('提交反馈信息失败！');
      }
    })
    .catch((error) => {
      alert(error.message || '提交反馈信息失败！');
    })
    .finally(() => {
      submitting.value = false;
    });
};

const logout = () => {
  removeSessionStorage("supervisor");
  router.push("/login");
};

onMounted(() => {
  loadAqiList();
});
</script>

<style scoped>
.aqi-page {
  min-height: 100vh;
  background: #f0f4f0;
  display: flex;
  flex-direction: column;
}

/* Header */
.page-header {
  background: #ffffff;
  padding: 0 20px;
  height: 56px;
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
.header-title {
  font-size: 18px;
  font-weight: 700;
  color: #1b5e20;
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
  padding: 16px;
  max-width: 900px;
  margin: 0 auto;
  width: 100%;
  box-sizing: border-box;
}

/* Location Bar */
.location-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  background: linear-gradient(135deg, #e8f5e9, #f1f8e9);
  border: 1px solid #c8e6c9;
  border-radius: 14px;
  padding: 14px 18px;
  margin-bottom: 16px;
}
.location-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: #43a047;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}
.location-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 2px;
  min-width: 0;
}
.location-label {
  font-size: 12px;
  color: #689f63;
}
.location-value {
  font-size: 14px;
  font-weight: 600;
  color: #1b5e20;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.location-change {
  color: #43a047;
  font-size: 13px;
  font-weight: 500;
}
.location-change:hover {
  color: #2e7d32;
}

/* Cards */
.content-card {
  background: #ffffff;
  border-radius: 16px;
  border: 1px solid var(--eps-border);
  box-shadow: var(--eps-shadow);
  margin-bottom: 16px;
  overflow: hidden;
}
.card-heading {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
  padding: 14px 18px;
  font-size: 15px;
  font-weight: 700;
  color: #1b5e20;
  border-bottom: 1px solid #e8f5e9;
  background: #fafff5;
}
.card-heading.compact {
  padding: 12px 16px;
  font-size: 14px;
}

/* AQI Grid Selector */
.aqi-selector-card {
  margin-bottom: 16px;
}
.aqi-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
  padding: 16px;
}
.aqi-level-card {
  position: relative;
  background: var(--aqi-bg);
  border: 2px solid transparent;
  border-radius: 14px;
  padding: 16px 12px;
  text-align: center;
  cursor: pointer;
  transition: all 0.25s ease;
  box-shadow: 0 2px 6px rgba(0,0,0,0.04);
}
.aqi-level-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 14px rgba(0,0,0,0.08);
}
.aqi-level-card.active {
  border-color: var(--aqi-color);
  background: #ffffff;
  box-shadow: 0 0 0 4px var(--aqi-bg), 0 6px 16px rgba(0,0,0,0.08);
}
.aqi-level-dot {
  width: 22px;
  height: 22px;
  border-radius: 50%;
  margin: 0 auto 10px;
  box-shadow: 0 2px 6px rgba(0,0,0,0.12);
}
.aqi-level-name {
  font-size: 16px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 4px;
}
.aqi-level-desc {
  font-size: 12px;
  color: #64748b;
  line-height: 1.4;
}

/* Feedback Card */
.feedback-card {
  margin-bottom: 16px;
}
.selected-aqi-preview {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  font-weight: 500;
  color: #2e7d32;
}
.aqi-dot-small {
  width: 12px;
  height: 12px;
  border-radius: 50%;
}
.feedback-body {
  padding: 16px;
}
.feedback-textarea :deep(.el-textarea__inner) {
  border-radius: 12px;
  font-size: 14px;
  line-height: 1.7;
  border: 1px solid #c8e6c9;
  transition: all 0.3s;
  resize: vertical;
  padding: 14px;
}
.feedback-textarea :deep(.el-textarea__inner:focus) {
  border-color: #66bb6a;
  box-shadow: 0 0 0 3px rgba(102,187,106,0.12);
}
.feedback-textarea :deep(.el-input__count) {
  background: transparent;
  color: #94a3b8;
}
.submit-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  letter-spacing: 4px;
  margin-top: 16px;
}

/* Bottom Grid */
.bottom-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}
.bottom-grid .content-card {
  margin-bottom: 0;
}

/* AI Card */
.ai-body {
  padding: 14px;
}
.ai-input :deep(.el-textarea__inner) {
  border-radius: 10px;
  font-size: 13px;
  line-height: 1.6;
  border: 1px solid #c8e6c9;
  resize: vertical;
}
.ai-input :deep(.el-textarea__inner:focus) {
  border-color: #66bb6a;
}
.ai-input :deep(.el-input__count) {
  background: transparent;
  color: #94a3b8;
}
.ai-actions {
  display: flex;
  gap: 8px;
  margin-top: 10px;
  flex-wrap: wrap;
}
.ai-actions .el-button {
  border-radius: 8px;
}
.ai-actions .el-icon {
  margin-right: 3px;
}
.ai-error {
  margin-top: 10px;
  border-radius: 8px;
}
.ai-result-box {
  margin-top: 10px;
  padding: 12px;
  background: #f7fcf9;
  border: 1px solid #c8e6c9;
  border-radius: 10px;
  color: #2d3748;
  line-height: 1.6;
  white-space: pre-wrap;
  font-size: 13px;
  max-height: 160px;
  overflow-y: auto;
}

/* Reference Card */
.reference-body {
  padding: 12px 14px;
  max-height: 320px;
  overflow-y: auto;
}
.reference-row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  padding: 10px 0;
  border-bottom: 1px solid #f1f5f9;
}
.reference-row:last-child {
  border-bottom: none;
}
.reference-color {
  width: 18px;
  height: 18px;
  border-radius: 6px;
  flex-shrink: 0;
  margin-top: 2px;
}
.reference-text {
  flex: 1;
  min-width: 0;
}
.reference-level {
  font-size: 13px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 2px;
}
.reference-impact {
  font-size: 12px;
  color: #64748b;
  line-height: 1.5;
}

/* Responsive */
@media screen and (max-width: 720px) {
  .aqi-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 10px;
    padding: 12px;
  }
  .bottom-grid {
    grid-template-columns: 1fr;
  }
  .page-body {
    padding: 12px;
  }
  .location-bar {
    padding: 12px 14px;
  }
}
@media screen and (max-width: 420px) {
  .aqi-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .aqi-level-card {
    padding: 12px 8px;
  }
  .aqi-level-name {
    font-size: 14px;
  }
  .aqi-level-desc {
    font-size: 11px;
  }
}
</style>
