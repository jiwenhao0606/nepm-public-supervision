<template>
  <div style="display: flex; justify-content: center; align-items: center; min-height: 100vh; background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);">
    <el-card style="width: 420px;">
      <template #header>
        <div style="text-align: center; font-size: 22px; font-weight: 700; color: #333;">东软环保公众监督平台</div>
        <div style="text-align: center; font-size: 14px; color: #999; margin-top: 4px;">网格员端</div>
      </template>

      <el-form :model="gridMemberForm" label-width="0" size="large">
        <el-form-item>
          <el-input v-model="gridMemberForm.gmCode" placeholder="请输入登录编码" :prefix-icon="User" clearable />
        </el-form-item>
        <el-form-item>
          <el-input v-model="gridMemberForm.password" type="password" placeholder="请输入登录密码" :prefix-icon="Lock"
            show-password clearable @keyup.enter="login" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width: 100%" @click="login" :loading="loading">登 录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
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

const gridMemberForm = ref({
  gmCode: "",
  password: ""
});

const login = () => {
  if (gridMemberForm.value.gmCode === "") {
    alert("登录编码不能为空！");
    return;
  }
  if (gridMemberForm.value.password === "") {
    alert("密码不能为空！");
    return;
  }

  loading.value = true;
  axios
    .post("gridMember/getGridMemberByCodeByPass", gridMemberForm.value)
    .then((response) => {
      if (response.data && response.data.gmCode) {
        setSessionStorage("gridMember", response.data);
        router.push("/feedbackList");
      } else {
        alert("登录编码或密码输入不正确！");
      }
    })
    .catch((error) => {
      alert(error.message || "登录编码或密码输入不正确！");
    })
    .finally(() => {
      loading.value = false;
    });
};
</script>
