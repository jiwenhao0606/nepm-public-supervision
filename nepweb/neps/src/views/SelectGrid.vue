<template>
  <div class="grid-wrap">
    <div class="grid-card">
      <div class="card-top">
        <h1 class="card-title">选择网格区域</h1>
        <p class="card-subtitle">请选择您所在的位置信息</p>
      </div>

      <div class="card-body">
        <el-form label-width="80px" size="default">
          <el-form-item label="所在省" required>
            <el-select v-model="provinceId" placeholder="请选择省份" style="width: 100%" @change="changeProvince" clearable>
              <el-option v-for="p in provinceArr" :key="p.provinceId" :label="p.provinceName" :value="p.provinceId" />
            </el-select>
          </el-form-item>
          <el-form-item label="所在市" required>
            <el-select v-model="cityId" placeholder="请先选择省份" style="width: 100%" clearable :disabled="!provinceId">
              <el-option v-for="c in cityArr" :key="c.cityId" :label="c.cityName" :value="c.cityId" />
            </el-select>
          </el-form-item>
          <el-form-item label="地址" required>
            <el-input v-model="address" placeholder="请输入具体地址，如街道、小区、门牌号" clearable />
          </el-form-item>
          <el-form-item label-width="0" class="btn-row">
            <el-button type="primary" class="next-btn" @click="next">
              下一步：选择AQI
              <el-icon><ArrowRight /></el-icon>
            </el-button>
          </el-form-item>
        </el-form>
      </div>

      <div class="card-footer">
        <el-button text @click="toFeedbackList">
          <el-icon><List /></el-icon>
          历史反馈
        </el-button>
        <el-button text @click="logout">
          <el-icon><SwitchButton /></el-icon>
          退出登录
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, inject, onMounted } from "vue";
import { useRouter } from "vue-router";
import { ArrowRight, List, SwitchButton } from "@element-plus/icons-vue";
import { removeSessionStorage } from "../common.js";

const router = useRouter();
const axios = inject("axios");

const provinceArr = ref([]);
const cityArr = ref([]);
const provinceId = ref(null);
const cityId = ref(null);
const address = ref("");

const loadProvinces = () => {
  axios
    .post("gridProvince/listGridProvinceAll")
    .then((response) => {
      provinceArr.value = response.data;
    })
    .catch((error) => {
      alert(error.message || "获取省份列表失败！");
    });
};

const changeProvince = (val) => {
  cityId.value = null;
  if (!val) {
    cityArr.value = [];
    return;
  }
  axios
    .post("gridCity/listGridCityByProvinceId", { provinceId: val })
    .then((response) => {
      cityArr.value = response.data;
    })
    .catch((error) => {
      alert(error.message || "获取城市列表失败！");
    });
};

const next = () => {
  if (!provinceId.value) {
    alert("请选择所在省！");
    return;
  }
  if (!cityId.value) {
    alert("请选择所在市！");
    return;
  }
  if (!address.value.trim()) {
    alert("请输入具体地址！");
    return;
  }
  router.push(`/selectAqi?provinceId=${provinceId.value}&cityId=${cityId.value}&address=${encodeURIComponent(address.value)}`);
};

const toFeedbackList = () => {
  router.push("/feedbackList");
};

const logout = () => {
  removeSessionStorage("supervisor");
  router.push("/login");
};

onMounted(() => {
  loadProvinces();
});
</script>

<style scoped>
.grid-wrap {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #e8f5e9 0%, #f1f8e9 50%, #ffffff 100%);
  display: flex;
  align-items: center;
  justify-content: center;
}

.grid-card {
  width: 480px;
  background: var(--eps-card-bg);
  border-radius: 24px;
  border: 1px solid var(--eps-border);
  box-shadow: var(--eps-shadow-md);
  overflow: hidden;
}

.card-top {
  text-align: center;
  padding: 32px 32px 20px;
  background: linear-gradient(135deg, #e8f5e9, #f1f8e9);
  border-bottom: 1px solid var(--eps-border);
}
.card-top .card-title {
  font-size: 22px;
  font-weight: 700;
  color: #1b5e20;
  letter-spacing: 1px;
}
.card-top .card-subtitle {
  font-size: 13px;
  color: #689f63;
  margin-top: 4px;
}

.card-body {
  padding: 24px 32px;
}
.card-body :deep(.el-form-item) {
  margin-bottom: 18px;
}
.card-body :deep(.el-form-item__label) {
  color: #2e7d32;
  font-weight: 500;
  font-size: 13px;
}
.card-body :deep(.el-select__wrapper),
.card-body :deep(.el-input__wrapper) {
  border-radius: 10px;
}

.btn-row {
  margin-top: 8px;
  margin-bottom: 0 !important;
  width: 100%;
}
.next-btn {
  width: 100%;
  height: 44px;
  font-size: 15px;
  letter-spacing: 2px;
}
.next-btn .el-icon {
  margin-left: 6px;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  padding: 12px 32px;
  background: #f8faf9;
  border-top: 1px solid var(--eps-border);
}
.card-footer :deep(.el-button) {
  color: #689f63;
  font-size: 13px;
}
.card-footer :deep(.el-button:hover) {
  color: #2e7d32;
}
.card-footer .el-icon {
  margin-right: 4px;
}
</style>
