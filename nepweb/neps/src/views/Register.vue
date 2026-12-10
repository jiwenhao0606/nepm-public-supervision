<template>
  <div class="register-wrap">
    <div class="register-card">
      <div class="card-back">
        <el-button text @click="router.push('/login')">
          <el-icon><ArrowLeft /></el-icon>
          <span>返回登录</span>
        </el-button>
      </div>
      <h1 class="card-title">注册账号</h1>
      <p class="card-subtitle">创建公众监督员账号</p>

      <el-form :model="supervisorForm" label-width="80px" size="default" class="register-form">
        <el-form-item label="手机号码" required>
          <el-input v-model="supervisorForm.telId" placeholder="请输入11位手机号" clearable @blur="isExist" />
        </el-form-item>
        <el-form-item label="真实姓名" required>
          <el-input v-model="supervisorForm.realName" placeholder="请输入真实姓名" clearable />
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker v-model="supervisorForm.birthday" type="date" placeholder="请选择出生日期"
            value-format="YYYY-MM-DD" style="width: 100%" />
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="supervisorForm.sex">
            <el-radio :value="1">男</el-radio>
            <el-radio :value="0">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="密码" required>
          <el-input v-model="supervisorForm.password" type="password" placeholder="请输入密码" show-password clearable />
        </el-form-item>
        <el-form-item label="确认密码" required>
          <el-input v-model="confirmPassword" type="password" placeholder="请再次输入密码" show-password clearable
            @keyup.enter="register" />
        </el-form-item>
        <el-form-item label-width="0">
          <el-button type="primary" class="register-btn" @click="register" :loading="loading">注 册</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, inject } from "vue";
import { useRouter } from "vue-router";
import { ArrowLeft } from "@element-plus/icons-vue";

const router = useRouter();
const axios = inject("axios");
const loading = ref(false);
const confirmPassword = ref("");

const supervisorForm = ref({
  telId: "",
  realName: "",
  birthday: "",
  sex: 1,
  password: ""
});

const isExist = () => {
  if (!supervisorForm.value.telId) return;
  axios
    .post("supervisor/getSupervisorById", { telId: supervisorForm.value.telId })
    .then((response) => {
      if (response.data) {
        alert("此手机号码已被注册！");
        supervisorForm.value.telId = "";
      }
    })
    .catch((error) => {
      alert(error.message || "查询失败，请稍后再试！");
    });
};

const register = () => {
  if (supervisorForm.value.telId === "") {
    alert("手机号不能为空！");
    return;
  }
  if (supervisorForm.value.realName === "") {
    alert("真实姓名不能为空！");
    return;
  }
  if (supervisorForm.value.password === "") {
    alert("密码不能为空！");
    return;
  }
  if (supervisorForm.value.password !== confirmPassword.value) {
    alert("两次输入的密码不一致！");
    return;
  }

  loading.value = true;
  axios
    .post("supervisor/saveSupervisor", supervisorForm.value)
    .then(() => {
      alert("注册成功！请登录。");
      router.push("/login");
    })
    .catch((error) => {
      alert(error.message || "注册失败，请稍后再试！");
    })
    .finally(() => {
      loading.value = false;
    });
};
</script>

<style scoped>
.register-wrap {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #1b5e20 0%, #388e3c 40%, #43a047 70%, #66bb6a 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
}
.register-wrap::before {
  content: '';
  position: absolute;
  top: -20%;
  left: -10%;
  width: 500px;
  height: 500px;
  background: radial-gradient(circle, rgba(255,255,255,0.06) 0%, transparent 70%);
  pointer-events: none;
}

.register-card {
  width: 480px;
  padding: 28px 32px 32px;
  background: rgba(255,255,255,0.92);
  backdrop-filter: blur(20px);
  border-radius: 24px;
  border: 1px solid rgba(255,255,255,0.3);
  box-shadow: 0 20px 60px rgba(27,94,32,0.25);
  position: relative;
  z-index: 1;
}

.card-back {
  margin-bottom: 8px;
}
.card-back :deep(.el-button) {
  color: #689f63;
  font-size: 13px;
  padding: 0;
  height: auto;
}
.card-back :deep(.el-button:hover) {
  color: #2e7d32;
}
.card-back .el-icon {
  margin-right: 4px;
}

.card-title {
  font-size: 22px;
  font-weight: 700;
  color: #1b5e20;
  letter-spacing: 1px;
}
.card-subtitle {
  font-size: 13px;
  color: #689f63;
  margin: 2px 0 20px;
}

.register-form :deep(.el-form-item) {
  margin-bottom: 18px;
}
.register-form :deep(.el-form-item__label) {
  color: #2e7d32;
  font-weight: 500;
  font-size: 13px;
}
.register-form :deep(.el-input__wrapper) {
  background: #f1f8e9;
  box-shadow: 0 0 0 1px #c8e6c9 inset;
  transition: all 0.3s;
}
.register-form :deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px #a5d6a7 inset;
}
.register-form :deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 2px #66bb6a inset;
  background: #ffffff;
}
.register-form :deep(.el-select__wrapper) {
  background: #f1f8e9;
  box-shadow: 0 0 0 1px #c8e6c9 inset;
}
.register-form :deep(.el-select__wrapper:hover) {
  box-shadow: 0 0 0 1px #a5d6a7 inset;
}
.register-form :deep(.el-radio__label) {
  color: #2e7d32;
}

.register-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  letter-spacing: 4px;
  margin-top: 4px;
}
</style>
