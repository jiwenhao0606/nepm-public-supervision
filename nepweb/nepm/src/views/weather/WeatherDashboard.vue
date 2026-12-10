<template>
  <div class="weather-dashboard">
    <!-- 顶部标题栏 -->
    <header class="dash-header">
      <div class="header-left">
        <div class="header-icon">
          <svg viewBox="0 0 24 24" width="32" height="32" fill="currentColor">
            <path d="M6.76 4.84l-1.8-1.79-1.41 1.41 1.79 1.79 1.42-1.41zM4 10.5H1v2h3v-2zm9-9.95h-2V3.5h2V.55zm7.45 3.91l-1.41-1.41-1.79 1.79 1.41 1.41 1.79-1.79zm-3.21 13.7l1.79 1.8 1.41-1.41-1.8-1.79-1.4 1.4zM20 10.5v2h3v-2h-3zm-8-5c-3.31 0-6 2.69-6 6s2.69 6 6 6 6-2.69 6-6-2.69-6-6-6zm-1 16.95h2V19.5h-2v2.95zm-7.45-3.91l1.41 1.41 1.79-1.8-1.41-1.41-1.79 1.8z"/>
          </svg>
        </div>
        <div>
          <h1 class="dash-title">全国天气实时监控大屏</h1>
          <p class="dash-subtitle">National Weather Real-time Monitoring Dashboard</p>
        </div>
      </div>
      <div class="header-right">
        <div class="time-display">
          <span class="time-label">数据更新时间</span>
          <span class="time-value">{{ updateTime }}</span>
        </div>
        <div class="header-status">
          <span class="status-dot"></span>
          <span>系统运行中</span>
        </div>
      </div>
    </header>

    <!-- 概览统计卡片 -->
    <section class="stats-row">
      <div class="stat-card" v-for="stat in stats" :key="stat.label">
        <div class="stat-icon" :style="{ background: stat.bg }">
          <svg viewBox="0 0 24 24" width="22" height="22" fill="currentColor" v-html="stat.icon"></svg>
        </div>
        <div class="stat-info">
          <span class="stat-label">{{ stat.label }}</span>
          <span class="stat-value" :style="{ color: stat.color }">{{ stat.value }}</span>
          <span class="stat-unit">{{ stat.unit }}</span>
        </div>
      </div>
    </section>

    <!-- 图表区域 -->
    <section class="charts-row">
      <div class="chart-card chart-card-lg">
        <div class="chart-header">
          <h3>主要城市温度对比</h3>
          <span class="chart-badge">℃</span>
        </div>
        <div ref="tempChartRef" class="chart-container"></div>
      </div>
      <div class="chart-card">
        <div class="chart-header">
          <h3>AQI空气质量分布</h3>
        </div>
        <div ref="aqiChartRef" class="chart-container chart-container-sm"></div>
      </div>
      <div class="chart-card">
        <div class="chart-header">
          <h3>天气状况占比</h3>
        </div>
        <div ref="weatherChartRef" class="chart-container chart-container-sm"></div>
      </div>
    </section>

    <!-- 城市天气卡片网格 -->
    <section class="city-section">
      <div class="section-header">
        <h3>各城市实时天气</h3>
        <span class="city-count">共 {{ weatherList.length }} 个城市</span>
      </div>
      <div class="city-grid">
        <div
          class="city-card"
          v-for="city in weatherList"
          :key="city.cityName"
          :style="cityCardStyle(city)"
        >
          <div class="city-card-top">
            <span class="city-name">{{ city.cityName }}</span>
            <span class="city-province">{{ city.provinceName }}</span>
          </div>
          <div class="city-weather-icon" v-html="getWeatherIcon(city.weatherCondition)"></div>
          <div class="city-temp">{{ city.temperature }}<span class="temp-unit">°C</span></div>
          <div class="city-condition">{{ city.weatherCondition }}</div>
          <div class="city-details">
            <div class="city-detail-item">
              <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor"><path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-1 17.93c-3.95-.49-7-3.85-7-7.93 0-.62.08-1.21.21-1.79L9 15v1c0 1.1.9 2 2 2v1.93zm6.9-2.54c-.26-.81-1-1.39-1.9-1.39h-1v-3c0-.55-.45-1-1-1H8v-2h2c.55 0 1-.45 1-1V7h2c1.1 0 2-.9 2-2v-.41c2.93 1.19 5 4.06 5 7.41 0 2.08-.8 3.97-2.1 5.39z"/></svg>
              <span>{{ city.humidity }}%</span>
            </div>
            <div class="city-detail-item">
              <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor"><path d="M3.5 18.49l6-6.01 4 4L22 6.92l-1.41-1.41-7.09 7.97-4-4L2 16.99l1.5 1.5z"/></svg>
              <span>{{ city.aqi }} ({{ city.aqiLevel }})</span>
            </div>
            <div class="city-detail-item">
              <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor"><path d="M10.5 17.15l3.98-3.98-1.41-1.41L12 14.73l-1.07-1.07-1.41 1.41 1.98 1.98zm-3.55-3.54l1.41-1.41L12 8.25l3.64 3.65 1.41-1.41L12 5.42l-5.05 5.05v.14zM12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.41 0-8-3.59-8-8s3.59-8 8-8 8 3.59 8 8-3.59 8-8 8z"/></svg>
              <span>{{ city.windDirection }} {{ city.windSpeed }}级</span>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, inject, onMounted, onUnmounted, nextTick } from "vue";
import * as echarts from "echarts";

const axios = inject("axios");

const weatherList = ref([]);
const updateTime = ref("加载中...");
const refreshTimer = ref(null);

const tempChartRef = ref(null);
const aqiChartRef = ref(null);
const weatherChartRef = ref(null);

let tempChart = null;
let aqiChart = null;
let weatherChart = null;

const stats = ref([
  { label: "监测城市", value: "--", unit: "个", color: "#4fc3f7", bg: "rgba(79,195,247,0.15)", icon: '<circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/>' },
  { label: "平均气温", value: "--", unit: "°C", color: "#ffd54f", bg: "rgba(255,213,79,0.15)", icon: '<path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.41 0-8-3.59-8-8s3.59-8 8-8 8 3.59 8 8-3.59 8-8 8z"/><path d="M12 7v5l3 3"/>' },
  { label: "最高气温", value: "--", unit: "°C", color: "#ef5350", bg: "rgba(239,83,80,0.15)", icon: '<path d="M2 20h20v-4H2v4zm2-6h16v-4H4v4zm2-6h12V4H6v4z"/>' },
  { label: "最低气温", value: "--", unit: "°C", color: "#4fc3f7", bg: "rgba(79,195,247,0.15)", icon: '<path d="M2 20h20v-4H2v4zm2-6h16v-4H4v4zm2-6h12V4H6v4z"/>' },
  { label: "空气质量优良", value: "--", unit: "个城市", color: "#81c784", bg: "rgba(129,199,132,0.15)", icon: '<path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/>' },
]);

const cityCardStyle = (city) => {
  const temp = city.temperature || 25;
  let bg;
  if (temp >= 35) bg = "linear-gradient(135deg, #1a0a0a, #2d1515)";
  else if (temp >= 30) bg = "linear-gradient(135deg, #1a1210, #2d1f15)";
  else if (temp >= 20) bg = "linear-gradient(135deg, #0d1b2a, #1b2838)";
  else if (temp >= 10) bg = "linear-gradient(135deg, #0a1929, #0d2137)";
  else bg = "linear-gradient(135deg, #0f1f3d, #162a4a)";

  let border;
  if (city.aqi <= 50) border = "1px solid rgba(129,199,132,0.3)";
  else if (city.aqi <= 100) border = "1px solid rgba(255,213,79,0.3)";
  else border = "1px solid rgba(239,83,80,0.3)";

  return { background: bg, border };
};

const getWeatherIcon = (condition) => {
  if (condition === "晴") {
    return '<svg viewBox="0 0 64 64" width="48" height="48"><circle cx="32" cy="32" r="12" fill="#ffd54f"/><g stroke="#ffd54f" stroke-width="2.5" stroke-linecap="round"><line x1="32" y1="6" x2="32" y2="14"/><line x1="32" y1="50" x2="32" y2="58"/><line x1="6" y1="32" x2="14" y2="32"/><line x1="50" y1="32" x2="58" y2="32"/><line x1="12.7" y1="12.7" x2="18.3" y2="18.3"/><line x1="45.7" y1="45.7" x2="51.3" y2="51.3"/><line x1="12.7" y1="51.3" x2="18.3" y2="45.7"/><line x1="45.7" y1="18.3" x2="51.3" y2="12.7"/></g></svg>';
  }
  if (condition === "多云") {
    return '<svg viewBox="0 0 64 64" width="48" height="48"><circle cx="28" cy="26" r="9" fill="#ffd54f"/><path d="M20 42c-6 0-10-4-10-10s4-10 10-10c1 0 2 .1 3 .4C25 18 30 14 36 14c7 0 12 5 12 12 0 .7-.1 1.4-.2 2C50 29 52 31 52 34c0 4-4 8-8 8H20z" fill="#90a4ae" opacity="0.8"/></svg>';
  }
  if (condition === "阴") {
    return '<svg viewBox="0 0 64 64" width="48" height="48"><path d="M18 42c-7 0-12-5-12-12s5-12 12-12c1.5 0 3 .3 4.3.8C25 15 31 11 38 11c8 0 14 6 14 14 0 .8-.1 1.5-.3 2.2C54 28 56 31 56 35c0 5-4 9-9 9H18z" fill="#78909c" opacity="0.7"/></svg>';
  }
  if (condition.includes("雨")) {
    return '<svg viewBox="0 0 64 64" width="48" height="48"><path d="M18 40c-7 0-12-5-12-12s5-12 12-12c1.5 0 3 .3 4.3.8C25 13 31 9 38 9c8 0 14 6 14 14 0 .8-.1 1.5-.3 2.2C54 26 56 29 56 33c0 5-4 9-9 9H18z" fill="#78909c" opacity="0.6"/><g stroke="#4fc3f7" stroke-width="2" stroke-linecap="round"><line x1="18" y1="44" x2="16" y2="50"/><line x1="26" y1="44" x2="24" y2="52"/><line x1="34" y1="44" x2="32" y2="50"/><line x1="42" y1="44" x2="40" y2="52"/></g></svg>';
  }
  return '<svg viewBox="0 0 64 64" width="48" height="48"><circle cx="32" cy="32" r="12" fill="#ffd54f"/><g stroke="#ffd54f" stroke-width="2.5" stroke-linecap="round"><line x1="32" y1="6" x2="32" y2="14"/><line x1="32" y1="50" x2="32" y2="58"/><line x1="6" y1="32" x2="14" y2="32"/><line x1="50" y1="32" x2="58" y2="32"/></g></svg>';
};

const initCharts = (data, statsData) => {
  if (!tempChartRef.value || !aqiChartRef.value || !weatherChartRef.value) return;

  // 温度对比图
  const sorted = [...data].sort((a, b) => b.temperature - a.temperature);
  const top15 = sorted.slice(0, 15).reverse();
  if (tempChart) tempChart.dispose();
  tempChart = echarts.init(tempChartRef.value, null, { renderer: 'svg' });
  tempChart.setOption({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' }, backgroundColor: 'rgba(13,27,42,0.9)', borderColor: '#1e3a5f', textStyle: { color: '#e6f1ff' } },
    grid: { left: '3%', right: '5%', top: '5%', bottom: '8%', containLabel: true },
    xAxis: { type: 'value', axisLine: { show: false }, axisTick: { show: false }, splitLine: { lineStyle: { color: 'rgba(255,255,255,0.06)' } }, axisLabel: { color: '#8892b0', fontSize: 11 } },
    yAxis: { type: 'category', data: top15.map(c => c.cityName), axisLine: { show: false }, axisTick: { show: false }, axisLabel: { color: '#ccd6f6', fontSize: 12, fontWeight: 500 } },
    series: [{
      type: 'bar',
      data: top15.map(c => ({
        value: c.temperature,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
            { offset: 0, color: c.temperature >= 35 ? '#ef5350' : c.temperature >= 30 ? '#ff7043' : '#4fc3f7' },
            { offset: 1, color: c.temperature >= 35 ? '#ff8a80' : c.temperature >= 30 ? '#ffab91' : '#81d4fa' }
          ]),
          borderRadius: [0, 6, 6, 0]
        }
      })),
      barWidth: '55%',
      label: { show: true, position: 'right', color: '#e6f1ff', fontSize: 11, fontWeight: 600, formatter: '{c}°C' },
      animationDuration: 1200,
      animationEasing: 'elasticOut'
    }]
  });

  // AQI分布图
  if (aqiChart) aqiChart.dispose();
  aqiChart = echarts.init(aqiChartRef.value, null, { renderer: 'svg' });
  aqiChart.setOption({
    tooltip: { trigger: 'item', backgroundColor: 'rgba(13,27,42,0.9)', borderColor: '#1e3a5f', textStyle: { color: '#e6f1ff' } },
    series: [{
      type: 'pie',
      radius: ['45%', '70%'],
      avoidLabelOverlap: true,
      padAngle: 2,
      itemStyle: { borderRadius: 6, borderColor: '#0a1628', borderWidth: 2 },
      label: { show: true, formatter: '{b}\n{c}', color: '#8892b0', fontSize: 11, lineHeight: 16 },
      emphasis: { label: { show: true, fontSize: 14, fontWeight: 'bold' } },
      data: [
        { value: statsData.aqiExcellent || '0', name: '优', itemStyle: { color: '#81c784' } },
        { value: statsData.aqiGood || '0', name: '良', itemStyle: { color: '#ffd54f' } },
        { value: statsData.aqiMild || '0', name: '轻度污染', itemStyle: { color: '#ff8a65' } },
        { value: statsData.aqiModerate || '0', name: '中度污染', itemStyle: { color: '#ef5350' } }
      ],
      animationDuration: 1000
    }]
  });

  // 天气状况占比
  if (weatherChart) weatherChart.dispose();
  weatherChart = echarts.init(weatherChartRef.value, null, { renderer: 'svg' });
  weatherChart.setOption({
    tooltip: { trigger: 'item', backgroundColor: 'rgba(13,27,42,0.9)', borderColor: '#1e3a5f', textStyle: { color: '#e6f1ff' } },
    series: [{
      type: 'pie',
      radius: ['50%', '70%'],
      avoidLabelOverlap: true,
      padAngle: 2,
      itemStyle: { borderRadius: 6, borderColor: '#0a1628', borderWidth: 2 },
      label: { show: true, formatter: '{b}\n{d}%', color: '#8892b0', fontSize: 11, lineHeight: 16 },
      emphasis: { label: { show: true, fontSize: 14, fontWeight: 'bold' } },
      data: [
        { value: statsData.sunnyCount || 0, name: '晴', itemStyle: { color: '#ffd54f' } },
        { value: statsData.cloudyCount || 0, name: '多云/阴', itemStyle: { color: '#90a4ae' } },
        { value: statsData.rainyCount || 0, name: '雨', itemStyle: { color: '#4fc3f7' } }
      ],
      animationDuration: 1000
    }]
  });
};

const fetchWeatherData = async () => {
  try {
    const [listRes, statsRes] = await Promise.all([
      axios.get("/weather/listAll"),
      axios.get("/weather/statistics")
    ]);
    weatherList.value = listRes.data;
    updateTime.value = statsRes.data.updateTime;

    const s = statsRes.data;
    stats.value[0].value = s.totalCities;
    stats.value[1].value = s.averageTemperature;
    stats.value[2].value = s.hottestTemp + " (" + s.hottestCity + ")";
    stats.value[3].value = s.coldestTemp + " (" + s.coldestCity + ")";
    stats.value[4].value = (s.aqiExcellent + s.aqiGood) + " / " + s.totalCities;

    await nextTick();
    initCharts(listRes.data, s);
  } catch (e) {
    console.error("天气数据获取失败", e);
  }
};

onMounted(() => {
  fetchWeatherData();
  // 每60秒刷新一次
  refreshTimer.value = setInterval(fetchWeatherData, 60000);
});

onUnmounted(() => {
  if (refreshTimer.value) clearInterval(refreshTimer.value);
  [tempChart, aqiChart, weatherChart].forEach(c => { if (c) c.dispose(); });
});
</script>

<style scoped>
.weather-dashboard {
  background: #0a1628;
  min-height: calc(100vh - 64px - 56px);
  padding: 20px;
  color: #e6f1ff;
  font-family: "Microsoft YaHei", "PingFang SC", sans-serif;
}

/* -------- Header -------- */
.dash-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 24px;
  background: linear-gradient(135deg, rgba(15,30,55,0.95), rgba(20,40,70,0.95));
  border-radius: 16px;
  border: 1px solid rgba(79,195,247,0.12);
  margin-bottom: 20px;
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 24px rgba(0,0,0,0.3);
}
.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}
.header-icon {
  color: #4fc3f7;
  filter: drop-shadow(0 0 8px rgba(79,195,247,0.4));
  animation: pulse-glow 3s ease-in-out infinite;
}
.dash-title {
  font-size: 24px;
  font-weight: 700;
  background: linear-gradient(90deg, #e6f1ff, #4fc3f7);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: 2px;
}
.dash-subtitle {
  font-size: 12px;
  color: #5a7a9a;
  letter-spacing: 1px;
  margin-top: 2px;
}
.header-right {
  display: flex;
  align-items: center;
  gap: 28px;
}
.time-display {
  text-align: right;
}
.time-label {
  display: block;
  font-size: 11px;
  color: #5a7a9a;
  margin-bottom: 2px;
}
.time-value {
  font-size: 14px;
  font-weight: 600;
  color: #4fc3f7;
  font-family: "Consolas", monospace;
}
.header-status {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #81c784;
}
.status-dot {
  width: 8px;
  height: 8px;
  background: #81c784;
  border-radius: 50%;
  box-shadow: 0 0 8px rgba(129,199,132,0.6);
  animation: pulse-dot 2s ease-in-out infinite;
}

/* -------- Stats Row -------- */
.stats-row {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 14px;
  margin-bottom: 20px;
}
.stat-card {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px 18px;
  background: linear-gradient(135deg, rgba(15,30,55,0.9), rgba(20,40,70,0.9));
  border-radius: 14px;
  border: 1px solid rgba(79,195,247,0.08);
  backdrop-filter: blur(10px);
  transition: all 0.3s ease;
}
.stat-card:hover {
  transform: translateY(-3px);
  border-color: rgba(79,195,247,0.2);
  box-shadow: 0 8px 24px rgba(0,0,0,0.3);
}
.stat-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  color: #e6f1ff;
}
.stat-info {
  display: flex;
  flex-direction: column;
  gap: 2px;
}
.stat-label {
  font-size: 12px;
  color: #5a7a9a;
}
.stat-value {
  font-size: 20px;
  font-weight: 700;
  line-height: 1.2;
}
.stat-unit {
  font-size: 11px;
  color: #5a7a9a;
}

/* -------- Charts Row -------- */
.charts-row {
  display: grid;
  grid-template-columns: 2fr 1fr 1fr;
  gap: 14px;
  margin-bottom: 20px;
}
.chart-card {
  background: linear-gradient(135deg, rgba(15,30,55,0.92), rgba(20,40,70,0.92));
  border-radius: 16px;
  border: 1px solid rgba(79,195,247,0.08);
  padding: 16px;
  backdrop-filter: blur(10px);
}
.chart-card-lg {
  min-height: 320px;
}
.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.chart-header h3 {
  font-size: 15px;
  font-weight: 600;
  color: #ccd6f6;
}
.chart-badge {
  font-size: 11px;
  padding: 2px 10px;
  background: rgba(79,195,247,0.12);
  color: #4fc3f7;
  border-radius: 20px;
}
.chart-container {
  width: 100%;
  height: 280px;
}
.chart-container-sm {
  height: 220px;
}

/* -------- City Section -------- */
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 14px;
}
.section-header h3 {
  font-size: 16px;
  font-weight: 600;
  color: #ccd6f6;
}
.city-count {
  font-size: 12px;
  color: #5a7a9a;
  padding: 3px 12px;
  background: rgba(79,195,247,0.08);
  border-radius: 20px;
}

.city-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
  gap: 14px;
}
.city-card {
  padding: 16px;
  border-radius: 14px;
  transition: all 0.3s ease;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.city-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(135deg, rgba(255,255,255,0.03), transparent);
  pointer-events: none;
}
.city-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.4);
}

.city-card-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.city-name {
  font-size: 16px;
  font-weight: 700;
  color: #e6f1ff;
}
.city-province {
  font-size: 11px;
  color: #5a7a9a;
  padding: 2px 8px;
  background: rgba(255,255,255,0.05);
  border-radius: 10px;
}

.city-weather-icon {
  text-align: center;
  margin: 6px 0;
  opacity: 0.9;
}

.city-temp {
  font-size: 32px;
  font-weight: 700;
  text-align: center;
  color: #e6f1ff;
  line-height: 1.2;
}
.temp-unit {
  font-size: 18px;
  color: #5a7a9a;
  font-weight: 400;
}

.city-condition {
  text-align: center;
  font-size: 13px;
  color: #8892b0;
  margin: 4px 0 10px;
}

.city-details {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  justify-content: center;
}
.city-detail-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 11px;
  color: #5a7a9a;
  padding: 3px 8px;
  background: rgba(255,255,255,0.04);
  border-radius: 6px;
}
.city-detail-item svg {
  opacity: 0.6;
}

/* -------- Animations -------- */
@keyframes pulse-glow {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.7; }
}
@keyframes pulse-dot {
  0%, 100% { opacity: 1; transform: scale(1); }
  50% { opacity: 0.6; transform: scale(0.85); }
}

/* -------- Responsive -------- */
@media screen and (max-width: 1200px) {
  .charts-row { grid-template-columns: 1fr 1fr; }
  .chart-card-lg { grid-column: 1 / -1; }
}
@media screen and (max-width: 768px) {
  .stats-row { grid-template-columns: repeat(3, 1fr); }
  .charts-row { grid-template-columns: 1fr; }
  .city-grid { grid-template-columns: repeat(2, 1fr); }
  .dash-header { flex-direction: column; gap: 12px; }
}
@media screen and (max-width: 480px) {
  .stats-row { grid-template-columns: repeat(2, 1fr); }
  .city-grid { grid-template-columns: 1fr; }
}
</style>
