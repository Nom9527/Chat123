<template>
  <van-form class="root-var w-full col box-border p-16" @submit="submitUpdatePwd" @failed="onValidateFail">
    <text class="label mt-20">{{ $t('user.new.pwd') }}</text>
    <van-field
      v-model="pwd"
      type="password"
      class="input-field"
      :placeholder="$t('user.new.pwd.set')"
      :rules="[{ pattern: /^.{6,24}$/, message: $t('user.pwd.hint'), trigger: 'onBlur' }]"
    />
    <text class="label mt-20">{{ $t('user.new.pwd.sure') }}</text>
    <van-field
      v-model="surePwd"
      type="password"
      class="input-field"
      :placeholder="$t('user.new.pwd.verify')"
      :rules="[{ validator: surePwdValidator, message: $t('user.pwd.same.error'), trigger: 'onBlur' }]"
    />

    <text class="label mt-20">{{ $t('user.verify.code') }}</text>
    <van-field
      v-model="code"
      type="text"
      clearable
      class="input-field"
      :placeholder="$t('user.verify.input')"
      :rules="[{ pattern: /^\d{4}$/, message: $t('user.verify.hint'), trigger: 'onBlur' }]"
    >
      <template #button>
        <text v-if="countDown > 0">{{ countDown }}s</text>
        <div v-else class="btn-verify" @click="clickSendVerify">{{ $t('user.verify.send') }}</div>
      </template>
    </van-field>

    <van-button class="common-btn bg-primary mt-40" native-type="submit">{{ $t('user.sure.confirm') }}</van-button>
  </van-form>
</template>
<script setup>
import { Form as VanForm, Field as VanField, Button as VanButton } from 'vant'
import { ref, toRefs } from 'vue'
import { useFeedback } from '@/composable/tools'
import useVerifyTimer from '@/composable/verify'
import { VERIFY_TYPE_PWD } from '@/composable/verify'
import { resetPassWord } from '@/api'
import { safeBack } from '@/router'

const props = defineProps({
  isUsePhone: {
    type: Boolean,
    default: false,
  },
  account: {
    type: String,
    default: '',
  },
})

const { isUsePhone, account } = toRefs(props)
const { countDown, sendVerifyParams } = useVerifyTimer()
const { requestWithLoading } = useFeedback()

const surePwdValidator = val => val == pwd.value
const onValidateFail = err => {}

const pwd = ref('')
const surePwd = ref('')
const code = ref('')

const submitUpdatePwd = values => {
  requestWithLoading(async () => {
    await resetPassWord({
      phone: account.value,
      newPassword: pwd.value,
      code: code.value,
    })
    safeBack()
  })
}

const clickSendVerify = () => {
  requestWithLoading(async () => {
    await sendVerifyParams({
      isEmail: !isUsePhone.value,
      account: account.value,
      type: VERIFY_TYPE_PWD,
    })
  })
}
</script>
<style lang="scss" scoped></style>
