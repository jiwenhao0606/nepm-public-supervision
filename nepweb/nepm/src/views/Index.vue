<template>
  <el-container class="layout-wrap">
    <!-- 顶部头部 -->
    <el-header class="layout-header">
      <div class="header-left">
        <el-icon class="header-logo-icon"><Phone /></el-icon>
        <h1 class="system-title">东软环保公众监督平台管理系统</h1>
      </div>
      <div class="header-right">
        <p class="admin-text">系统管理员：<strong>{{ admins.adminCode }}</strong></p>
        <el-button class="logout-btn" type="danger" size="small" plain @click="out">
          退出登录
          <el-icon class="logout-icon"><DArrowRight /></el-icon>
        </el-button>
      </div>
    </el-header>

    <el-container class="layout-body">
      <!-- 侧边菜单栏 -->
      <el-aside width="220px" class="layout-aside">
        <el-menu
          class="sidebar-menu"
          default-active="1"
          router
        >
          <el-sub-menu index="1">
            <template #title>
              <el-icon class="menu-icon"><ChatDotRound /></el-icon>
              <span>公众监督数据管理</span>
            </template>
            <el-menu-item index="/index/feedbackList">
              <span>公众监督数据列表</span>
            </el-menu-item>
            <el-menu-item index="/index/statisticsList">
              <span>确认AQI数据列表</span>
            </el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="2">
            <template #title>
              <el-icon class="menu-icon"><DocumentCopy /></el-icon>
              <span>统计数据管理</span>
            </template>
            <el-menu-item index="/index/provinceItemTotalStatis">
              <span>省分组检查统计</span>
            </el-menu-item>
            <el-menu-item index="/index/aqiDistributeTotalStatis">
              <span>AQI指数分布统计</span>
            </el-menu-item>
            <el-menu-item index="/index/aqiTrendTotalStatis">
              <span>AQI指数趋势统计</span>
            </el-menu-item>
            <el-menu-item index="/index/otherTotalStatis">
              <span>其它数据统计</span>
            </el-menu-item>
          </el-sub-menu>
          <el-menu-item index="/index/weatherDashboard">
            <template #title>
              <el-icon class="menu-icon"><Sunrise /></el-icon>
              <span>全国天气可视化大屏</span>
            </template>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <!-- 主内容区域 -->
      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>

    <!-- 底部版权栏 -->
    <el-footer class="layout-footer">
      <span>© 版权所有 东软睿道 www.neusoft.com</span>
    </el-footer>
  </el-container>
</template>

<script setup>
import {
  Phone,
  DArrowRight,
  ChatDotRound,
  DocumentCopy,
  Sunrise,
} from "@element-plus/icons-vue";
import { getSessionStorage, removeSessionStorage } from '../common.js';
import { useRouter } from 'vue-router';

const admins = getSessionStorage('admins');
const router = useRouter();

const out = () => {
  removeSessionStorage('admins');
  router.push('/login');
};
</script>

<style scoped>
.layout-wrap {
  width: 100vw;
  height: 100vh;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 顶部头部 */
.layout-header {
  flex: 0 0 60px;
  background: var(--wb-sidebar-bg);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  color: #fff;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  user-select: none;
  z-index: 20;
  border-bottom: 1px solid rgba(255,255,255,0.04);
}

.header-left {
  display: flex;
  align-items: center;
  gap: 14px;
}
.header-logo-icon {
  font-size: 26px;
  color: #60a5fa;
}
.system-title {
  font-size: 18px;
  font-weight: 600;
  margin: 0;
  letter-spacing: 0.5px;
  color: #f8fafc;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 24px;
}
.admin-text {
  font-size: 13px;
  margin: 0;
  color: #94a3b8;
}
.admin-text strong {
  color: #e2e8f0;
  font-weight: 600;
}
.logout-btn {
  background: rgba(244,63,94,0.1);
  border: 1px solid rgba(244,63,94,0.25);
  color: #fb7185;
  transition: all 0.25s ease;
  border-radius: 8px;
  font-weight: 500;
  font-size: 13px;
  padding: 8px 16px;
}
.logout-btn:hover {
  background: var(--wb-danger);
  border-color: var(--wb-danger);
  color: #fff;
  box-shadow: 0 4px 12px rgba(244,63,94,0.28);
}
.logout-icon {
  margin-left: 4px;
}

/* 中间主体区域 */
.layout-body {
  flex: 1;
  display: flex;
  overflow: hidden;
}

/* 侧边栏 */
.layout-aside {
  background-color: var(--wb-sidebar-bg);
  border-right: 1px solid rgba(255,255,255,0.04);
  box-shadow: 2px 0 12px rgba(0,0,0,0.06);
  overflow-y: auto;
}
.sidebar-menu {
  height: 100%;
  border-right: none;
  background-color: var(--wb-sidebar-bg) !important;
}
.menu-icon {
  font-size: 17px;
  margin-right: 8px;
  color: #64748b;
  transition: color 0.2s;
}

/* 深色菜单样式 */
:deep(.el-sub-menu__title) {
  height: 46px;
  font-size: 14px;
  color: #94a3b8 !important;
  background-color: var(--wb-sidebar-bg) !important;
  border-left: 3px solid transparent;
  transition: all 0.2s;
}
:deep(.el-sub-menu__title:hover) {
  color: #e2e8f0 !important;
  background-color: var(--wb-sidebar-hover) !important;
}
:deep(.el-sub-menu__title:hover .menu-icon) {
  color: #60a5fa;
}
:deep(.el-sub-menu.is-active > .el-sub-menu__title) {
  color: #e2e8f0 !important;
  background-color: var(--wb-sidebar-active) !important;
  border-left-color: var(--wb-primary);
}
:deep(.el-sub-menu.is-active > .el-sub-menu__title .menu-icon) {
  color: #60a5fa;
}
:deep(.el-menu-item) {
  height: 40px;
  padding-left: 48px !important;
  font-size: 13px;
  color: #94a3b8 !important;
  background-color: var(--wb-sidebar-bg) !important;
  border-left: 3px solid transparent;
  transition: all 0.2s;
}
:deep(.el-menu-item:hover) {
  color: #e2e8f0 !important;
  background-color: var(--wb-sidebar-hover) !important;
}
:deep(.el-menu-item.is-active) {
  color: #fff !important;
  background-color: var(--wb-sidebar-active) !important;
  border-left-color: var(--wb-primary);
  font-weight: 600;
}
:deep(.el-menu-item.is-active .menu-icon) {
  color: #60a5fa;
}
:deep(.el-sub-menu__title .el-sub-menu__icon-arrow) {
  color: #64748b;
}
:deep(.el-sub-menu__title:hover .el-sub-menu__icon-arrow) {
  color: #94a3b8;
}

/* 主内容区域 */
.layout-main {
  background-color: var(--wb-page-bg);
  padding: 22px;
  overflow-y: auto;
}

/* 底部栏 */
.layout-footer {
  flex: 0 0 46px;
  background: var(--wb-sidebar-bg);
  text-align: center;
  line-height: 46px;
  font-size: 12px;
  color: rgba(255,255,255,0.3);
  border-top: 1px solid rgba(255,255,255,0.04);
}

.layout-aside::-webkit-scrollbar { width: 4px; }
.layout-aside::-webkit-scrollbar-thumb { background: rgba(96,165,250,0.15); border-radius: 2px; }
</style>