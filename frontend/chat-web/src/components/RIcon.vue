<template>
  <i :class="className" aria-hidden="true"></i>
</template>
<script setup>
import { toRefs, computed } from 'vue'
const props = defineProps({
  icon: {
    type: String,
    default: ''
  },
  size: {
    type: String,
    default: '1x'
  }
})
const { icon, size } = toRefs(props)
const iconClass = computed(() => (`${icon.value}`.startsWith('ri-') ? icon.value : `ri-${icon.value}`))
const sizeClass = computed(() => (`${size.value}`.startsWith('ri-') ? size.value : `ri-${size.value}`))
const className = computed(() => `${iconClass.value} ${sizeClass.value}`)
</script>
<style lang="scss" scoped>
[class*='ri'] {
  font-size: 20px;
  vertical-align: -1px;
}
</style>
