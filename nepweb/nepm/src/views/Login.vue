<template>
  <!-- 全屏渐变背景容器 -->
  <div class="login-wrap">
    <el-card class="box-card" shadow="hover">
      <template #header>
        <div class="card-header">
          <h2 class="login-title">系统登录</h2>
          <p class="login-desc">欢迎进入后台管理系统</p>
        </div>
      </template>

      <el-form :model="adminsForm" label-width="80px" class="login-form">
        <el-form-item label="登录编码">
          <el-input
            v-model="adminsForm.adminCode"
            placeholder="请输入登录编码"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        <el-form-item label="登录密码">
          <el-input
            v-model="adminsForm.password"
            show-password
            placeholder="请输入登录密码"
            prefix-icon="Lock"
            size="large"
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            class="login-btn"
            @click="login"
            size="large"
          >
            立即登录
          </el-button>
        </el-form-item>
      </el-form>

      <div class="login-footer">
        <span>© 2026 后台管理系统 All Rights Reserved</span>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { inject, reactive } from "vue";
import { ElMessage } from "element-plus";
import { setSessionStorage } from "../common.js";
import { useRouter } from 'vue-router';

const myElMessage = inject('myElMessage');
const axios = inject('axios');
const router = useRouter();

const adminsForm = reactive({
  adminCode: "",
  password: "",
});

const login = () => {
  if (adminsForm.adminCode == '') {
    myElMessage('登录编码不能为空！', 'warning');
    return;
  }
  if (adminsForm.password == '') {
    myElMessage('登录密码不能为空！', 'warning');
    return;
  }

  axios
    .post("admins/getAdminsByCodeByPass", adminsForm)
    .then((response) => {
      if (response.data && response.data.adminCode) {
        setSessionStorage('admins', response.data);
        router.push('/index');
      } else {
        myElMessage('登录编码或密码不正确', 'error');
      }
    })
    .catch((error) => {
      myElMessage(error.message || '登录编码或密码不正确', 'error');
    });
};
</script>

<style scoped>
/* 全屏渐变背景 — 深邃蓝色科技风 */
.login-wrap {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #0a1628 0%, #112240 30%, #1a3055 60%, #0f1f3d 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
}
/* 装饰性光晕 */
.login-wrap::before {
  content: '';
  position: absolute;
  top: -20%;
  right: -10%;
  width: 500px;
  height: 500px;
  background: radial-gradient(circle, rgba(79,195,247,0.08) 0%, transparent 70%);
  pointer-events: none;
}
.login-wrap::after {
  content: '';
  position: absolute;
  bottom: -15%;
  left: -5%;
  width: 400px;
  height: 400px;
  background: radial-gradient(circle, rgba(100,255,218,0.05) 0%, transparent 70%);
  pointer-events: none;
}

.box-card {
  width: 420px;
  padding: 14px 10px;
  border-radius: 20px;
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  border: 1px solid rgba(79,195,247,0.12);
  background: rgba(15,30,55,0.85);
  backdrop-filter: blur(20px);
  box-shadow: 0 16px 48px rgba(0,0,0,0.4), inset 0 1px 0 rgba(255,255,255,0.04);
  position: relative;
  z-index: 1;
}
.box-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 20px 60px rgba(0,0,0,0.5), inset 0 1px 0 rgba(255,255,255,0.04) !important;
  border-color: rgba(79,195,247,0.2);
}

/* 头部标题区域 */
.card-header {
  text-align: center;
  padding: 8px 0 24px;
  position: relative;
}
.card-header::after {
  content: '';
  display: block;
  width: 30px;
  height: 3px;
  background: linear-gradient(90deg, #4fc3f7, #81d4fa);
  border-radius: 2px;
  margin: 12px auto 0;
}
.login-title {
  font-size: 26px;
  font-weight: 700;
  color: #e6f1ff;
  margin: 0 0 6px;
  letter-spacing: 3px;
}
.login-desc {
  color: #5a7a9a;
  font-size: 13px;
  margin: 0;
  letter-spacing: 12px;
  margin-left: 12px;
}

/* 表单样式 */
.login-form {
  padding: 0 10px;
}
:deep(.el-form-item) {
  margin-bottom: 22px;
}
:deep(.el-input__wrapper) {
  background: rgba(255,255,255,0.04);
  border-radius: 10px;
  box-shadow: 0 0 0 1px rgba(79,195,247,0.1) inset;
  transition: all 0.3s;
  padding: 4px 12px;
}
:deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px rgba(79,195,247,0.25) inset;
  background: rgba(255,255,255,0.06);
}
:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 1px #4fc3f7 inset, 0 0 16px rgba(79,195,247,0.08);
  background: rgba(255,255,255,0.06);
}
:deep(.el-input__inner) {
  color: #e6f1ff;
  height: 42px;
}
:deep(.el-input__inner::placeholder) {
  color: #5a7a9a;
  font-size: 13px;
}
:deep(.el-input__prefix-inner .el-icon) {
  color: #4fc3f7;
  opacity: 0.6;
}
:deep(.el-form-item__label) {
  color: #8892b0;
  font-size: 13px;
}

/* 登录按钮 */
.login-btn {
  width: 100%;
  background: linear-gradient(135deg, #1976d2, #42a5f5);
  border: none;
  font-size: 15px;
  font-weight: 600;
  letter-spacing: 4px;
  transition: all 0.3s;
  border-radius: 10px;
  height: 46px;
  color: #fff;
  box-shadow: 0 4px 16px rgba(25,118,210,0.35);
  margin-top: 4px;
}
.login-btn:hover {
  background: linear-gradient(135deg, #1565c0, #1976d2);
  transform: translateY(-2px);
  box-shadow: 0 6px 24px rgba(25,118,210,0.45);
}
.login-btn:active {
  transform: translateY(0);
}

/* 底部版权 */
.login-footer {
  text-align: center;
  margin-top: 20px;
  font-size: 11px;
  color: rgba(90,122,154,0.5);
  letter-spacing: 1px;
}

@media screen and (max-width: 500px) {
  .box-card {
    width: 92%;
    padding: 10px 6px;
  }
  .login-title { font-size: 22px; }
  .login-desc { letter-spacing: 6px; margin-left: 6px; }
}
</style>