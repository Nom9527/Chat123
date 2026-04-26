import { isNumber, debounce } from 'lodash'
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

export const currentYear = () => {
    return new Date().getFullYear()
}

export const queryYears = () => {
    const year = currentYear()
    return [ year, year - 1, year - 2 ]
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

export const isURL = (s) => {
    return /^http[s]?:\/\/.*/.test(s)
}

/**
 * 是否为外链
 */
export const isExternal = (path) => {
    return /^(https?:|mailto:|tel:)/.test(path)
}

/**
 * 树转列表
 */
export const tree2List = (menus) => {
    const list = []
    menus.forEach(item => {
        if (item.children && item.children.length > 0) {
            list.push(...tree2List(item.children))
        }
        list.push(item)
    })
    return list
}

export const isJsonString = (str) => {
    try {
        if (typeof JSON.parse(str) == 'object') {
            return true
        }
    } catch (e) {
        console.error('not json string')
    }
    return false
}

export const addNum = (arr) => {
    if (!arr || arr.length == 0) return 0
    let total = 0
    arr.forEach(item => {
        total = accAdd(total, item)
    })
    return Math.round(total * 100) / 100
}

export const accAdd = (arg1, arg2) => {
    let r1, r2
    try {
        r1 = arg1.toString().split('.')[ 1 ].length
    } catch (e) {
        r1 = 0
    }
    try {
        r2 = arg2.toString().split('.')[ 1 ].length
    } catch (e) {
        r2 = 0
    }
    const c = Math.abs(r1 - r2)
    const m = Math.pow(10, Math.max(r1, r2))
    if (c > 0) {
        var cm = Math.pow(10, c)
        if (r1 > r2) {
            arg1 = Number(arg1.toString().replace('.', ''))
            arg2 = Number(arg2.toString().replace('.', '')) * cm
        } else {
            arg1 = Number(arg1.toString().replace('.', '')) * cm
            arg2 = Number(arg2.toString().replace('.', ''))
        }
    } else {
        arg1 = Number(arg1.toString().replace('.', ''))
        arg2 = Number(arg2.toString().replace('.', ''))
    }
    return (arg1 + arg2) / m
}

export const debounceFn = (fn, duration = 1000) => debounce(fn, duration, { leading: true, trailing: false })

export const ossHost = () => import.meta.env.VITE_OSS_HOST

export const requireTrue = (condition, message) => {
    if (!condition) {
        throw Error(message)
    }
}

/**
 *时间差值转成时分秒
 */
export const intervalTime2HMS = (timeTamp) => {
    if (!timeTamp || timeTamp <= 0) return '00:00'
    const t = parseInt(timeTamp / 1000)
    const s = parseInt(t % 60)
    const m = parseInt(t / 60 % 60)
    const h = parseInt(t / 60 / 60)
    if (h > 0) {
        return `${h}:${joinZeroNum(m, 2)}:${joinZeroNum(s, 2)}`
    } else {
        return `${joinZeroNum(m, 2)}:${joinZeroNum(s, 2)}`
    }
}