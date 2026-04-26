<template>
  <van-form class="root-var w-full col" @submit="submitUpdate">
    <text class="label">{{ $t('user.old.pwd') }}</text>
    <van-field
      v-model="oldPwd"
      type="password"
      class="input-field"
      :placeholder="$t('user.old.pwd.input')"
      :rules="[{ pattern: /^.{6,24}$/, message: $t('user.pwd.hint'), trigger: 'onBlur' }]"
    />

    <text class="label mt-20">{{ $t('user.new.pwd') }}</text>
    <van-field
      v-model="newPwd"
      type="password"
      class="input-field"
      :max-length="updateType === TYPE_LOGIN_PWD ? 24 : 6"
      :placeholder="updateType === TYPE_LOGIN_PWD ? $t('user.pwd.placeholder') : $t('user.safe.placeholder')"
      :rules="[{ pattern: /^.{6,20}$/, message: $t('user.pwd.hint'), trigger: 'onBlur' }]"
    />

    <text class="label mt-20">{{ $t('user.new.pwd.sure') }}</text>
    <van-field
      v-model="surePwd"
      type="password"
      class="input-field"
      max-length="24"
      :placeholder="$t('user.new.pwd.sure')"
      :rules="[{ validator: surePwdValidator, message: $t('user.pwd.same.error'), trigger: 'onBlur' }]"
    />

    <router-link class="w-full mt-20 text-g-63 text-24" to="/forgetPwd">
      {{ $t('user.pwd.forget') }}
      <span class="text-yellow">{{ $t('user.pwd.find') }}</span>
    </router-link>
    <van-button native-type="submit" class="common-btn mt-40 bg-primary">{{ $t('user.sure.update') }}</van-button>
  </van-form>
</template>
<script setup>
import { Form as VanForm, Field as VanField, Button as VanButton } from 'vant'
import { ref } from 'vue'
import { useFeedback } from '@/composable/tools'
import { updatePwd } from '@/api'
import { safeBack } from '@/router'
import i18n from '@/locales'
const { t } = i18n.global
const oldPwd = ref('')
const newPwd = ref('')
const surePwd = ref('')
const surePwdValidator = val => val == newPwd.value

const { requestWithLoading, showSuccess } = useFeedback()
const submitUpdate = () => {
  requestWithLoading(async () => {
    await updatePwd({
      newPassword: newPwd.value,
      currentPassword: oldPwd.value,
    })
    await showSuccess(t('update.success'))
    safeBack()
  })
}
</script>
<style lang="scss" scoped></style>
