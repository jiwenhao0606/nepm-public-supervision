<template>
  <div class="page-container">
    <!-- 页面标题栏 -->
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">公众监督数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>公众监督数据列表</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">公众监督数据列表</h2>
      </div>
      <div class="header-extra">
        <span class="status-pill" :class="queryForm.state=='0'?'status-pending':'status-done'">
          {{ queryForm.state=='0'?'未指派':'已指派' }}
        </span>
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
        <el-form-item label="预估等级">
          <el-select v-model="queryForm.estimatedGrade" style="width: 130px" placeholder="选择等级">
            <el-option
              :label="aqi.chineseExplain"
              :value="aqi.aqiId"
              v-for="aqi in aqiArr"
              :key="aqi.aqiId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="反馈日期">
          <el-date-picker
            v-model="queryForm.afDate"
            type="date"
            style="width: 150px"
            placeholder="选择日期"
            format="YYYY/MM/DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="反馈状态">
          <el-radio-group v-model="queryForm.state">
            <el-radio-button label="0">未指派</el-radio-button>
            <el-radio-button label="1">已指派</el-radio-button>
          </el-radio-group>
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
        <el-table-column prop="afId" label="编号" width="80" />
        <el-table-column label="反馈者姓名" min-width="110">
          <template #default="scope">{{ scope.row.supervisor?.realName || '-' }}</template>
        </el-table-column>
        <el-table-column label="所在省" min-width="90">
          <template #default="scope">{{ scope.row.gridProvince?.provinceName || '-' }}</template>
        </el-table-column>
        <el-table-column label="所在市" min-width="90">
          <template #default="scope">{{ scope.row.gridCity?.cityName || '-' }}</template>
        </el-table-column>
        <el-table-column prop="estimatedGrade" label="预估污染等级" min-width="130">
          <template #default="scope">
            <span class="aqi-badge" :style="{ color: scope.row.aqi?.color, borderColor: scope.row.aqi?.color + '40', background: scope.row.aqi?.color + '10' }">
              {{ scope.row.aqi?.aqiExplain }} ({{ scope.row.aqi?.chineseExplain }})
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="afDate" label="反馈日期" min-width="110" />
        <el-table-column prop="afTime" label="反馈时间" min-width="100" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="detailsEvent(scope.row.afId)">
              <el-icon title="查看详情" style="font-size: 18px"><Tickets /></el-icon>
            </el-button>
            <el-button link :type="queryForm.state=='0'?'warning':'danger'" size="small" @click="assignEvent(scope.row)">
              <el-icon :title="queryForm.state=='0'?'指派网格员':'重新指派'" style="font-size: 18px">
                <Pointer v-if="queryForm.state=='0'" />
                <Edit v-else />
              </el-icon>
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
import { Tickets, Pointer, Edit, Search, Refresh, List } from "@element-plus/icons-vue";
import { reactive, ref, inject, watch } from "vue";
import { useMainStore } from "../../store/index.js";
import { useRouter } from "vue-router";

const store = useMainStore();
const router = useRouter();
const axios = inject("axios");

const queryForm = reactive({
  provinceId: 0,
  cityId: 0,
  estimatedGrade: 0,
  afDate: "",
  state: "0",
});

//在分页组件上使用双向绑定pageNum数据，然后监听pageNum
const pageNum = ref(1);
watch(pageNum, (newValue, oldValue) => {
  listAqiFeedbackPage(newValue);
});

const provinceArr = ref([]);
const cityArr = ref([]);
const aqiArr = ref([]);
const pageResponseDto = ref({});

//初始化(查询反馈列表)
const listAqiFeedbackPage = (pageNum) => {
  let param = {
    provinceId: queryForm.provinceId,
    cityId: queryForm.cityId,
    estimatedGrade: queryForm.estimatedGrade,
    afDate: queryForm.afDate,
    state: queryForm.state,
    pageNum: pageNum,
    maxPageNum: store.maxPageNum,
  };
  axios
    .post("aqiFeedback/listAqiFeedbackPage", param)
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

//初始化(查询aqi)
const listAqiAll = () => {
  axios
    .post("aqi/listAqiAll")
    .then((response) => {
      aqiArr.value = response.data;
      aqiArr.value.unshift({
        aqiId: 0,
        chineseExplain: "-- 全部 --",
      });
    })
    .catch((error) => {
      console.log(error);
    });
};

const init = () => {
  //初始化1：查询省市
  listGridProvinceAll();
  //初始化2：查询aqi
  listAqiAll();
  //初始化3：查询反馈列表
  listAqiFeedbackPage(1);
};
init();

const clear = () => {
  queryForm.provinceId = 0;
  queryForm.cityId = 0;
  queryForm.estimatedGrade = 0;
  queryForm.afDate = '';
  queryForm.state = '0';
};

const query = () => {
  listAqiFeedbackPage(1);
};

const changeProvince = () => {
  listGridCityByProvinceId(queryForm.provinceId);
};

const detailsEvent = (afId)=>{
  router.push({path:'/index/feedbackInfo',query:{afId: afId}});
}

const assignEvent = (af)=>{
  router.push({path:'/index/assignFeedback',query:{afId: af.afId,provinceId:af.provinceId,cityId:af.cityId}});
}
</script>

<style scoped>
.status-pill {
  padding: 6px 16px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
}
.status-pending {
  background: #fff7ed;
  color: #f97316;
}
.status-done {
  background: #f0fdf4;
  color: #22c55e;
}
</style>