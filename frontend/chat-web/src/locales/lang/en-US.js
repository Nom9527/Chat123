import global from './en-US/global'

import home from './en-US/home'
import enUs from 'ant-design-vue/es/locale/en_US'

const components = {
  antLocale: enUs
}

export default {
  ...components,
  ...global,
  ...home
}
