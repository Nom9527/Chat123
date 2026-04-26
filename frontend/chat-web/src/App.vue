<template>
  <a-config-provider is-root :locale="zhCN" :theme="theme">
    <router-view />
  </a-config-provider>
</template>
<script setup>
import { ref } from 'vue'
import zhCN from 'ant-design-vue/es/locale/zh_CN'
const theme = ref({
  token: {
    colorPrimary: '#1890FF'
  }
})
</script>
<style lang="scss">
@import 'assets/style/global.scss';
</style>
