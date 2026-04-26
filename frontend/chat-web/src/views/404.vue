<template>
  <a-result status="404" title="404" sub-title="当前页面不存在了~">
    <template #extra>
      <a-button type="primary" @click="$router.replace('/')">返回首页</a-button>
    </template>
  </a-result>
</template>
<script setup>
</script>
<style lang="scss" scoped>
</style>