<template>
  <div>
    <img src="../assets/logo.png">
  </div>
</template>

<script>

</script>

<style scoped>
div {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  padding: 40px;
  background: #f0f4f8;
}
img {
  width: 50%;
  max-width: 400px;
  margin: 0 auto;
  display: block;
  opacity: 0.7;
  filter: drop-shadow(0 4px 12px rgba(0,0,0,0.06));
  transition: all 0.3s;
}
img:hover {
  opacity: 0.9;
  transform: scale(1.02);
}
</style>