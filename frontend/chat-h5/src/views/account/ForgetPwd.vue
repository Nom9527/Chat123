<template>
  <div class="page">
    <title-bar title="修改密码" show-back=""></title-bar>
    <van-form
      v-if="!isSurePwdMode"
      ref="formRef"
      class="root-var w-full col box-border p-16"
      @submit="isSurePwdMode = true"
    >
      <div class="w-full col mt-20">
        <text class="text-16">重置密码</text>
        <div class="mt-8 w-full row center box-border">
          <van-field
            v-model="phone"
            class="flex-1 input-field"
            type="tel"
            :placeholder="$t('user.phone.hint')"
            :rules="[
              {
                validator: phoneValidator,
                message: $t('user.phone.check'),
                trigger: 'onSubmit',
              },
            ]"
          />
        </div>
      </div>

      <van-button class="common-btn bg-primary mt-80" native-type="submit">{{ $t('next.step') }}</van-button>
    </van-form>
    <div v-else class="w-full">
      <forget-login-pwd is-use-phone :account="account"></forget-login-pwd>
    </div>
  </div>
</template>
<script setup name="ForgetPwd">
import TitleBar from '@/components/TitleBar.vue'
import ForgetLoginPwd from './components/ForgetLoginPwd.vue'
import { Form as VanForm, Field as VanField, Tab as VanTab, Tabs as VanTabs, Button as VanButton } from 'vant'
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { mobileRegex } from '@/composable/tools'

const route = useRoute()
const phone = ref(route.query.phone)
const isSurePwdMode = ref(mobileRegex.test(phone.value))

const formRef = ref()
const account = computed(() => phone.value)
const phoneValidator = val => mobileRegex.test(val)
</script>
<style lang="scss" scoped></style>
