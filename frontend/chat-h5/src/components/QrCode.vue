<template>
  <canvas id="qr-canvas" :width="`${size}px`" :height="`${size}px`"></canvas>
</template>
<script setup>
import QRCode from 'qrcode'
import { toRefs, onMounted } from 'vue'
const props = defineProps({
  size: {
    type: Number,
    default: 90
  },
  data: {
    type: String,
    default: ''
  }
})
const { data } = toRefs(props)
const createQR = () => {
  const canvas = document.getElementById('qr-canvas')
  QRCode.toCanvas(canvas, data.value)
}
onMounted(() => {
  createQR()
})
</script>
<style lang="scss" scoped></style>
