import { defineStore } from 'pinia'
import { getDictByCodeKey } from '@/api'
import { CHAT_CONFIG_KEY } from '@/composable'

export const useCacheStore = defineStore('cache', {
    state: () => {
        return {
            liveUrl: null,
            licenseUrl: '',
            licenseKey: '',
        }
    },
    getter: {
    },
    actions: {
        async loadLiveDict () {
            const licenseResp = await getDictByCodeKey(CHAT_CONFIG_KEY, 'license_url')
            this.licenseUrl = licenseResp.dicValue
            const keyResp = await getDictByCodeKey(CHAT_CONFIG_KEY, 'license_key')
            this.licenseKey = keyResp.dicValue
            const addressResp = await getDictByCodeKey(CHAT_CONFIG_KEY, 'live_address')
            this.liveUrl = addressResp.dicValue
        }
    }
})