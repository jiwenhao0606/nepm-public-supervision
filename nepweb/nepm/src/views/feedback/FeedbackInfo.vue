<template>
  <div class="page-container">
    <div class="page-header">
      <div class="header-content">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item>
            <span class="breadcrumb-link">公众监督数据管理</span>
          </el-breadcrumb-item>
          <el-breadcrumb-item>公众监督数据详情</el-breadcrumb-item>
        </el-breadcrumb>
        <h2 class="page-title">公众监督数据详情</h2>
      </div>
    </div>
    <DataDetails></DataDetails>
  </div>
</template>

<script setup>
import DataDetails from '../../components/DataDetails.vue';
</script>

<style scoped>
/* 全局布局样式在 App.vue 中统一维护 */
</style>