import axios from 'axios'
import storage from 'store'
import { useAppStore, useUserStore, useAsyncRouter } from '@/store'
import { ACCESS_TOKEN } from '@/store/types'
import i18n from '@/locales'
import { message } from 'ant-design-vue'
import { router, resetRouter } from '@/router'

const service = axios.create({
    baseURL: import.meta.env.VITE_APP_BASE_API,
    timeout: 30000
})

// request
service.interceptors.request.use(async config => {
    const token = storage.get(ACCESS_TOKEN)
    if (token) {
        config.headers[ 'Authorization' ] = token
    }
    const app = useAppStore()
    config.headers[ 'language' ] = app.lang ? app.lang.substr(0, 2) : 'en'
    return config
}, error => {
    return Promise.reject(error)
})

const errorHandler = (error) => {
    if (error.response) {
        const { data, status } = error.response
        switch (status) {
            case 403:
                message.error(data.message || '权限异常')
                break
            case 404:
                message.error(data.message || '路径错误')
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
            const { status, content, message } = res
            if (+status === 1000) {
                resolve(content)
            } else if (+status === 304) {
                // token is invalid clear
                const user = useUserStore()
                user.clear()
                const asyncRouter = useAsyncRouter()
                asyncRouter.$reset()
                resetRouter()
                router.replace({ path: '/login', query: { redirect: '/' } })
                reject(Error(`${message || ''}`))
            } else {
                const m = i18n.global.te(`result.error.${status}`) ? i18n.global.t(`result.error.${status}`) : message
                reject(Error(`${m || message || ''}`))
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

export const uploadFile = (formData) => {
    return new Promise((resolve, reject) => {
        const config = {
            headers: { 'Content-Type': 'multipart/form-data' }
        }
        config.headers[ 'Authorization' ] = storage.get(ACCESS_TOKEN)
        axios.post('/admin/sys/file/upload', formData, config).then(result => {
            const { data } = result
            const { status, message } = data || {}
            if (+status === 1000) {
                resolve((data || {}).content)
            } else {
                const msg = i18n.global.te(`result.error.${status}`) ? i18n.global.t(`result.error.${status}`) : message
                reject(Error(`${msg || message || ''}`))
            }
        }).catch(err => {
            reject(err)
        })
    })
}