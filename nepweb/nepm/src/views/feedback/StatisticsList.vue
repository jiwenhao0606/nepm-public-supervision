<template>
  <div class="page-container">
    <!-- 页面标题栏 -->
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">确认AQI数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>确认AQI数据列表</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">确认AQI数据列表</h2>
      </div>
    </div>

    <!-- 筛选条件卡片 -->
    <div class="filter-card">
      <div class="card-title">
        <el-icon><Search /></el-icon>
        <span>筛选条件</span>
      </div>
      <el-form
        :inline="true"
        :model="queryForm"
        size="default"
        class="filter-form"
      >
        <el-form-item label="省区域">
          <el-select
            v-model="queryForm.provinceId"
            @change="changeProvince"
            style="width: 150px"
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
          <el-select v-model="queryForm.cityId" style="width: 150px" placeholder="选择城市">
            <el-option
              :label="city.cityName"
              :value="city.cityId"
              v-for="city in cityArr"
              :key="city.cityId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="确认日期">
          <el-date-picker
            v-model="queryForm.confirmDate"
            type="date"
            style="width: 150px"
            placeholder="选择日期"
            format="YYYY/MM/DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item class="filter-actions">
          <el-button plain type="danger" @click="clear">
            <el-icon><Refresh /></el-icon>
            清空
          </el-button>
          <el-button type="primary" @click="query">
            <el-icon><Search /></el-icon>
            查询
          </el-button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 数据表格卡片 -->
    <div class="data-card">
      <div class="card-title">
        <el-icon><List /></el-icon>
        <span>数据列表</span>
        <span class="data-count">共 {{ pageResponseDto.totalRow || 0 }} 条记录</span>
      </div>
      <el-table
        :data="pageResponseDto.list"
        style="width: 100%"
        :cell-style="{ padding: '8px' }"
        empty-text="暂无数据"
        v-loading="!pageResponseDto.list"
      >
        <el-table-column prop="id" label="编号" width="80" />
        <el-table-column label="所在省" min-width="90">
          <template #default="scope">{{ scope.row.gridProvince?.provinceName || '-' }}</template>
        </el-table-column>
        <el-table-column label="所在市" min-width="90">
          <template #default="scope">{{ scope.row.gridCity?.cityName || '-' }}</template>
        </el-table-column>
        <el-table-column label="AQI等级" min-width="130">
          <template #default="scope">
            <span class="aqi-badge" :style="{ color: scope.row.aqi?.color, borderColor: scope.row.aqi?.color + '40', background: scope.row.aqi?.color + '10' }">
              {{ scope.row.aqi?.aqiExplain }} ({{ scope.row.aqi?.chineseExplain }})
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="confirmDate" label="确认日期" min-width="110" />
        <el-table-column prop="confirmTime" label="确认时间" min-width="100" />
        <el-table-column label="网格员" min-width="100">
          <template #default="scope">{{ scope.row.gridMember?.gmName || '-' }}</template>
        </el-table-column>
        <el-table-column label="反馈者" min-width="100">
          <template #default="scope">{{ scope.row.supervisor?.realName || '-' }}</template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="detailsEvent(scope.row.id)">
              <el-icon title="查看详情" style="font-size: 18px"><Tickets /></el-icon>
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-wrap">
        <el-pagination
          background
          layout="total, prev, pager, next"
          :total="pageResponseDto.totalRow"
          :page-size="pageResponseDto.maxPageNum"
          v-model:current-page="pageNum"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { Tickets, Search, Refresh, List } from "@element-plus/icons-vue";
import { reactive, ref, inject, watch } from "vue";
import { useMainStore } from "../../store/index.js";
import { useRouter } from "vue-router";

const store = useMainStore();
const router = useRouter();
const axios = inject("axios");

const queryForm = reactive({
  provinceId: 0,
  cityId: 0,
  confirmDate: ''
});

//在分页组件上使用双向绑定pageNum数据，然后监听pageNum
const pageNum = ref(1);
watch(pageNum, (newValue, oldValue) => {
  listStatisticsPage(newValue);
});

const provinceArr = ref([]);
const cityArr = ref([]);
const pageResponseDto = ref({});

//初始化(查询确认AQI列表)
const listStatisticsPage = (pageNum) => {
  let param = {
    provinceId: queryForm.provinceId,
    cityId: queryForm.cityId,
    confirmDate: queryForm.confirmDate,
    pageNum: pageNum,
    maxPageNum: store.maxPageNum,
  };
  axios
    .post("statistics/listStatisticsPage", param)
    .then((response) => {
      pageResponseDto.value = response.data;
      console.log(pageResponseDto.value);
    })
    .catch((error) => {
      console.log(error);
    });
};

//初始化(查询省)
const listGridProvinceAll = () => {
  axios
    .post("gridProvince/listGridProvinceAll")
    .then((response) => {
      provinceArr.value = response.data;
      //默认按照第一个省查询市
      listGridCityByProvinceId(provinceArr.value[0].provinceId);
      provinceArr.value.unshift({
        provinceId: 0,
        provinceName: "-- 全部 --",
      });
    })
    .catch((error) => {
      console.log(error);
    });
};

//初始化(查询市)
const listGridCityByProvinceId = (provinceId) => {
  axios
    .post("gridCity/listGridCityByProvinceId", {
      provinceId: provinceId,
    })
    .then((response) => {
      cityArr.value = response.data;
      cityArr.value.unshift({
        cityId: 0,
        cityName: "-- 全部 --",
      });
    })
    .catch((error) => {
      console.log(error);
    });
};

const init = () => {
  //初始化1：查询省市
  listGridProvinceAll();
  //初始化2：查询确认AQI列表
  listStatisticsPage(1);
};
init();

const clear = () => {
  queryForm.provinceId = 0;
  queryForm.cityId = 0;
  queryForm.confirmDate = '';
};

const query = () => {
  listStatisticsPage(1);
};

const changeProvince = () => {
  listGridCityByProvinceId(queryForm.provinceId);
};

const detailsEvent = (id)=>{
  router.push({path:'/index/statisticsInfo',query:{id: id}});
}
</script>

<style scoped>
/* 全局布局样式在 App.vue 中统一维护 */
</style>