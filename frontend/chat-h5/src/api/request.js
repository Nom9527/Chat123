import axios from 'axios'
import storage from 'store'
import { useAppStore, useUserStore } from '@/store'
import { ACCESS_TOKEN, ACCESS_UK } from '@/store/types'
import FingerprintJS from '@fingerprintjs/fingerprintjs'
import i18n from '@/locales'
import { showFailToast, showDialog } from 'vant'
import { uuid } from '@/utils'
import { router } from '@/router'
import { nextTick } from 'vue'

const service = axios.create({
    baseURL: import.meta.env.VITE_APP_BASE_API,
    timeout: 180000
})

// request
service.interceptors.request.use(async config => {
    const token = storage.get(ACCESS_TOKEN)
    if (token) {
        config.headers[ 'Authorization' ] = token
    }
    let uk = storage.get(ACCESS_UK)
    if (!uk || uk.length === 0) {
        const fp = await FingerprintJS.load()
        const result = await fp.get()
        uk = result.visitorId
        if (!uk || uk.length === 0) {
            uk = uuid()
        }
        storage.set(ACCESS_UK, uk)
    }
    config.headers[ 'uk' ] = uk
    const app = useAppStore()
    config.headers[ 'language' ] = app.lang
    return config
}, error => {
    return Promise.reject(error)
})

const errorHandler = (error) => {
    if (error.response) {
        const { data, status } = error.response
        switch (status) {
            case 403:
                showFailToast(data.message || i18n.global.t('permission.error'))
                break
            case 404:
                showFailToast(data.message || i18n.global.t('url.error'))
                break
            default:
                break
        }
    }
    return Promise.reject(error)
}

// response
service.interceptors.response.use(response => {
    return response.data
}, errorHandler)

export const createRequest = (url, params, method) => {
    return new Promise((resolve, reject) => {
        const query = {
            url: url,
            method: method
        }
        if (method === 'get') {
            query.params = params
        } else {
            query.data = params
        }
        service(query).then(res => {
            const { status, content, message } = res || {}
            if (+status === 1000) {
                resolve(content)
            } else if (+status === 304) {
                // token is invalid clear
                // showFailToast('用户信息过期，请重新登录')
                const user = useUserStore()
                user.clear()
                router.replace({ path: '/login', query: { redirect: '/home' } })
                location.reload()
                reject(Error(`${message || ''}`))
                // showDialog({
                //     title: '提示',
                //     message: '用户信息过期，请重新登录',
                //     allowHtml: true,
                //     confirmButtonText: '重新登录',
                //     confirmButtonColor: '#896C40',
                //     className: 'confirm-dialog',
                //     closeOnClickOverlay: false
                // }).then(() => {
                //     const user = useUserStore()
                //     user.clear()
                //     router.replace({ path: '/login' })
                // }).finally(() => {
                //     reject(Error(`${message || ''}`))
                // })
            } else {
                const msg = i18n.global.te(`result.error.${status}`) ? i18n.global.t(`result.error.${status}`) : message
                reject(Error(`${msg || ''}`))
            }
        }).catch(err => {
            reject(err)
        })
    })
}

export const post = (url, params) => {
    return createRequest(url, params, 'post')
}

export const put = (url, params) => {
    return createRequest(url, params, 'put')
}

export const get = (url, params) => {
    return createRequest(url, params, 'get')
}

export const del = (url, params) => {
    return createRequest(url, params, 'delete')
}

export const uploadImage = (formData) => {
    return new Promise((resolve, reject) => {
        const config = {
            headers: { 'Content-Type': 'multipart/form-data' }
        }
        config.headers[ 'Authorization' ] = storage.get(ACCESS_TOKEN)
        axios.post('/api/sys/file/upload', formData, config).then(result => {
            const { data } = result
            const { status, content, message } = data || {}
            if (+status === 1000) {
                resolve(content)
            } else {
                const msg = i18n.global.te(`result.error.${code}`) ? i18n.global.t(`result.error.${code}`) : message
                reject(Error(`${msg || ''}`))
            }
        }).catch(err => {
            reject(err)
        })
    })
}