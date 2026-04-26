import { createI18n } from 'vue-i18n'
import storage from 'store'
import enUS from './lang/en-US'
import zhHK from './lang/zh-HK'
import zhCN from './lang/zh-CN'
import { APP_LANGUAGE, LANGUAGE_ZH_CN, LANGUAGE_EN_US } from '@/store/types'
import { Locale } from 'vant'
import { setDocumentTitle } from '@/utils'
import vantEnUS from 'vant/es/locale/lang/en-US'
import vantZhHk from 'vant/es/locale/lang/zh-HK'
import vantZhCN from 'vant/es/locale/lang/zh-CN'

const lang = navigator.language || navigator.userLanguage
const langPrefix = lang ? lang.substring(0, 2) : ''
const isZh = langPrefix.toLowerCase() === 'zh'

export const defaultLang = storage.get(APP_LANGUAGE, isZh ? LANGUAGE_ZH_CN : LANGUAGE_EN_US)

const messages = {
  'en-US': {
    ...enUS,
    ...vantEnUS
  },
  'zh-HK': {
    ...zhHK,
    ...vantZhHk
  },
  'zh-CN': {
    ...zhCN,
    ...vantZhCN
  }
}

const i18n = createI18n({
  locale: defaultLang,
  fallbackLocale: LANGUAGE_ZH_CN,
  legacy: false,// you must set `false`, to use Composition API
  globalInjection: true,
  allowComposition: true,
  messages
})

const loadedLanguages = [ defaultLang ]

function initDefaultLang () {
  const savedLang = storage.get(APP_LANGUAGE, null)
  if (!savedLang || savedLang.length === 0) {
    storage.set(APP_LANGUAGE, defaultLang)
  }
  vantLocales(defaultLang)
  setI18nLanguage(defaultLang)
}
initDefaultLang()

function setI18nLanguage (lang) {
  if (i18n.mode === 'legacy') {
    i18n.global.locale = lang
  } else {
    i18n.global.locale.value = lang
  }
  // axios.defaults.headers.common['Accept-Language'] = lang
  setDocumentTitle('Chat')
  document.querySelector('html').setAttribute('lang', lang)
  return lang
}

function vantLocales (lang) {
  if (lang === 'en-US') {
    Locale.use(lang, vantEnUS)
  } else if (lang === 'zh-HK') {
    Locale.use(lang, vantZhHk)
  } else if (lang === 'zh-CN') {
    Locale.use(lang, vantZhCN)
  }
}

export function loadLanguageAsync (lang = defaultLang) {
  return new Promise(resolve => {
    storage.set(APP_LANGUAGE, lang)
    if (i18n.locale !== lang) {
      if (!loadedLanguages.includes(lang)) {
        return import(`./lang/${lang}.js`).then(msg => {
          i18n.global.setLocaleMessage(lang, msg.default)
          loadedLanguages.push(lang)
          return setI18nLanguage(lang)
        })
      }
      vantLocales(lang)
      return resolve(setI18nLanguage(lang))
    }
    return resolve(lang)
  })
}

export default i18n
