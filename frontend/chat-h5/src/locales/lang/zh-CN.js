import global from './zh-CN/global'

import home from './zh-CN/home'
import zhCN from 'vant/es/locale/lang/zh-CN'

const components = {
  vantLocale: zhCN
}

export default {
  ...components,
  ...global,
  ...home
}
