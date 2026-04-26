import global from './zh-HK/global'

import home from './zh-HK/home'
import zhHk from 'vant/es/locale/lang/zh-HK'

const components = {
  vantLocale: zhHk
}

export default {
  ...components,
  ...global,
  ...home
}
