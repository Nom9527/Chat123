import { createApp } from 'vue'
import { router } from './router'
import i18n from './locales'
import { vLongPress } from '@/composable/longPress'

import { Toast, Dialog, Notify, Image as VanImage, Lazyload, Icon as VanIcon } from 'vant'

import 'virtual:uno.css'

import '@vant/touch-emulator'

import App from './App.vue'
import { createPinia } from 'pinia'
import './core/launch'

const isMobile = /Android|webOS|iPhone|iPad|BlackBerry/i.test(navigator.userAgent)
if (import.meta.env.VITE_APP_MODE !== 'production' && isMobile) {
import('vconsole').then(module => {
    const VConsole = module.default
    window.vConsole = new VConsole()
})
}

const app = createApp(App)
app.use(router)
app.use(i18n)
app.use(createPinia())

app.use(Toast)
app.use(Dialog)
app.use(Notify)
app.use(VanImage)
app.use(Lazyload)
app.use(VanIcon)

// 注册自定义指令
app.directive('long-press', vLongPress)

app.mount('#app')
