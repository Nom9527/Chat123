/**
 * 啟動時的一些操作
 */
import storage from 'store'
import { CACHE_INVITE_CODE } from '@/store/types'

const getUrlQuery = (queryName) => {
    const params = window.location.search.substring(1).split('&') || []
    let value
    params.some(it => {
        const arr = it.split('=') || []
        if (arr.length > 0 && arr[ 0 ] === queryName) {
            value = arr[ 1 ]
            return true
        }
        return false
    })
    return value
}

const inviteCode = getUrlQuery('inviteCode')

console.log('opened inviteCode: ', inviteCode)
if (inviteCode && inviteCode.length > 0) {
    storage.set(CACHE_INVITE_CODE, inviteCode)
} else if (window.location.pathname === '/home') {
    storage.set(CACHE_INVITE_CODE, '')
}