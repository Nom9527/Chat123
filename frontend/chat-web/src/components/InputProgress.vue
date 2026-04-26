<template>
  <div class="row">
    <a-form-item :label="label" name="progress">
      <a-input-number v-model:value="progress" :min="0" :precision="0" @change="onInputProgress">
        <template #addonAfter>%</template>
      </a-input-number>
    </a-form-item>
    <a-progress class="ml-8" :percent="parseInt(progress)" type="circle" :size="36" />
  </div>
</template>
<script setup>
import { ref, toRefs, watch } from 'vue'
const props = defineProps({
  label: {
    type: String,
    default: ''
  },
  modelValue: {
    type: String,
    default: ''
  }
})
const { modelValue } = toRefs(props)
const progress = ref('')
const emit = defineEmits(['update:modelValue'])
watch(
  modelValue,
  v => {
    progress.value = v
  },
  { immediate: true }
)
const onInputProgress = e => {
  if (+progress.value > 100) {
    progress.value = 100
  }
  if (+progress.value < 0) {
    progress.value = 0
  }
  emit('update:modelValue', `${progress.value}`)
}
</script>
<style lang="scss" scoped></style>
