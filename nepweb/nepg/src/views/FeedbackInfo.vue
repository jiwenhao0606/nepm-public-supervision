<template>
  <div style="display: flex; flex-direction: column; min-height: 100vh; background: #f5f7fa;">
    <!-- 头部 -->
    <div style="background: #fff; padding: 0 24px; height: 60px; display: flex; align-items: center; justify-content: space-between; box-shadow: 0 1px 4px rgba(0,0,0,0.08);">
      <div style="display: flex; align-items: center; gap: 12px;">
        <el-button text @click="router.push('/feedbackList')">
          <el-icon :size="18"><ArrowLeft /></el-icon>
        </el-button>
        <span style="font-size: 18px; font-weight: 700; color: #333;">反馈任务详细信息</span>
      </div>
      <el-tooltip content="返回列表">
        <el-button text circle @click="router.push('/feedbackList')">
          <el-icon :size="18"><List /></el-icon>
        </el-button>
      </el-tooltip>
    </div>

    <!-- 内容区 -->
    <div style="flex: 1; padding: 20px; max-width: 900px; margin: 0 auto; width: 100%; box-sizing: border-box;">
      <!-- 反馈详情 -->
      <el-card style="margin-bottom: 20px;">
        <template #header>
          <span style="font-weight: 700;">反馈基本信息</span>
        </template>
        <el-descriptions :column="2" border size="default">
          <el-descriptions-item label="反馈用户">{{ aqiFeedback.supervisor?.realName }} ({{ aqiFeedback.supervisor?.telId }})</el-descriptions-item>
          <el-descriptions-item label="预估等级">
            <el-tag :color="aqiFeedback.aqi?.color" effect="dark" style="border: none;">
              {{ aqiFeedback.aqi?.chineseExplain }} {{ aqiFeedback.aqi?.aqiExplain }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="所在区域">{{ aqiFeedback.gridProvince?.provinceName }} {{ aqiFeedback.gridCity?.cityName }}</el-descriptions-item>
          <el-descriptions-item label="详细地址">{{ aqiFeedback.address }}</el-descriptions-item>
          <el-descriptions-item label="信息描述" :span="2">{{ aqiFeedback.information }}</el-descriptions-item>
        </el-descriptions>
      </el-card>

      <!-- 实测数据录入 -->
      <el-card>
        <template #header>
          <span style="font-weight: 700;">录入实测数据</span>
        </template>
        <el-form label-width="100px" size="default">
          <el-form-item label="SO₂浓度">
            <el-input v-model.number="so2Value" placeholder="请输入SO₂浓度">
              <template #append>μg/m³</template>
            </el-input>
            <el-tag v-if="so2LevelObj" :color="so2LevelObj.color" effect="dark"
              style="margin-left: 12px; border: none; min-width: 72px; text-align: center;">
              {{ so2LevelObj.chineseExplain }}
            </el-tag>
          </el-form-item>
          <el-form-item label="CO浓度">
            <el-input v-model.number="coValue" placeholder="请输入CO浓度">
              <template #append>μg/m³</template>
            </el-input>
            <el-tag v-if="coLevelObj" :color="coLevelObj.color" effect="dark"
              style="margin-left: 12px; border: none; min-width: 72px; text-align: center;">
              {{ coLevelObj.chineseExplain }}
            </el-tag>
          </el-form-item>
          <el-form-item label="PM2.5">
            <el-input v-model.number="spmValue" placeholder="请输入PM2.5浓度">
              <template #append>μg/m³</template>
            </el-input>
            <el-tag v-if="spmLevelObj" :color="spmLevelObj.color" effect="dark"
              style="margin-left: 12px; border: none; min-width: 72px; text-align: center;">
              {{ spmLevelObj.chineseExplain }}
            </el-tag>
          </el-form-item>
        </el-form>

        <!-- 实测AQI综合等级 -->
        <div style="margin: 20px 0 16px 0; padding: 12px 16px; border-radius: 8px; color: #fff; text-align: center; font-size: 16px; font-weight: 700;"
          :style="{ backgroundColor: aqiObj?.color || '#999' }">
          实测 AQI 等级：{{ aqiObj?.chineseExplain }} 级 {{ aqiObj?.aqiExplain }}
        </div>

        <el-button type="primary" size="large" style="width: 100%" @click="submitData" :loading="submitting">
          提 交 实 测 数 据
        </el-button>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, inject, onMounted, computed } from "vue";
import { useRouter, useRoute } from "vue-router";
import { ArrowLeft, List } from "@element-plus/icons-vue";
import { getSessionStorage, getCurDate, getCurTime } from "../common.js";

const router = useRouter();
const route = useRoute();
const axios = inject("axios");

const aqiFeedback = ref({});
const aqiArr = ref([]);
const so2Value = ref("");
const coValue = ref("");
const spmValue = ref("");
const submitting = ref(false);

const gridMember = getSessionStorage('gridMember');

// 根据浓度值计算AQI等级（简化的线性分段逻辑）
const getAqiLevel = (value, thresholds) => {
  const v = parseFloat(value);
  if (isNaN(v) || v < 0) return null;
  for (let i = thresholds.length - 1; i >= 0; i--) {
    if (v >= thresholds[i]) return aqiArr.value[i];
  }
  return aqiArr.value[0];
};

const so2LevelObj = computed(() => getAqiLevel(so2Value.value, [0, 50, 150, 500, 800, 1000]));
const coLevelObj = computed(() => getAqiLevel(coValue.value, [0, 2, 4, 10, 40, 80]));
const spmLevelObj = computed(() => getAqiLevel(spmValue.value, [0, 35, 75, 150, 250, 350]));

const aqiObj = computed(() => {
  if (!aqiArr.value.length) return null;
  const levels = [so2LevelObj.value, coLevelObj.value, spmLevelObj.value].filter(Boolean);
  if (!levels.length) return null;
  return levels.reduce((max, cur) => (cur.aqiId > max.aqiId ? cur : max));
});

const loadData = () => {
  const afId = route.query.afId;
  axios.post("aqiFeedback/getAqiFeedbackById", { afId }).then((res) => {
    aqiFeedback.value = res.data;
  }).catch((err) => {
    alert(err.message || "获取反馈详情失败！");
  });

  axios.post("aqi/listAqiAll").then((res) => {
    aqiArr.value = res.data;
  }).catch((err) => {
    alert(err.message || "获取AQI列表失败！");
  });
};

const submitData = () => {
  if (so2Value.value === "" || coValue.value === "" || spmValue.value === "") {
    alert("请完整填写 SO₂、CO、PM2.5 三项浓度数据！");
    return;
  }
  if (!aqiObj.value) {
    alert("无法计算 AQI 等级，请检查输入数据！");
    return;
  }

  const param = {
    provinceId: aqiFeedback.value.provinceId,
    cityId: aqiFeedback.value.cityId,
    address: aqiFeedback.value.address,
    aqiId: aqiObj.value.aqiId,
    so2Value: parseInt(so2Value.value),
    so2Level: so2LevelObj.value ? so2LevelObj.value.aqiId : null,
    coValue: parseInt(coValue.value),
    coLevel: coLevelObj.value ? coLevelObj.value.aqiId : null,
    spmValue: parseInt(spmValue.value),
    spmLevel: spmLevelObj.value ? spmLevelObj.value.aqiId : null,
    gmId: gridMember.gmId,
    fdId: aqiFeedback.value.telId,
    information: aqiFeedback.value.information,
    confirmDate: getCurDate(),
    confirmTime: getCurTime()
  };

  submitting.value = true;
  axios.post("statistics/saveStatistics", param)
    .then(() => {
      return axios.post("aqiFeedback/updateAqiFeedbackState", { afId: aqiFeedback.value.afId, state: 2 });
    })
    .then(() => {
      alert("实测数据提交成功！");
      router.push("/feedbackList");
    })
    .catch((err) => {
      alert(err.message || "提交失败，请稍后再试！");
    })
    .finally(() => {
      submitting.value = false;
    });
};

onMounted(() => {
  loadData();
});
</script>
