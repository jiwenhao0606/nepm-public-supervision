<template>
  <div class="data-card">
    <div class="card-title">
      <svg viewBox="0 0 24 24" width="18" height="18" fill="currentColor"><path d="M14 2H6c-1.1 0-1.99.9-1.99 2L4 20c0 1.1.89 2 1.99 2H18c1.1 0 2-.9 2-2V8l-6-6zm2 16H8v-2h8v2zm0-4H8v-2h8v2zm-3-5V3.5L18.5 9H13z"/></svg>
      <span>公众监督数据详情</span>
    </div>
    <el-descriptions
      :column="1"
      border
    >
      <template #extra>
        <el-button type="primary" plain @click="back">
          <el-icon><Back /></el-icon>
          返回
        </el-button>
      </template>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">公众监督反馈信息编号</div>
        </template>
        {{aqiFeedback.afId}}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">反馈者信息</div>
        </template>
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.supervisor?.realName}}</el-tag>&nbsp;
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.supervisor?.sex==1?'男':'女'}}</el-tag>&nbsp;
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.supervisor?.birthday}}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">反馈者联系电话</div>
        </template>
        {{aqiFeedback.telId}}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">反馈信息所在地址</div>
        </template>
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.gridProvince?.provinceName}}</el-tag>&nbsp;
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.gridCity?.cityName}}</el-tag>&nbsp;
        <el-tag size="small" type="info" effect="plain">{{aqiFeedback.address}}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">反馈信息描述</div>
        </template>
        {{aqiFeedback.information}}
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">预估等级</div>
        </template>
        <el-tag size="small" type="warning" effect="plain">{{aqiFeedback.aqi?.chineseExplain}}级</el-tag>&nbsp;
        <el-tag size="small" type="warning" effect="plain">{{aqiFeedback.aqi?.aqiExplain}}</el-tag>&nbsp;
      </el-descriptions-item>
      <el-descriptions-item>
        <template #label>
          <div class="cell-item">反馈日期时间</div>
        </template>
        <el-tag size="small" type="success" effect="plain">{{aqiFeedback.afDate}}</el-tag>&nbsp;
        <el-tag size="small" type="success" effect="plain">{{aqiFeedback.afTime}}</el-tag>&nbsp;
      </el-descriptions-item>
    </el-descriptions>
    <el-alert
      class="assign-alert"
      :title="aqiFeedback.gridMember?.gmName
        ? '已指派网格员：'+aqiFeedback.gridMember.gmName+'（电话号码：'+aqiFeedback.gridMember.tel+'）'
        : '该反馈已指派网格员'"
      type="success"
      center
      show-icon
      v-if="aqiFeedback.state==1" />
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { useRouter, useRoute } from "vue-router";
import { Back } from "@element-plus/icons-vue";

const route = useRoute();
const router = useRouter();
const axios = inject('axios');

const aqiFeedback = ref({
  supervisor:{},
  gridProvince: {},
  gridCity: {},
  aqi: {},
  gridMember: {}
});

const init = ()=>{
  axios
    .post("aqiFeedback/getAqiFeedbackById", {
      afId: route.query.afId
    })
    .then((response) => {
      aqiFeedback.value = response.data;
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
.card-title svg {
  color: var(--wb-primary);
}
:deep(.el-descriptions__extra) {
  margin-bottom: 8px;
}
:deep(.el-descriptions__extra .el-button) {
  border-radius: 8px;
  padding: 0 16px;
  height: 34px;
}
:deep(.el-descriptions__extra .el-icon) {
  margin-right: 4px;
}
.assign-alert {
  margin-top: 16px;
  border-radius: 10px;
  border: none;
}
</style>
