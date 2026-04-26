<template>
  <a-modal v-model:open="isShow" width="50vw" title="修改密码" @ok="onClickOk" @cancel="onCancel">
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item label="账号" name="name">
        <a-input v-model:value="userInfo.username" disabled />
      </a-form-item>

      <a-form-item
        label="原密码"
        name="password"
        :rules="[{ required: true, message: '请输入原密码', whitespace: true }]">
        <a-input-password v-model:value="formState.password" />
      </a-form-item>

      <a-form-item
        label="新密码"
        name="newPassword"
        :rules="[{ required: true, pattern: /^.{6,24}$/, message: '请输入6~24位新密码', whitespace: true }]">
        <a-input-password v-model:value="formState.newPassword" />
      </a-form-item>

      <a-form-item
        label="确认密码"
        name="surePassword"
        :rules="[{ required: true, validator: surePwdValidator, trigger: 'blur' }]">
        <a-input-password v-model:value="formState.surePassword" />
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { reactive, ref, watch, toRefs } from 'vue'
import { useFeedback } from '@/composable'
import { updatePwd } from '@/api'
import { useUserStore } from '@/store'
import { storeToRefs } from 'pinia'
import { message } from 'ant-design-vue'

const props = defineProps({
  show: {
    type: Boolean,
    default: false
  }
})
const { show } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})
const emit = defineEmits(['update:show'])

const { userInfo } = storeToRefs(useUserStore())
const rForm = ref()
const formState = reactive({
  newPassword: '',
  surePassword: '',
  password: ''
})
const surePwdValidator = val =>
  formState.newPassword == formState.surePassword ? Promise.resolve() : Promise.reject('输入密码不一致')

const { requestWithLoading } = useFeedback()
const onClickOk = () => {
  rForm.value
    .validate()
    .then(() => {
      requestWithLoading(async () => {
        await updatePwd({
          newPassword: formState.newPassword,
          password: formState.password
        })
        message.success('修改成功')
        isShow.value = false
      })
    })
    .catch(e => {
      console.error('validate err:', e)
    })
}

const onCancel = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped></style>
