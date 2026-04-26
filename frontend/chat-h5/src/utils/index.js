import { isNumber } from 'lodash'
import { debounce } from 'lodash'
import MD5 from 'crypto-js/md5'
/**
 * 对数字添0格式化
 * @param num 原数据
 * @param n 完成后的长度，在其前面添0
 * @returns string
 */
export const joinZeroNum = (num, n) => {
    let len = num.toString().length
    while (len < n) {
        num = '0' + num
        len++
    }
    return num
}

/**
 * 转换数字取最大整数，如210->200
 * @param {*} num
 * @returns
 */
export const formatNum2FistDigit = (num) => {
    if (!num) return 0
    const n = `${num}`
    const first = n.charAt(0)
    let zero = ''
    for (let i = 0; i < n.length - 1; i++) {
        zero += '0'
    }
    return parseInt(`${first + zero}`)
}

/**
 * 若金额为分，显示时处理成元
 * @param value 分
 */
export const formatPrice = (value) => {
    if (!isNumber(value)) return value
    if (!value) {
        return '0.00'
    }
    let v = Math.round(parseFloat(value)) / 100
    const xsd = v.toString().split('.')
    if (xsd.length == 1) {
        v = v.toString() + '.00'
        return v
    }
    if (xsd.length > 1) {
        if (xsd[ 1 ].length < 2) {
            v = v.toString() + '0'
        }
        return v
    }

    return v
}

/**
 * 分，显示时处理成元，不显示小数
 * @param value 分
 */
export const formatPriceFixed = (value) => {
    if (!value) {
        return 0
    }
    return (value / 100).toFixed(0)
}

/**
 * 显示元，保留2位小数，并四舍五入
 * @param value 元
 */
export const formatPriceShow = (value) => {
    if (!value) {
        return 0
    }
    return Math.round(value * 100) / 100
}

/**
 * 元轉分
 */
export const amount2Cent = (value) => {
    const amount = `${value}`
    if (!amount || amount.length === 0 || amount == '0.00') return 0
    const arr = amount.split('.')
    if (arr.length === 0) return 0
    if (arr.length === 1) return Math.abs(arr[ 0 ]) * 100
    if (arr.length >= 2) return Math.abs(arr[ 0 ]) * 100 + Math.abs(arr[ 1 ].substring(0, 2))
    return 0
}


export const phoneSecret = (phone) => {
    if (!phone || phone.length === 0) return phone
    if (phone.length < 6) return phone
    return `${phone.substring(0, 3)}***${phone.substring(phone.length - 3)}`
}

export const emailSecret = (email) => {
    if (!email || email.length === 0) return email
    const arr = email.split('@')
    if (arr.length <= 1) return email
    const name = arr[ 0 ]
    if (name.length < 3) return email
    return `${name.substring(0, 1)}***${name.substring(name.length - 2)}@${email[ 2 ]}`
}

/**
* 生成UUID
* @param len 长度
* @param radix 基数 2进制 8进制 10进制 16进制
* @returns string
* 调用：var uuidstr = uuid(32,16);//生成32位长度的基数为16进制的uuid
*  7FEA14A4722E273EE28C3F72E9E9141F
*/

export const uuid = (len = 32, radix = 16) => {
    const chars = '0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz'.split('')
    const uuid = []
    let i
    radix = radix || chars.length
    if (len) {
        // Compact form
        for (i = 0; i < len; i++) uuid[ i ] = chars[ 0 | Math.random() * radix ]
    } else {
        let r
        // rfc4122 requires these characters
        uuid[ 8 ] = uuid[ 13 ] = uuid[ 18 ] = uuid[ 23 ] = '-'
        uuid[ 14 ] = '4'
        // Fill in random data.  At i==19 set the high bits of clock sequence as
        // per rfc4122, sec. 4.1.5
        for (i = 0; i < 36; i++) {
            if (!uuid[ i ]) {
                r = 0 | Math.random() * 16
                uuid[ i ] = chars[ (i == 19) ? (r & 0x3) | 0x8 : r ]
            }
        }
    }
    return uuid.join('')
}

export const sleep = (time) => {
    return new Promise((resolve) => {
        setTimeout(resolve, time)
    })
}


/**
 * 判断对象是否为空
 * @param obj
 * @returns {boolean} true-空
 */
export const isNull = (obj) => {
    if (typeof (obj) == 'string') {
        return obj.length === 0
    }
    return typeof (obj) == 'undefined' || obj == null || JSON.stringify(obj) === '{}'
}

export const debounceFn = (fn, duration = 2000) => debounce(fn, duration, { leading: true, trailing: false })

export const requireTrue = (condition, message) => {
    if (!condition) {
        throw Error(message)
    }
}

export const setDocumentTitle = (title) => {
    document.title = title
    const ua = navigator.userAgent
    // eslint-disable-next-line
    const regex = /\bMicroMessenger\/([\d\.]+)/
    if (regex.test(ua) && /ip(hone|od|ad)/i.test(ua)) {
        const i = document.createElement('iframe')
        i.src = '/favicon.ico'
        i.style.display = 'none'
        i.onload = function () {
            setTimeout(function () {
                i.remove()
            }, 9)
        }
        document.body.appendChild(i)
    }
}

// 参考：https://support.huaweicloud.com/iLive-live/live_01_0049.html
// 华为云直播加密B类url
export const secretWebRtcUrl = (url, key) => {
    if (!url || url.length === 0 || !key || key.length === 0)return url
    const timestamp = parseInt(Date.now() / 1000)
    const txTime = Number(timestamp).toString(16)
    const names = url.split('/')
    let streamName = ''
    if (names.length > 0) {
        streamName = names[ names.length - 1 ]
    }
    const txSecret = MD5(key + streamName + txTime).toString()
    return `${url}?txSecret=${txSecret}&txTime=${txTime}`
}

export const safeOpenUrl = (url, target = '_blank') => {
    function openUrl (url) {
        const eLink = document.createElement('a')
        eLink.style.display = 'none'
        eLink.href = url
        eLink.target = target
        eLink.rel = 'noopenner noreferrer'
        document.body.appendChild(eLink)
        eLink.click()
        URL.revokeObjectURL(eLink.href)
        document.body.removeChild(eLink)
    }
    setTimeout(() => {
        openUrl(url)
    }, 10)
}

export const isIOS = /iphone|ipad|ipod/.test(window.navigator.userAgent.toLowerCase())