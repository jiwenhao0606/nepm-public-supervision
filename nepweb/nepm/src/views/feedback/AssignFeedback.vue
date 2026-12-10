<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">公众监督数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>指派网格员</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">指派网格员</h2>
      </div>
    </div>

    <DataDetails></DataDetails>

    <div class="assign-card">
      <div class="assign-header">
        <span class="assign-title">网格员指派</span>
        <el-form-item label="是否异地指派" style="margin-bottom: 0;">
          <el-switch v-model="isRemote" />
        </el-form-item>
      </div>

      <!-- 本地指派 -->
      <div v-if="!isRemote" class="assign-body">
        <el-form :inline="true" size="default" class="assign-form">
          <el-form-item label="指派给">
            <el-select v-model="gmIdLocal" style="width: 260px;" placeholder="选择本地网格员">
              <el-option
                :label="gridMember.gmName"
                :value="gridMember.gmId"
                v-for="gridMember in gridMemberLocalArr"
                :key="gridMember.gmId"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-popconfirm
              title="确定要指派吗?"
              confirm-button-text="确定"
              cancel-button-text="取消"
              @confirm="assignEvent"
            >
              <template #reference>
                <el-button type="primary">
                  <el-icon><Position /></el-icon>
                  本地指派
                </el-button>
              </template>
            </el-popconfirm>
          </el-form-item>
        </el-form>
      </div>

      <!-- 异地指派 -->
      <div v-if="isRemote" class="assign-body">
        <el-form :inline="true" size="default" class="assign-form">
          <el-form-item label="省区域">
            <el-select
              v-model="provinceIdNoLocal"
              @change="changeProvince"
              style="width: 170px;"
              placeholder="选择省份"
            >
              <el-option
                :label="province.provinceName"
                :value="province.provinceId"
                v-for="province in provinceArr"
                :key="province.provinceId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="市区域">
            <el-select
              v-model="cityIdNoLocal"
              @change="changeCity"
              style="width: 170px;"
              placeholder="选择城市"
            >
              <el-option
                :label="city.cityName"
                :value="city.cityId"
                v-for="city in cityArr"
                :key="city.cityId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="异地指派给">
            <el-select v-model="gmIdNoLocal" style="width: 260px;" placeholder="选择异地网格员">
              <el-option
                :label="gridMember.gmName"
                :value="gridMember.gmId"
                v-for="gridMember in gridMemberNoLocalArr"
                :key="gridMember.gmId"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-popconfirm
              title="确定要指派吗?"
              confirm-button-text="确定"
              cancel-button-text="取消"
              @confirm="assignEvent"
            >
              <template #reference>
                <el-button type="primary">
                  <el-icon><Position /></el-icon>
                  异地指派
                </el-button>
              </template>
            </el-popconfirm>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import DataDetails from "../../components/DataDetails.vue";
import { ref, inject } from "vue";
import { useRouter, useRoute } from "vue-router";
import { ElMessage } from "element-plus";
import { getCurDate, getCurTime } from "../../common.js";
import { Position } from "@element-plus/icons-vue";

const myElMessage = inject('myElMessage');
const router = useRouter();
const route = useRoute();
const axios = inject("axios");

//Switch开关组件需要的响应数据
const isRemote = ref(false);

//本地指派表单数据（本地的网格员编号、列表）
const gmIdLocal = ref(0);
const gridMemberLocalArr = ref([]);

//异地指派表单数据（异地的网格员编号、列表）
const gmIdNoLocal = ref(0);
const gridMemberNoLocalArr = ref([]);

//省列表和市列表
const provinceArr = ref([]);
const cityArr = ref([]);

//异地指派时需要的省和市
const provinceIdNoLocal = ref(0);
const cityIdNoLocal = ref(0);

const init = () => {
  //初始化1：查询本地网格员
  axios
    .post("gridMember/listGridMemberByProvinceId", {
      provinceId: route.query.provinceId,
      cityId: route.query.cityId,
      state: 0,
    })
    .then((response) => {
      gridMemberLocalArr.value = response.data;
      //只有存在至少一个本地网格员，才能设置第一个为默认
      if (gridMemberLocalArr.value.length > 0) {
        gmIdLocal.value = gridMemberLocalArr.value[0].gmId;
      }
    })
    .catch((error) => {
      console.log(error);
    });

  //初始化2：查询省市
  axios
    .post("gridProvince/listGridProvinceAll")
    .then((response) => {
      provinceArr.value = response.data;
      //设置省下拉列表默认为第一个
      provinceIdNoLocal.value = provinceArr.value[0].provinceId;
      //查询市
      listGridCityByProvinceId();
    })
    .catch((error) => {
      console.log(error);
    });
};
init();

const listGridCityByProvinceId = ()=>{
  axios
    .post("gridCity/listGridCityByProvinceId", {
      provinceId: provinceIdNoLocal.value
    })
    .then((response) => {
      cityArr.value = response.data;
      //设置市下拉列表默认为第一个
      cityIdNoLocal.value = cityArr.value[0].cityId;
      //查询异地网格员
      listGridMemberNoLocal();
    })
    .catch((error) => {
      console.log(error);
    });
}

//查询异地网格员
const listGridMemberNoLocal = ()=>{
  axios
    .post("gridMember/listGridMemberByProvinceId", {
      provinceId: provinceIdNoLocal.value,
      cityId: cityIdNoLocal.value,
      state: 0,
    })
    .then((response) => {
      gridMemberNoLocalArr.value = response.data;
      //只有存在至少一个异地网格员，才能设置第一个为默认
      if (gridMemberNoLocalArr.value.length > 0) {
        gmIdNoLocal.value = gridMemberNoLocalArr.value[0].gmId;
      }else{
        //系统管理员选择的省市也可能没有网格员
        gmIdNoLocal.value = 0;
      }
    })
    .catch((error) => {
      console.log(error);
    });
}

const changeProvince = ()=>{
  listGridCityByProvinceId(provinceIdNoLocal.value);
}

const changeCity = ()=>{
  listGridMemberNoLocal(provinceIdNoLocal.value,cityIdNoLocal.value);
}

const assignEvent = () => {
  let gmId = isRemote.value?gmIdNoLocal.value:gmIdLocal.value;

  if(gmId==0){
    myElMessage('请选择一个网格员！','warning');
    return;
  }

  axios
    .post("aqiFeedback/updateAqiFeedbackAssign", {
      gmId: gmId,
      assignDate: getCurDate(),
      assignTime: getCurTime(),
      state: 1,
      afId: route.query.afId
    })
    .then((response) => {
      if(response.data==1){
        router.push('/index/feedbackList');
      }else{
        myElMessage('指派失败！','error');
      }
    })
    .catch((error) => {
      console.log(error);
    });
};
</script>

<style scoped>
.assign-card {
  margin-top: 16px;
}
.assign-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
  margin-bottom: 18px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f1f5f9;
}
.assign-title {
  font-size: 16px;
  font-weight: 700;
  color: var(--wb-text-main);
  padding-left: 12px;
  border-left: 3px solid var(--wb-primary);
}
.assign-body {
  padding-left: 8px;
}
.assign-form {
  display: flex;
  flex-wrap: wrap;
  gap: 6px 0;
}
:deep(.assign-form .el-form-item) {
  margin-bottom: 12px;
  margin-right: 18px;
}
:deep(.assign-form .el-form-item__label) {
  color: var(--wb-text-secondary);
  font-weight: 500;
  font-size: 13px;
}
:deep(.assign-form .el-select__wrapper),
:deep(.assign-form .el-input__wrapper) {
  border-radius: 8px;
}
:deep(.assign-form .el-button) {
  border-radius: 8px;
  padding: 0 18px;
  height: 34px;
}
:deep(.assign-form .el-button .el-icon) {
  margin-right: 4px;
}
:deep(.assign-header .el-form-item__label) {
  color: var(--wb-text-secondary);
  font-weight: 500;
  font-size: 13px;
}
</style>
