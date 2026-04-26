<template>
  <view class="shrink-0">
    <van-image v-if="hasUrl" round fit="cover" :width="size" :height="size" :src="src"></van-image>
    <div
      v-else
      class="rounded-full row flex-center"
      :style="[{ background: genColor }, { width: `${size}px` }, { height: `${size}px` }]"
    >
      <text class="font-bold text-white" :style="[{ 'font-size': `${fontSize}px` }]">{{ firstText }}</text>
    </div>
  </view>
</template>
<script setup>
import { computed, onMounted, toRefs } from 'vue'
import { md5 } from 'js-md5'

const props = defineProps({
  src: {
    type: String,
    default: '',
  },
  name: {
    type: String,
    default: '',
  },
  size: {
    type: String,
    default: '36',
  },
  bgColor: {
    type: String,
    default: '',
  },
  subSize: {
    type: Number,
    default: 1,
  },
})
const { name, size, subSize, src, bgColor } = toRefs(props)
const hasUrl = computed(() => src.value && src.value.length > 0)
const fontSize = computed(() => Math.max(parseInt(size.value / 2), 12))
const firstText = computed(() => {
  if (name.value && name.value.length > 0) {
    return name.value.substring(0, Math.min(subSize.value, name.value.length))
  }
  return 'A'
})

const genColor = computed(() => {
  let color = ''
  if (firstText.value && firstText.value.length > 0) {
    color = `#${md5(firstText.value).substring(0, 6)}`
  }
  return color || bgColor.value || '#005FA5'
})
</script>
<style lang="scss" scoped></style>
