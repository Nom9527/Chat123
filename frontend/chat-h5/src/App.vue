<template>
  <div id="app">
    <router-view />
  </div>
</template>
<script setup>
import { useRouter } from 'vue-router'
import { useAppStore, useUserStore, useWebSocketStore } from '@/store'
import { CLOSE_LOGOUT } from '@/store/types'
import { storeToRefs } from 'pinia'
import { watch } from 'vue'
import { useFeedback } from '@/composable/tools'
import i18n from '@/locales'
const { t } = i18n.global

const app = useAppStore()
const { updateIncludeNames } = app
updateIncludeNames()

const router = useRouter()
const user = useUserStore()
const { isLogin, userId } = storeToRefs(user)
const allowList = ['Frame', 'Page', '404', 'Article', 'RefreshPage', 'Login', 'ForgetPwd', 'Register', 'UpdatePwd']
const { showConfirm } = useFeedback()

router.beforeEach((to, from, next) => {
  // const color = primaryThemePages.includes(to?.name) ? '#896C40' : '#fffffe'
  // window.document.querySelector('meta[name="theme-color"]').setAttribute('content', color)
  if (isLogin.value) {
    const redirect = decodeURIComponent(from.query.redirect || to.path)
    if (to.path === redirect) {
      // set the replace: true so the navigation will not leave a history record
      next()
    } else {
      // 跳转到目的路由
      next({ path: redirect })
    }
  } else {
    const allows = allowList
    if (allows.includes(to.name)) {
      next()
    } else {
      user
        .autoLogin()
        .then(res => {
          console.error('auto login success', res)
          next()
        })
        .catch(err => {
          console.error('auto login error', err)
          // 默认登录
          next({ path: '/login', query: { redirect: '/home' } })
          user.exit()
          // showConfirm({
          //   title: t('tips'),
          //   message: t('app.login.hint'),
          //   confirmText: t('app.login.go'),
          //   success: () => {
          //     next({ path: '/login', query: { redirect: to.fullPath } })
          //     user.exit()
          //   },
          //   fail: () => {
          //     if (!allows.includes(from.name)) {
          //       next({ path: '/', replace: true })
          //     }
          //   },
          // })
        })
    }
  }
})

const { connectSocket, closeSocket } = useWebSocketStore()
watch(
  userId,
  v => {
    console.log('watch userId and connect', v)
    try {
      if (v) {
        connectSocket()
      } else {
        closeSocket(CLOSE_LOGOUT)
      }
    } catch (err) {
      console.error('websocket error', err)
    }
  },
  { immediate: true },
)
</script>
<style lang="scss">
@import 'assets/style/global.scss';
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
</style>
