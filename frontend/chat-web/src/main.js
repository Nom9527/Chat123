import { createApp } from 'vue'
import i18n from './locales'
import Antd from 'ant-design-vue'
import 'ant-design-vue/dist/reset.css'
import { LoadingPlugin } from 'vue-loading-overlay'
import 'vue-loading-overlay/dist/css/index.css'

import 'virtual:uno.css'

import { createPinia } from 'pinia'
import { router } from './router'
import App from './App.vue'
import './permissions'
import directives from './directives'
import VueDOMPurifyHTML from 'vue-dompurify-html';

import ContentCard from '@/components/ContentCard.vue'
import RIcon from '@/components/RIcon.vue'

const app = createApp(App)
app.use(Antd)
app.use(LoadingPlugin)

app.use(i18n)
app.use(router)
app.use(createPinia())

// 全局注册自定义组件
app.component('ContentCard', ContentCard)
app.component('RIcon', RIcon)

app.use(VueDOMPurifyHTML)
app.use(directives)

app.mount('#app')
