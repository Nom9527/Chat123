<template>
  <div class="w-screen h-screen flex-center bg">
    <a-row class="w-full h-full" align="middle" :gutter="32" justify="center" wrap>
      <a-col :span="12" :sm="8" class="row flex-center">
        <div class="w-full max-w-[480px] h-full col center box-border p-24 bg-white rounded-16">
          <!-- <img class="w-[78px]" src="/images/logo.svg" /> -->
          <text class="text-black-1f text-16 font-bold mt-8">管理后台</text>

          <a-form class="w-full mt-12" :model="formState" label-wrap layout="vertical" @finish="onFinish">
            <a-form-item
              label="账号"
              name="userName"
              :rules="[{ required: true, message: '请输入账号', whitespace: true }]"
              @change="onNameChange">
              <a-input v-model:value="formState.userName" />
            </a-form-item>

            <a-form-item
              label="密码"
              name="password"
              :rules="[{ required: true, message: '请输入密码', whitespace: true }]">
              <a-input-password v-model:value="formState.password" />
            </a-form-item>

            <a-form-item
              label="验证码"
              name="code"
              :rules="[{ required: true, message: '请输入验证码', whitespace: true }]">
              <a-row :gutter="16">
                <a-col :span="14">
                  <a-input v-model:value="formState.code" allowClear />
                </a-col>
                <a-col :span="10">
                  <img :src="captchaPath" @click="loadCaptcha" />
                </a-col>
              </a-row>
            </a-form-item>

            <a-form-item name="remember" :wrapper-col="{ span: 16 }">
              <a-checkbox v-model:checked="rememberPwd">记住密码</a-checkbox>
            </a-form-item>

            <a-form-item>
              <a-button type="primary" size="large" block html-type="submit">登录</a-button>
            </a-form-item>
          </a-form>
        </div>
      </a-col>
    </a-row>
  </div>
</template>
<script setup name="login">
import { useUserStore } from '@/store'
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useFeedback } from '@/composable'
import storage from 'store'
import { uuid } from '@/utils'
import { debounce } from 'lodash'

const formState = reactive({
  userName: '',
  password: '',
  code: '',
  uuid: uuid()
})

const rememberPwd = ref(true)
const captchaPath = ref('')
const user = useUserStore()
const { startLogin } = user
const router = useRouter()

const loadCaptcha = debounce(
  () => {
    formState.uuid = uuid()
    captchaPath.value = `/admin/login/captcha?uuid=${formState.uuid}`
  },
  1000,
  { leading: true, trailing: false }
)

const onNameChange = e => {
  formState.password = storage.get(formState.userName, '')
}

const { requestWithLoading } = useFeedback()

const onFinish = values => {
  requestWithLoading(
    async () => {
      await startLogin({ ...formState })
      if (rememberPwd.value) {
        storage.set(formState.username, formState.password)
      }
      router.replace({ path: '/' })
    },
    {
      fail: () => {
        loadCaptcha()
      }
    }
  )
}

onMounted(() => {
  loadCaptcha()
})
</script>
<style lang="scss" scoped>
.bg{
  background-image: linear-gradient(to top, #ebbba7 0%, #cfc7f8 100%);
}
</style>
