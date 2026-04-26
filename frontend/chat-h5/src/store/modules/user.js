import { defineStore } from 'pinia'
import storage from 'store'
import { ACCESS_TOKEN, CACHE_USER, CACHE_INVITE_CODE } from '@/store/types'
import { login, refreshToken, getUserInfo } from '@/api'
import { isNull } from '@/utils'

export const useUserStore = defineStore('user', {
    state: () => ({
        token: storage.get(ACCESS_TOKEN, null),
        isUpdatedToken: false,
        userInfo: storage.get(CACHE_USER, {}) || {}
    }),
    getters: {
        userId: (state) => (state.userInfo || {}).id,
        isLogin (state) {
            return !isNull((state.userInfo || {}).id) && !isNull(state.token)
        },
        mobile: (state) => state.userInfo?.phone,
        header: (state) => state.userInfo?.photo,
        nickname: (state) => state.userInfo?.nickName,
        isAdmin: (state) => parseInt(state.userInfo?.role) === 1,
        openedOtherInviteCode: (state) => storage.get(CACHE_INVITE_CODE, '') || ''
    },
    actions: {
        async startLogin (params) {
            const resp = await login(params)
            const { token } = resp || {}
            if (!token) throw Error('get token failed!')
            storage.set(ACCESS_TOKEN, token)
            this.token = token
            this.isUpdatedToken = true
            await this.loadDataInfo()
        },
        async autoLogin () {
            const token = storage.get(ACCESS_TOKEN, null)
            if (!token) throw Error('cache token null!')
            await refreshToken()
            this.loadDataInfo()
            this.isUpdatedToken = true
        },
        async loadDataInfo () {
            await this.loadUserInfo()
        },
        async loadUserInfo () {
            const info = await getUserInfo()
            if (info) {
                storage.set(CACHE_USER, info)
                this.userInfo = info
            }
        },
        clear () {
            storage.set(CACHE_USER, null)
            storage.set(ACCESS_TOKEN, null)
            this.token = null
            this.userInfo = {}
            this.isUpdatedToken = false
        },
        exit () {
            this.clear()
        }
    }
})