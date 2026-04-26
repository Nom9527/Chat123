<template>
  <a-modal v-model:open="isShow" width="50vw" :title="`修改邀请码`" @ok="onClickOk" @cancel="onCancel">
    <a-form ref="rForm" class="w-full box-border p-s-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item
        label="新邀请码"
        name="inviteCode"
        :rules="[{ required: true, message: '请输入新的邀请码', whitespace: true }]"
      >
        <a-input v-model:value="formState.inviteCode" :maxlength="120" />
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, reactive, watch, toRefs, computed } from 'vue'
import { useFeedback } from '@/composable'
import { updateInviteCode } from '@/api'
import { isNull, debounceFn } from '@/utils'

const props = defineProps({
  show: {
    type: Boolean,
    default: false,
  },
  item: {
    type: Object,
    default: () => {},
  },
})
const { show, item } = toRefs(props)
const detail = ref(item.value)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const emit = defineEmits(['update:show', 'success'])

const defaultForm = {
  inviteCode: '',
}

const rForm = ref()
const formState = reactive(defaultForm)
watch(
  item,
  v => {
    detail.value = v
    Object.assign(formState, !isNull(v) ? v : defaultForm)
    formState.inviteCode = v.userNo || ''
  },
  { immediate: true }
)

const { requestWithLoading } = useFeedback()
const onClickOk = debounceFn(() => {
  rForm.value
    .validate()
    .then(() => {
      requestWithLoading(async () => {
        await updateInviteCode({ ...formState })
        emit('success')
        isShow.value = false
        onCancel()
      })
    })
    .catch(e => {
      console.error('validate err:', e)
    })
})

const onCancel = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="less" scoped></style>
