<template>
  <van-nav-bar
    :title="title"
    :left-arrow="showBack"
    :fixed="!enableScroll"
    :placeholder="!enableScroll"
    :clickable="false"
    safe-area-inset-top
    class="root-nav"
    @click-left="safeBack"
  >
    <template v-if="!showBack" #left>
      <slot name="left"></slot>
    </template>
    <template #right>
      <slot name="right"></slot>
    </template>
  </van-nav-bar>
</template>
<script setup>
import { NavBar as VanNavBar } from 'vant'
import { toRefs, computed } from 'vue'
import { safeBack } from '@/router'
const props = defineProps({
  title: {
    type: String,
    default: '',
  },
  showBack: {
    type: Boolean,
    default: false,
  },
  enableScroll: {
    type: Boolean,
    default: false,
  },
})
const { enableScroll } = toRefs(props)
const position = computed(() => (enableScroll.value ? 'relative' : 'fixed'))
</script>
<style lang="scss" scoped>
// :deep(.van-nav-bar__title) {
//   line-height: 1;
// }
.root-nav {
  --van-nav-bar-height: 50px;
  --van-nav-bar-arrow-size: 24px;
  --van-nav-bar-title-text-color: var(--g-63);
  z-index: 999;
}

:deep(.van-hairline--bottom) {
  position: v-bind(position);
}
</style>
