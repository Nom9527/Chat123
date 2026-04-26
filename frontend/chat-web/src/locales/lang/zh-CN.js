import global from './zh-CN/global'

import home from './zh-CN/home'
import zhCN from 'ant-design-vue/es/locale/zh_CN'

const components = {
  antLocale: zhCN
}

export default {
  ...components,
  ...global,
  ...home
}
