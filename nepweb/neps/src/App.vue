<template>
  <router-view/>
</template>

<script setup>
import axios from 'axios';
import { provide } from 'vue';

axios.defaults.baseURL = 'http://localhost:8080/nepm/';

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

provide('axios', axios);
</script>

<style>
/********************** CSS重置 *********************/
html, body, div, span, h1, h2, h3, h4, h5, h6, ul, ol, li, p {
  margin: 0;
  padding: 0;
}
html, body, #app {
  width: 100%;
  height: 100%;
  font-family: "Microsoft YaHei", "PingFang SC", -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
  background-color: #f0f4f0;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
ul, ol { list-style: none; }
a { text-decoration: none; }

/* 全局滚动条 */
::-webkit-scrollbar { width: 6px; height: 6px; }
::-webkit-scrollbar-track { background: transparent; }
::-webkit-scrollbar-thumb { background: #cbd5e1; border-radius: 3px; }
::-webkit-scrollbar-thumb:hover { background: #94a3b8; }

/* 设计系统 */
:root {
  --eps-primary: #43a047;
  --eps-primary-dark: #2e7d32;
  --eps-primary-light: #66bb6a;
  --eps-primary-soft: #e8f5e9;
  --eps-accent: #1b5e20;
  --eps-bg: #f0f4f0;
  --eps-card-bg: #ffffff;
  --eps-text: #1e293b;
  --eps-text-secondary: #64748b;
  --eps-text-light: #94a3b8;
  --eps-border: #e2e8f0;
  --eps-shadow: 0 1px 3px rgba(0,0,0,0.06), 0 1px 2px rgba(0,0,0,0.04);
  --eps-shadow-md: 0 4px 14px rgba(0,0,0,0.08);
  --eps-radius: 16px;
  --eps-radius-sm: 10px;

  --el-color-primary: #43a047;
  --el-color-primary-light-3: #66bb6a;
  --el-color-primary-light-5: #81c784;
  --el-color-primary-light-7: #a5d6a7;
  --el-color-primary-light-9: #e8f5e9;
  --el-color-primary-dark-2: #388e3c;
  --el-color-success: #43a047;
  --el-color-warning: #f9a825;
  --el-color-danger: #ef5350;
  --el-color-info: #78909c;
  --el-border-radius-base: 10px;
  --el-border-radius-small: 8px;
  --el-border-color: #e2e8f0;
}

/* Element Plus 全局微调 */
.el-card {
  border-radius: 16px !important;
  border: 1px solid var(--eps-border) !important;
  box-shadow: var(--eps-shadow) !important;
}
.el-button--primary {
  font-weight: 600;
  border-radius: 10px !important;
  box-shadow: 0 4px 14px rgba(67,160,71,0.35);
  letter-spacing: 1px;
}
.el-button--primary:hover {
  box-shadow: 0 6px 20px rgba(67,160,71,0.45);
}
.el-button--primary:active {
  box-shadow: 0 2px 8px rgba(67,160,71,0.3);
}
.el-input__wrapper {
  border-radius: 10px !important;
}
.el-select__wrapper {
  border-radius: 10px !important;
}
.el-table th.el-table__cell {
  font-weight: 600;
  background-color: #f8fafc !important;
}
</style>
