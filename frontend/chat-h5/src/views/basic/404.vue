<template>
  <div class="page">
    <title-bar show-back=""></title-bar>
    <van-empty image="error" :description="$t('app.404')">
      <van-button round type="primary" class="bg-primary w-fit text-white box-border px-96" @click="safeBack">
        {{ $t('back') }}
      </van-button>
    </van-empty>
  </div>
</template>
<script setup name="404">
import TitleBar from '@/components/TitleBar.vue'
import { Empty as VanEmpty, Button as VanButton } from 'vant'
import { safeBack } from '@/router'
</script>
<style lang="scss" scoped></style>
