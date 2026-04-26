<template>
  <a-layout-content class="box-border pt-48">
    <a-layout>
      <a-layout-content style="min-height: 240px">
        <router-view v-slot="{ Component }">
          <transition mode="out-in" name="fade-transform">
            <component :is="Component"></component>
          </transition>
        </router-view>
      </a-layout-content>
    </a-layout>
  </a-layout-content>
</template>
<script setup>
</script>
<style lang="scss" scoped>
.fade-transform-leave-active,
  .fade-transform-enter-active {
    transition: all 200ms;
  }

  .fade-transform-enter {
    opacity: 0;
    transform: translateY(30px);
  }

  .fade-transform-leave-to {
    opacity: 0;
    transform: translateY(-30px);
  }
</style>
