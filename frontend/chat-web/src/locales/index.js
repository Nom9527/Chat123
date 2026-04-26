import { createI18n } from 'vue-i18n'
import storage from 'store'
import enUS from './lang/en-US'
import zhCN from './lang/zh-CN'
import { APP_LANGUAGE, LANGUAGE_ZH_CN } from '@/store/types'

const lang = navigator.language || navigator.userLanguage
const langPrefix = lang ? lang.substring(0, 2) : ''
const isZh = langPrefix.toLowerCase() === 'zh'

// export const defaultLang = isZh ? LANGUAGE_ZH_CN : LANGUAGE_EN_US
export const defaultLang = isZh ? LANGUAGE_ZH_CN : LANGUAGE_ZH_CN

const messages = {
  'en-US': {
    ...enUS
  },
  'zh-CN': {
    ...zhCN
  }
}

const i18n = createI18n({
  locale: defaultLang,
  fallbackLocale: defaultLang,
  globalInjection: true,
  legacy: false,
  messages
})

const loadedLanguages = [ defaultLang ]

function setI18nLanguage (lang) {
  i18n.locale = lang
  // axios.defaults.headers.common['Accept-Language'] = lang
  document.querySelector('html').setAttribute('lang', lang)
  return lang
}

export function loadLanguageAsync (lang = defaultLang) {
  return new Promise(resolve => {
    storage.set(APP_LANGUAGE, lang)
    if (i18n.locale !== lang) {
      if (!loadedLanguages.includes(lang)) {
        return import(`./lang/${lang}.js`).then(langModule => {
          if (langModule) {
            i18n.setLocaleMessage(lang, langModule)
          }
          loadedLanguages.push(lang)
          return setI18nLanguage(lang)
        })
      }
      return resolve(setI18nLanguage(lang))
    }
    return resolve(lang)
  })
}

export default i18n
