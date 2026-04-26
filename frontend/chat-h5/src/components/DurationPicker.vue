<template>
  <van-popup v-model:show="isShow" safe-area-inset-bottom close-on-click-overlay position="bottom" @closed="onClosed">
    <van-picker v-model="duration" :columns="columns" @cancel="onCancel" @confirm="onConfirm" />
  </van-popup>
</template>
<script setup>
import { Picker as VanPicker, Popup as VanPopup } from 'vant'
import { computed, ref, toRefs, watch } from 'vue'

const props = defineProps({
  title: {
    type: String,
    default: '選擇時長'
  },
  show: {
    type: Boolean,
    default: false
  },
  maxDuration: {
    type: Number,
    default: 60
  }
})
const { show, maxDuration } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const emit = defineEmits(['update:show', 'duration'])

const columns = computed(() => {
  const minutes = []
  const seconds = []
  for (let index = 0; index <= 59; index++) {
    seconds.push({ text: `${index}`, value: index })
  }
  const maxMinutes = parseInt(Math.max(maxDuration.value / 60, 1))
  for (let index = 1; index <= maxMinutes; index++) {
    minutes.push({ text: `${index}`, value: index })
  }
  return [[...minutes], [...seconds]]
})
const duration = ref([])
const onConfirm = () => {
  isShow.value = false
  const minutes = columns.value[0][duration.value[0] - 1]
  const seconds = columns.value[1][duration.value[1]]
  emit('duration', { minutes: minutes.value, seconds: seconds.value })
}

const onCancel = () => {
  isShow.value = false
}

const onClosed = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped></style>
