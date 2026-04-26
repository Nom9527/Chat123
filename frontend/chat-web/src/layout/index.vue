<template>
  <a-layout class="min-h-screen">
    <top-header class="fixed z-20 w-full top-0"></top-header>
    <a-layout-content>
      <a-layout has-sider>
        <left-side
          v-if="isShowLeft"
          v-model:width="sideWidth"
          style="position: fixed;"
          class="h-screen fixed z-10 left-0 top-48 bottom-0 overflow-auto"></left-side>
        <right-content class="box-border transition-all" :style="[{ 'padding-left': `${sideWidth}px` }]"></right-content>
      </a-layout>
    </a-layout-content>
  </a-layout>
</template>
<script setup>
import { ref } from 'vue'
import TopHeader from './TopHeader.vue'
import LeftSide from './LeftSide.vue'
import RightContent from './RightContent.vue'

const isShowLeft = ref(true)
const sideWidth = ref(200)
</script>
<style lang="scss" scoped>
.ant-layout-sider{
  position: fixed;
}
</style>
