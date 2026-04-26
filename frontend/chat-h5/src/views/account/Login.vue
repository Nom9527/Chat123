<template>
  <div class="page">
    <title-bar title="登录"></title-bar>
    <van-form ref="formRef" class="root-var w-full col box-border p-16" @submit="submitLogin" @failed="onValidateFail">
      <!-- <van-tabs
        v-model:active="accountType"
        line-height="1px"
        color="#896C40"
        title-active-color="#896C40"
        title-inactive-color="#252525"
        class="relative"
      > -->
      <!-- <van-tab title="账号登录" :title-style="{ 'font-size': '18px', 'font-weight': 'bold' }">
          <div v-if="accountType == 0" class="w-full col mt-16 relative">
            <text class="text-16">账号</text>
            <div class="mt-10 w-full row center box-border relative">
              <van-field
                v-model="username"
                class="input-field"
                type="number"
                placeholder="请输入账号"
                :rules="[{ validator: accountValidator, message: '请输入6-16个字符', trigger: 'onBlur' }]"
              />
            </div>
          </div>
        </van-tab> -->
      <!-- <van-tab title="手机号登录" :title-style="{ 'font-size': '18px', 'font-weight': 'bold' }"> -->
      <div class="w-full col mt-16 relative">
        <text class="text-16">手机号</text>
        <div class="mt-10 w-full row center box-border relative">
          <van-field
            v-model="phone"
            name="phone"
            class="flex-1 input-field"
            type="tel"
            :placeholder="$t('user.phone.hint')"
            :rules="[
              {
                validator: mobileValidator,
                message: $t('user.phone.check'),
                trigger: 'onSubmit',
              },
            ]"
          />
        </div>
      </div>
      <!-- </van-tab> -->
      <!-- </van-tabs> -->

      <text class="text-16 mt-20 mb-10">{{ $t('app.pwd') }}</text>
      <van-field
        v-model="pwd"
        :type="showPwd ? 'text' : 'password'"
        class="input-field"
        autocomplete="current-password"
        placeholder="请输入密码"
        :right-icon="showPwd ? 'eye-o' : 'closed-eye'"
        :rules="[{ pattern: /^.{6,24}$/, message: $t('user.pwd.hint'), trigger: 'onBlur' }]"
        @click-right-icon="() => (showPwd = !showPwd)"
      />

      <div v-if="enablePhone" class="w-full col mt-20">
        <text class="label">{{ $t('user.verify.code') }}</text>
        <van-field
          v-model="code"
          type="text"
          clearable
          class="input-field"
          :placeholder="$t('user.verify.input')"
          :rules="[{ pattern: /^\d{4}$/, message: $t('user.verify.hint'), trigger: 'onSubmit' }]"
        >
          <template #button>
            <text v-if="countDown > 0">{{ countDown }}s</text>
            <div v-else class="btn-verify" @click="clickSendVerify">{{ $t('user.verify.send') }}</div>
          </template>
        </van-field>
      </div>

      <van-button class="common-btn bg-primary mt-40" native-type="submit">{{ $t('user.sure.login') }}</van-button>
      <div class="w-full row justify-between text-12 mt-20">
        <div class="text-g-7A" @click="() => $router.replace('/register')">
          {{ $t('user.no.account') }}
          <span class="text-yellow">{{ $t('user.register.now') }}</span>
        </div>
        <text class="text-primary" @click="() => $router.push('/forgetPwd')">
          {{ $t('user.forget.pwd') }}
        </text>
      </div>
    </van-form>
  </div>
</template>
<script setup name="Login">
import TitleBar from '@/components/TitleBar.vue'
import { Form as VanForm, Field as VanField, Button as VanButton, Tab as VanTab, Tabs as VanTabs } from 'vant'
import { ref, computed } from 'vue'
import { accountRegex, mobileRegex, useFeedback } from '@/composable/tools'
import { safeBack } from '@/router'
import { useUserStore } from '@/store'
import useVerifyTimer from '@/composable/verify'
import { VERIFY_TYPE_LOGIN } from '@/composable/verify'

// 当前手机短信还无法使用
const enablePhone = ref(false)

const phone = ref('')
const username = ref('')
const pwd = ref('')
const code = ref('')

const accountType = ref(0)
const isUsePhone = computed(() => accountType.value == 0)

const formRef = ref()

const verifyTimer = useVerifyTimer()
const { countDown, sendVerifyParams } = verifyTimer

const showPwd = ref(false)

const accountValidator = val => accountRegex.test(val)
const mobileValidator = val => mobileRegex.test(val)

const onValidateFail = err => {}

const { requestWithLoading } = useFeedback()
const { startLogin } = useUserStore()

const submitLogin = () => {
  requestWithLoading(async () => {
    await startLogin({
      userName: isUsePhone.value ? phone.value : username.value,
      password: pwd.value,
      code: code.value,
      type: isUsePhone.value ? 2 : 1,
    })
    safeBack()
  })
}

const clickSendVerify = () => {
  formRef.value.validate('phone').then(() => {
    requestWithLoading(async () => {
      await sendVerifyParams({
        account: phone.value,
        type: VERIFY_TYPE_LOGIN,
      })
    })
  })
}
</script>
<style lang="scss" scoped>
.input-field {
  @apply text-12 bg-g-F1 rounded-10;
}
</style>
