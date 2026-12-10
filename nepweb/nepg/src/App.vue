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
html, body, div, span, h1, h2, h3, h4, h5, h6, ul, ol, li, p {
  margin: 0;
  padding: 0;
}
html, body, #app {
  width: 100%;
  height: 100%;
  font-family: "微软雅黑", "Microsoft YaHei", sans-serif;
  background-color: #f5f7fa;
}
ul, ol { list-style: none; }
a { text-decoration: none; }
</style>
