<template>
  <div class="login-wrap">
    <div class="login-card">
      <div class="card-decoration">
        <svg viewBox="0 0 24 24" width="40" height="40" fill="#66bb6a"><path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/></svg>
      </div>
      <h1 class="card-title">东软环保公众监督系统</h1>
      <p class="card-subtitle">公众监督员端 · 登录</p>

      <el-form :model="supervisorForm" label-width="0" size="large" class="login-form">
        <el-form-item>
          <el-input v-model="supervisorForm.telId" placeholder="请输入手机号" :prefix-icon="User" clearable />
        </el-form-item>
        <el-form-item>
          <el-input v-model="supervisorForm.password" type="password" placeholder="请输入密码" :prefix-icon="Lock" show-password clearable
            @keyup.enter="login" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="login" :loading="loading">登 录</el-button>
        </el-form-item>
        <el-form-item class="register-link">
          <el-link type="primary" :underline="false" @click="toRegister">还没有账号？立即注册 →</el-link>
        </el-form-item>
      </el-form>

      <p class="copyright">© 2026 东软睿道 All Rights Reserved</p>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { useRouter } from "vue-router";
import { User, Lock } from "@element-plus/icons-vue";
import { setSessionStorage } from "../common.js";

const router = useRouter();
const axios = inject("axios");
const loading = ref(false);

const supervisorForm = ref({
  telId: "",
  password: ""
});

const login = () => {
  if (supervisorForm.value.telId === "") {
    alert("手机号不能为空！");
    return;
  }
  if (supervisorForm.value.telId.length !== 11) {
    alert("手机号必须为11位！");
    return;
  }
  if (!/^\d+$/.test(supervisorForm.value.telId)) {
    alert("手机号必须为数字！");
    return;
  }
  if (supervisorForm.value.password === "") {
    alert("密码不能为空！");
    return;
  }

  loading.value = true;
  axios
    .post("supervisor/getSupervisorByIdByPass", supervisorForm.value)
    .then((response) => {
      if (response.data && response.data.telId) {
        setSessionStorage("supervisor", response.data);
        router.push("/selectGrid");
      } else {
        alert("手机号码或密码输入不正确！");
      }
    })
    .catch((error) => {
      alert(error.message || "手机号码或密码输入不正确！");
    })
    .finally(() => {
      loading.value = false;
    });
};

const toRegister = () => {
  router.push("/register");
};
</script>

<style scoped>
.login-wrap {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #1b5e20 0%, #388e3c 40%, #43a047 70%, #66bb6a 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
}
.login-wrap::before {
  content: '';
  position: absolute;
  top: -30%;
  right: -15%;
  width: 600px;
  height: 600px;
  background: radial-gradient(circle, rgba(255,255,255,0.07) 0%, transparent 70%);
  pointer-events: none;
}
.login-wrap::after {
  content: '';
  position: absolute;
  bottom: -20%;
  left: -10%;
  width: 500px;
  height: 500px;
  background: radial-gradient(circle, rgba(129,199,132,0.08) 0%, transparent 70%);
  pointer-events: none;
}

.login-card {
  width: 400px;
  padding: 36px 32px 24px;
  background: rgba(255,255,255,0.92);
  backdrop-filter: blur(20px);
  border-radius: 24px;
  border: 1px solid rgba(255,255,255,0.3);
  box-shadow: 0 20px 60px rgba(27,94,32,0.25);
  text-align: center;
  position: relative;
  z-index: 1;
  transition: all 0.3s ease;
}
.login-card:hover {
  box-shadow: 0 24px 70px rgba(27,94,32,0.3);
}

.card-decoration {
  margin-bottom: 16px;
  opacity: 0.8;
}

.card-title {
  font-size: 22px;
  font-weight: 700;
  color: #1b5e20;
  margin-bottom: 4px;
  letter-spacing: 1px;
}
.card-subtitle {
  font-size: 13px;
  color: #689f63;
  margin-bottom: 28px;
  letter-spacing: 4px;
}

.login-form {
  text-align: left;
}
.login-form :deep(.el-form-item) {
  margin-bottom: 20px;
}
.login-form :deep(.el-input__wrapper) {
  background: #f1f8e9;
  box-shadow: 0 0 0 1px #c8e6c9 inset;
  transition: all 0.3s;
}
.login-form :deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px #a5d6a7 inset;
}
.login-form :deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 2px #66bb6a inset;
  background: #ffffff;
}
.login-form :deep(.el-input__inner) {
  color: #1e293b;
}
.login-form :deep(.el-input__inner::placeholder) {
  color: #94a3b8;
}
.login-form :deep(.el-input__prefix-inner .el-icon) {
  color: #81c784;
}

.login-btn {
  width: 100%;
  height: 46px;
  font-size: 16px;
  letter-spacing: 4px;
  margin-top: 4px;
}
.login-btn :deep(span) {
  justify-content: center;
}

.register-link {
  text-align: center;
  margin-bottom: 0 !important;
  justify-content: center;
}
.register-link :deep(.el-link) {
  font-size: 13px;
  color: #43a047;
}
.register-link :deep(.el-link:hover) {
  color: #2e7d32;
}

.copyright {
  margin-top: 24px;
  font-size: 11px;
  color: #a5d6a7;
  letter-spacing: 1px;
}
</style>
