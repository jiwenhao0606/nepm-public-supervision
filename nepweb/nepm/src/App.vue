<template>
  <router-view />
</template>

<script setup>
import axios from "axios";
import { provide } from "vue";
import { ElMessage } from "element-plus";

//设置共通axios基础URL
axios.defaults.baseURL = "http://localhost:8080/nepm/";

//封装共通消息提示框
const myElMessage = (message,type) => {
  ElMessage({
    message: message,
    type: type,
    showClose: true
  });
};

//添加响应拦截器：自动解包后端 ResponseData 包裹 {code, message, result}
axios.interceptors.response.use(
  response => {
    const data = response.data;
    if (data && typeof data === 'object' && 'code' in data && 'result' in data) {
      if (data.code === 200) {
        response.data = data.result;
      } else {
        return Promise.reject(new Error(data.message || '请求失败'));
      }
    }
    return response;
  },
  error => Promise.reject(error)
);

provide("axios", axios);
provide("myElMessage", myElMessage);
</script>

<style>
/********************** CSS重置 *********************/
html,
body,
div,
span,
h1,
h2,
h3,
h4,
h5,
h6,
ul,
ol,
li,
p {
  margin: 0;
  padding: 0;
}
html,
body,
#app {
  width: 100%;
  height: 100%;
  font-family: "Microsoft YaHei", "PingFang SC", -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
  background-color: #f3f6f9;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
ul,
ol {
  list-style: none;
}
a {
  text-decoration: none;
}

/* 全局滚动条 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
::-webkit-scrollbar-track {
  background: transparent;
}
::-webkit-scrollbar-thumb {
  background: #cbd5e1;
  border-radius: 3px;
}
::-webkit-scrollbar-thumb:hover {
  background: #94a3b8;
}

/* 设计系统 — 专业蓝灰 */
:root {
  --wb-primary: #2563eb;
  --wb-primary-light: #3b82f6;
  --wb-primary-dark: #1d4ed8;
  --wb-primary-soft: #eff6ff;
  --wb-danger: #f43f5e;
  --wb-danger-soft: #fff1f2;
  --wb-success: #10b981;
  --wb-warning: #f59e0b;
  --wb-text-main: #1e293b;
  --wb-text-secondary: #64748b;
  --wb-text-tertiary: #94a3b8;
  --wb-border: #e2e8f0;
  --wb-card-bg: #ffffff;
  --wb-page-bg: #f3f6f9;
  --wb-sidebar-bg: #0f172a;
  --wb-sidebar-hover: rgba(255,255,255,0.06);
  --wb-sidebar-active: rgba(59,130,246,0.16);
  --wb-radius: 12px;
  --wb-radius-sm: 8px;
  --wb-shadow: 0 1px 3px rgba(0,0,0,0.04), 0 1px 2px rgba(0,0,0,0.06);
  --wb-shadow-md: 0 4px 6px -1px rgba(0,0,0,0.06), 0 2px 4px -1px rgba(0,0,0,0.04);
  --wb-shadow-lg: 0 10px 15px -3px rgba(0,0,0,0.08), 0 4px 6px -2px rgba(0,0,0,0.04);

  --el-color-primary: #2563eb;
  --el-color-primary-light-3: #3b82f6;
  --el-color-primary-light-5: #60a5fa;
  --el-color-primary-light-7: #93c5fd;
  --el-color-primary-light-9: #eff6ff;
  --el-color-primary-dark-2: #1d4ed8;
  --el-color-success: #10b981;
  --el-color-warning: #f59e0b;
  --el-color-danger: #f43f5e;
  --el-color-info: #64748b;
  --el-border-radius-base: 8px;
  --el-border-radius-small: 6px;
  --el-border-color: #e2e8f0;
}

/* Element Plus 全局微调 */
.el-card {
  border-radius: 12px !important;
  border: 1px solid var(--wb-border) !important;
  box-shadow: var(--wb-shadow) !important;
}
.el-button--primary {
  font-weight: 500;
  border-radius: 8px !important;
  box-shadow: 0 2px 6px rgba(37,99,235,0.22);
}
.el-button--danger {
  font-weight: 500;
  border-radius: 8px !important;
  box-shadow: 0 2px 6px rgba(244,63,94,0.18);
}
.el-button--danger.is-plain {
  background: var(--wb-danger-soft) !important;
  border-color: #fecdd3 !important;
  color: var(--wb-danger) !important;
  box-shadow: none !important;
}
.el-button--danger.is-plain:hover {
  background: #ffe4e6 !important;
  border-color: #fda4af !important;
}
.el-table th.el-table__cell {
  font-weight: 600;
}
.el-pagination.is-background .el-pager li:not(.is-disabled).is-active {
  background-color: var(--wb-primary) !important;
  box-shadow: 0 2px 6px rgba(37,99,235,0.3);
}
.el-pagination.is-background .el-pager li:not(.is-disabled):hover {
  color: var(--wb-primary) !important;
}
.el-pagination.is-background .btn-prev:hover,
.el-pagination.is-background .btn-next:hover {
  color: var(--wb-primary) !important;
}

/* ========== 全局页面布局工具类 ========== */
.page-container {
  padding: 6px;
  max-width: 100%;
}
.page-header {
  background: var(--wb-card-bg);
  border-radius: 12px;
  padding: 18px 24px;
  margin-bottom: 16px;
  box-shadow: var(--wb-shadow);
  border: 1px solid var(--wb-border);
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.page-header .breadcrumb-link {
  color: var(--wb-text-secondary);
  font-weight: 500;
  font-size: 13px;
}
.page-title {
  font-size: 20px;
  font-weight: 700;
  color: var(--wb-text-main);
  margin-top: 8px;
}
.filter-card,
.data-card {
  background: var(--wb-card-bg);
  border-radius: 12px;
  padding: 20px 24px;
  box-shadow: var(--wb-shadow);
  border: 1px solid var(--wb-border);
  margin-bottom: 16px;
}
.card-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 15px;
  font-weight: 700;
  color: var(--wb-text-main);
  margin-bottom: 18px;
}
.card-title .el-icon {
  color: var(--wb-primary);
  font-size: 18px;
}
.data-count {
  margin-left: auto;
  font-size: 12px;
  color: var(--wb-text-secondary);
  font-weight: 400;
  padding: 3px 10px;
  background: #f1f5f9;
  border-radius: 20px;
}
.aqi-badge {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
  border: 1px solid;
  white-space: nowrap;
}

/* 全局表格样式 */
.page-container .el-table {
  border: 1px solid var(--wb-border);
  border-radius: 10px;
  overflow: hidden;
  --el-table-header-bg-color: #f8fafc;
}
.page-container .el-table th.el-table__cell {
  background-color: #f8fafc;
  color: var(--wb-text-main);
  font-weight: 700;
  font-size: 13px;
  padding: 12px 0;
}
.page-container .el-table td.el-table__cell {
  color: var(--wb-text-secondary);
  font-size: 13px;
}
.page-container .el-table--striped .el-table__body tr.el-table__row--striped td.el-table__cell {
  background-color: #fafbfc;
}
.page-container .el-table__body tr:hover > td.el-table__cell {
  background-color: #f1f5f9;
}

/* 筛选表单 */
.filter-form {
  display: flex;
  flex-wrap: wrap;
  gap: 6px 0;
}
.filter-form .el-form-item {
  margin-bottom: 12px;
  margin-right: 18px;
}
.filter-form .el-form-item__label {
  color: var(--wb-text-secondary);
  font-weight: 500;
  font-size: 13px;
}
.filter-form .el-select__wrapper,
.filter-form .el-input__wrapper {
  border-radius: 8px;
}
.filter-actions {
  margin-left: auto;
}
.filter-actions .el-button {
  padding: 0 16px;
  height: 32px;
}
.filter-actions .el-icon {
  margin-right: 4px;
}

/* 分页 */
.pagination-wrap {
  display: flex;
  justify-content: flex-end;
  margin-top: 18px;
  padding-top: 14px;
  border-top: 1px solid var(--wb-border);
}

/* 详情页描述列表 */
.page-container .el-descriptions {
  border-radius: 10px;
  overflow: hidden;
  border: 1px solid var(--wb-border);
}
.page-container .el-descriptions__body {
  background: #ffffff;
}
.page-container .el-descriptions__label {
  color: var(--wb-text-main);
  font-weight: 600;
  background: #f8fafc;
  width: 180px;
}
.page-container .el-descriptions__content {
  color: var(--wb-text-secondary);
  font-size: 13px;
}
</style>
