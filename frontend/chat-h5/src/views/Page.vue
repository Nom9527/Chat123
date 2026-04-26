<template>
  <div class="w-full flex flex-col">
    <router-view v-slot="{ Component }">
      <transition :name="$route.meta.tabBar ? '' : 'van-fade'">
        <!-- <keep-alive :include="keepAliveRouterName"> -->
        <component :is="Component"></component>
        <!-- </keep-alive> -->
      </transition>
    </router-view>
  </div>
</template>

<script setup name="Page">
import { useAppStore } from '@/store'

import { storeToRefs } from 'pinia'

const app = useAppStore()
const { keepAliveRouterName } = storeToRefs(app)
</script>

<style lang="scss" scoped>
::-webkit-scrollbar {
  width: 0;
  display: none;
}
</style>
