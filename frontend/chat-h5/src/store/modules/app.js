import { defineStore } from 'pinia'
import storage from 'store'
import { APP_LANGUAGE, LANGUAGE_ZH_HK, CACHE_PAGE_PARAMS } from '@/store/types.js'
import { loadLanguageAsync } from '@/locales'
import { router } from '@/router'

export const useAppStore = defineStore('app', {
    state: () => ({
        lang: storage.get(APP_LANGUAGE, LANGUAGE_ZH_HK),
        pageParams: JSON.parse(storage.get(CACHE_PAGE_PARAMS, '{}')),
        includeNames: []
    }),
    getters: {
        getLang: (state) => state.lang,
        getPageParams: (state) => {
            return (key) => state.pageParams[ key ]
        },
        keepAliveRouterName: (state) => state.includeNames.map(item => item.name).join(',')
    },
    actions: {
        setLang (lang) {
            this.lang = lang
            return new Promise((resolve, reject) => {
                loadLanguageAsync(lang).then(() => {
                    resolve()
                }).catch((e) => {
                    reject(e)
                })
            })
        },
        updateIncludeNames () {
            this.includeNames.splice(0, this.includeNames.length)
            router.options.routes.forEach(item => {
                if (item.children) {
                    this.includeNames.push(...item.children.filter(item => item.meta.keepAlive))
                }
            })
        },
        updateKeepAlive (name, keepAlive = false) {
            router.getRoutes().forEach(item => {
                if (item.name == name) {
                    item.meta.keepAlive = keepAlive
                    this.updateIncludeNames()
                }
            })
        },
        setPageParams (key, value) {
            this.pageParams[ key ] = value
            storage.set(CACHE_PAGE_PARAMS, JSON.stringify(this.pageParams))
        },
        delPageParams (key) {
            delete this.pageParams[ key ]
            storage.set(CACHE_PAGE_PARAMS, JSON.stringify(this.pageParams))
        }
    }
})
