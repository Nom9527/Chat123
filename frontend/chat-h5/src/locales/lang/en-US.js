import global from './en-US/global'

import home from './en-US/home'
import enUs from 'vant/es/locale/lang/en-US'

const components = {
  vantLocale: enUs
}

export default {
  ...components,
  ...global,
  ...home
}
