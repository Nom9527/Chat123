<template>
  <div class="page">
    <title-bar title="用户注册" show-back></title-bar>
    <van-form
      ref="formRef"
      class="root-var w-full col box-border p-16"
      @submit="submitRegister"
      @failed="onValidateFail"
    >
      <!-- <van-tabs
        v-model:active="accountType"
        line-height="1px"
        color="#896C40"
        title-active-color="#896C40"
        title-inactive-color="#252525"
        class="relative"
      > -->
      <!-- <van-tab title="账号注册" :title-style="{ 'font-size': '18px', 'font-weight': 'bold' }">
          <div v-if="accountType == 0" class="w-full col mt-20">
            <text class="label">账号</text>
            <van-field
              v-model="name"
              class="input-field"
              type="number"
              placeholder="请输入账号"
              :rules="[{ validator: accountValidator, message: '请输入6-16个数字', trigger: 'onBlur' }]"
            />
          </div>
        </van-tab> -->
      <!-- <van-tab title="手机注册" :title-style="{ 'font-size': '18px', 'font-weight': 'bold' }"> -->
      <div class="w-full col mt-20">
        <text class="text-16">手机号</text>
        <div class="mt-8 w-full row center box-border">
          <van-field
            v-model="phone"
            name="phone"
            class="flex-1 input-field"
            :placeholder="$t('user.phone.hint')"
            type="tel"
            :rules="[
              {
                validator: phoneValidator,
                message: $t('user.phone.check'),
                trigger: 'onBlur',
              },
            ]"
          />
        </div>

        <div class="text-red text-10 mt-10">{{ $t('user.phone.warning') }}</div>
        <text class="label mt-16">{{ $t('user.verify.code') }}</text>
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
      <!-- </van-tab>
      </van-tabs> -->

      <text class="label mt-20">昵称</text>
      <van-field
        v-model="nickname"
        class="input-field"
        placeholder="请输入昵称"
        :rules="[{ pattern: /^.{2,16}$/, message: '请输入2-16个字符', trigger: 'onBlur' }]"
      />
      <text class="label mt-20">{{ $t('app.pwd') }}</text>
      <van-field
        v-model="pwd"
        type="password"
        class="input-field"
        placeholder="设置密码"
        :rules="[{ pattern: /^.{6,24}$/, message: $t('user.pwd.hint'), trigger: 'onBlur' }]"
      />
      <text class="label mt-20">{{ $t('app.pwd.sure') }}</text>
      <van-field
        v-model="surePwd"
        type="password"
        class="input-field"
        :placeholder="$t('app.pwd.sure.login')"
        :rules="[{ validator: surePwdValidator, message: $t('user.pwd.same.error'), trigger: 'onBlur' }]"
      />

      <van-button class="common-btn bg-primary mt-24" native-type="submit">{{ $t('user.sure.register') }}</van-button>
      <div class="text-g-7A text-center text-12 mt-20" @click="() => $router.replace('/login')">
        {{ $t('user.exist.account') }}
        <span class="text-yellow">{{ $t('user.now.login') }}</span>
      </div>
    </van-form>
  </div>
</template>
<script setup name="Register">
import TitleBar from '@/components/TitleBar.vue'
import { Form as VanForm, Field as VanField, Button as VanButton, Tab as VanTab, Tabs as VanTabs } from 'vant'
import { ref, computed } from 'vue'
import { register } from '@/api'
import { accountRegex, mobileRegex, useFeedback } from '@/composable/tools'
import { safeBack } from '@/router'
import { useUserStore } from '@/store'
import { VERIFY_TYPE_REGISTER } from '@/composable/verify'
import useVerifyTimer from '@/composable/verify'
import { storeToRefs } from 'pinia'
import storage from 'store'
import { CACHE_INVITE_CODE } from '@/store/types'
const { countDown, sendVerifyParams } = useVerifyTimer()

const formRef = ref()
const name = ref('')
const nickname = ref('')
const pwd = ref('')
const surePwd = ref('')
const phone = ref('')
const code = ref('')
const accountType = ref(0)
// 当前手机短信还无法使用
const isUsePhone = computed(() => accountType.value == 0)

const surePwdValidator = val => val == pwd.value
const accountValidator = val => accountRegex.test(val)
const phoneValidator = val => mobileRegex.test(val)

const onValidateFail = err => {
  console.error('onValidateFail err', err)
}

const { requestWithLoading } = useFeedback()
const user = useUserStore()
const { openedOtherInviteCode } = storeToRefs(user)
const { startLogin } = user

const submitRegister = () => {
  requestWithLoading(async () => {
    await register({
      username: name.value,
      nickname: nickname.value,
      phone: phone.value,
      inviteCode: openedOtherInviteCode.value,
      password: pwd.value,
      code: code.value,
      type: isUsePhone.value ? 2 : 1,
    })
    storage.set(CACHE_INVITE_CODE, '')
    // await startLogin({
    //   userName: name.value,
    //   password: pwd.value,
    //   type: 1,
    // })
    safeBack()
  })
}
const clickSendVerify = () => {
  formRef.value.validate('phone').then(() => {
    requestWithLoading(async () => {
      await sendVerifyParams({
        account: phone.value,
        type: VERIFY_TYPE_REGISTER,
        isEmail: false,
      })
    })
  })
}
</script>
<style lang="scss" scoped></style>
