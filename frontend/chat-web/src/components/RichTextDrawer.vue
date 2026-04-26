<template>
  <a-drawer v-model:open="isShow" width="64vw" :title="title" @close="onCancel">
    <div class="w-full p-4 overflow-hidden" v-dompurify-html="html"></div>
  </a-drawer>
</template>
<script setup>
import { ref, watch, toRefs } from 'vue'

const emit = defineEmits(['update:show'])

const props = defineProps({
  show: {
    type: Boolean,
    default: false,
  },
  title: {
    type: String,
    default: '',
  },
  html: {
    type: String,
    default: '',
  },
})
const { show } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})
const onCancel = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped></style>
