<template>
  <van-popup
    v-model:show="isShow"
    safe-area-inset-bottom
    close-on-click-overlay
    round
    teleport="#app"
    position="bottom"
    @closed="onClosed">
    <div class="w-full col box-border pt-32">
      <van-password-input :value="value" :length="6" :info="$t('user.safe.hint')" />
      <van-number-keyboard v-model="value" show safe-area-inset-bottom />
    </div>
  </van-popup>
</template>
<script setup>
import { Popup as VanPopup, PasswordInput as VanPasswordInput, NumberKeyboard as VanNumberKeyboard } from 'vant'
import { ref, toRefs, watch } from 'vue'

const props = defineProps({
  show: {
    type: Boolean,
    default: false
  }
})
const emit = defineEmits(['update:show', 'input'])
const value = ref('')
const { show } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  value.value = ''
  isShow.value = v
})
watch(value, v => {
  if (v.length >= 6) {
    emit('input', v)
    isShow.value = false
  }
})
const onClosed = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped>
:deep(.van-number-keyboard) {
  position: relative;
}
</style>
