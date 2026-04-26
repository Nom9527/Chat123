import { defineStore } from 'pinia'
import storage from 'store'
import { ACCESS_TOKEN, CACHE_USER } from '@/store/types'
import { login, getUserInfo, logout } from '@/api'
import { isNull } from '@/utils'

export const useUserStore = defineStore('user', {
    state: () => ({
        token: storage.get(ACCESS_TOKEN, null),
        isUpdatedToken: false,
        userInfo: storage.get(CACHE_USER, {}) || {}
    }),
    getters: {
        userId: (state) => (state.userInfo || {}).id,
        deptName: (state) => (state.userInfo || {}).deptName,
        isLogin (state) {
            return !isNull((state.userInfo || {}).id) && !isNull(state.token)
        },
        // 是否是省级帐号
        isProvinceRole: (state) => true,
        // 是否是市级帐号
        isCityRole: (state) => true
    },
    actions: {
        async startLogin (params) {
            const resp = await login(params)
            const { token, expire } = resp || {}
            if (!token || !expire) throw Error('get token failed!')
            storage.set(ACCESS_TOKEN, token)
            this.token = token
            this.isUpdatedToken = true
            await this.loadUserInfo()
        },
        async loadUserInfo () {
            const info = await getUserInfo()
            if (info) {
                storage.set(CACHE_USER, info)
                this.userInfo = info
                this.login = true
            }
        },
        clear () {
            storage.set(CACHE_USER, null)
            storage.set(ACCESS_TOKEN, null)
            this.token = null
            this.userInfo = {}
            this.isUpdatedToken = false
            this.login = false
        },
        async exit () {
            try {
                await logout()
            } catch (err) {
                console.error('logout err', err)
            }
            this.clear()
        }
    }
})