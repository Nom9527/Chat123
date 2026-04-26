/**
 * some useful tools
 */

import { showConfirmDialog, showDialog, showToast, showLoadingToast, showFailToast, closeToast } from 'vant'
import dayjs from 'dayjs'
import duration from 'dayjs/plugin/duration'
import useClipboard from 'vue-clipboard3'
import imgSuccess from '@/assets/images/ic_success.svg'
import { useUserStore } from '@/store'
import { useRouter } from 'vue-router'
import { sleep, safeOpenUrl } from '@/utils'
import i18n from '@/locales'
import { storeToRefs } from 'pinia'
import { ref, computed } from 'vue'
import { md5 } from 'js-md5'

dayjs.extend(duration)

export const emailRegex = /^[a-zA-Z0-9]+([-_.][A-Za-zd]+)*@([a-zA-Z0-9]+[-.])+[A-Za-zd]{2,5}$/
export const accountRegex = /^\d{6,16}$/
export const mobileRegex = /^1[3456789]\d{9}$/
export const amountRegex = /^([1-9][0-9]*)+(.[0-9]{1,2})?$/
export const ercAddressRegex = /^0x[0-9a-fA-F]{40}$/
export const tronAddressRegex = /^T[0-9a-zA-Z]{33}$/

export const useInputField = () => {
    const amountFormatter = (value) => {
        if (!value || value.length === 0) return ''
        if (amountRegex.test(value)) return value
        const arr = value.split('.')
        if (arr.length === 0) return '0.00'
        if (arr.length === 1) return Math.abs(arr[ 0 ])
        if (arr.length >= 1) return `${Math.abs(arr[ 0 ])}.${arr[ 1 ].substring(0, 2)}`
        return '0.00'
    }
    return { amountFormatter }
}

export const useDayjs = () => {
    const format = (milliseconds, pattern = 'YYYY-MM-DD HH:mm:ss') => {
        if (!milliseconds) return ''
        return dayjs(+milliseconds).format(pattern)
    }
    const YMD_HM = (milliseconds) => {
        if (!milliseconds) return ''
        return format(milliseconds, 'YYYY-MM-DD HH:mm')
    }
    const YMD = (milliseconds) => {
        return format(milliseconds, 'YYYY-MM-DD')
    }
    const HM = (milliseconds) => {
        return format(milliseconds, 'HH:mm')
    }
    return {
        format,
        YMD_HM,
        YMD,
        HM
    }
}

export const useTcPlayer = () => {
    const getPushUrl = (domain, streamName, key, time) => {
        if (key && time) {
            const txTime = base64Encode(parseInt(Date.parse(time) / 1000))
            const txSecret = md5(key + streamName + txTime)

            const queryParams = new URLSearchParams()
            queryParams.append('txSecret', txSecret)
            queryParams.append('txTime', txTime)
            return `rtmp://${domain}/live/${streamName}${queryParams.toString()}`
        }
        return `rtmp://${domain}/live/${streamName}`
    }

    // Helper functions (if not available in your environment)
    const base64Encode = num => {
        const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/='
        let out = ''
        while (num > 63) {
            out += chars[ num & 63 ]
            num >>= 6
        }
        out += chars[ num ]
        while (out.length % 4) {
            out += '='
        }
        return out
    }

    return { getPushUrl }
}


export const useFeedback = () => {
    const showConfirm = ({ title = i18n.global.t('tips'), message, confirmText = i18n.global.t('sure'), cancelText = i18n.global.t('cancel'), success, fail }) =>
        showConfirmDialog({
            title: title,
            message: message,
            allowHtml: true,
            confirmButtonText: confirmText,
            cancelButtonText: cancelText,
            confirmButtonColor: '#896C40',
            cancelButtonColor: '#7A7A7A',
            className: 'confirm-dialog',
            closeOnClickOverlay: true
        })
            .then(() => {
                success && success()
            })
            .catch((e) => {
                fail && fail(e)
            })

    const showAlert = ({ title = i18n.global.t('tips'), message, confirmText = i18n.global.t('sure'), success }) =>
        showDialog({
            title: title,
            message: message,
            allowHtml: true,
            confirmButtonText: confirmText,
            confirmButtonColor: '#896C40',
            className: 'confirm-dialog',
            closeOnClickOverlay: true
        })
            .then(() => {
                success && success()
            })


    const showSuccess = async (message, isDelay = true) => {
        const duration = 1000
        showToast({
            message,
            className: 'custom-toast',
            icon: imgSuccess,
            iconSize: 40,
            forbidClick: true,
            duration
        })
        if (isDelay) {
            await sleep(duration)
        }
    }

    const showLoading = (message = i18n.global.t('loading'), forbidClick = false) => {
        showLoadingToast({
            message,
            className: 'custom-toast',
            forbidClick,
            duration: 0
        })
    }

    const showFail = (message = i18n.global.t('loading.fail')) => {
        showFailToast({
            message,
            className: 'custom-toast'
        })
    }

    const dismiss = () => {
        closeToast()
    }

    const requestWithLoading = async (block, { message = i18n.global.t('loading'), isShowFail = true, forbidClick = false, fail } = {}) => {
        showLoading(message, forbidClick)
        let isFail = false
        try {
            block && await block()
        } catch (err) {
            console.error('load error>>', err)
            isFail = true
            if (isShowFail) {
                showFail(err.message || i18n.global.t('loading.fail'))
            } else {
                dismiss()
            }
            fail && fail()
        } finally {
            if (!isFail) {
                dismiss()
            }
        }
    }

    const user = useUserStore()
    const router = useRouter()
    const checkLogin = (next, params) => {
        if (user.isLogin) {
            next && next(params)
        } else {
            showConfirm({
                title: i18n.global.t('tips'),
                message: i18n.global.t('app.login.hint'),
                confirmText: i18n.global.t('app.login.go'),
                success: () => {
                    router.push({ path: '/login' })
                }
            })
        }
    }

    return {
        showConfirm,
        showAlert,
        showSuccess,
        showLoading,
        showFail,
        dismiss,
        requestWithLoading,
        checkLogin
    }
}

export const useTools = () => {
    const { toClipboard } = useClipboard()
    const { showSuccess } = useFeedback()

    const copy = async (text) => {
        await toClipboard(`${text}`)
        showSuccess(i18n.global.t('copy.success'))
    }

    return {
        copy
    }
}

export const useThird = () => {
    const isMobile = /Android|webOS|iPhone|iPad|BlackBerry/i.test(navigator.userAgent)
    const isAndroidApp = navigator.userAgent.indexOf('jiushanding') > -1
    const ua = navigator.userAgent.toLowerCase();
    const isAndroid = ua.indexOf('android') > -1 || ua.indexOf('adr') > -1;
    const isIOS = /iphone|ipad|ipod/.test(window.navigator.userAgent.toLowerCase())
    const { copy } = useTools()

    const { userInfo } = storeToRefs(useUserStore())
    const inviteCode = computed(() => userInfo.value.userNo || '')
    const shareUrl = computed(() => `${window.location.protocol}//${window.location.host}?inviteCode=${inviteCode.value}`)

    const openQQ = (qqNumber) => {
        let qqUrl;
        if (isIOS) {
            qqUrl = `mqqapi://im/chat?chat_type=wpa&uin=${qqNumber}&version=1`;
        } else if (isAndroid) {
            qqUrl = `mqq://im/chat?chat_type=wpa&uin=${qqNumber}&version=1`;
        } else {
            // 其他平台，跳转到网页版QQ
            qqUrl = 'https://im.qq.com/cgi-bin/qm/qr?k=&m=1&l=1&s=1&t=1&e=0&g=1&y=0&q=&autologin=1&pic=url&r=0&b=1&c=1&v=&f=1&sid=';
        }
        safeOpenUrl(qqUrl)
    }

    const shareQQ = ({ title, url }) => {
        // const imgUrl = `http://gips3.baidu.com/it/u=3886271102,3123389489&fm=3028&app=3028&f=JPEG&fmt=auto?w=1280&h=960`
        // // const qqUrl = `mqqapi://share/to_fri?file_type=news&src_type=web&version=1&title=${title}&url=${url}&thumb_url=${imgUrl}&image_url=${imgUrl}&callback_type=scheme&callback_name=mqqapi&share_id=${Date.now()}`

        const shareContent = {
            title: '分享标题',
            text: '分享描述',
            url: '你的URL'
        };
        console.error('-- navigator.share ', navigator.share)
        // 调用系统分享功能
        if (navigator.share) {
            navigator.share(shareContent)
                .then(() => console.log('分享成功'))
                .catch((error) => console.error('Error sharing', error));
        } else {
            // 如果不支持navigator.share，可以尝试使用其他方式，如Cordova插件
            const qqUrl = `http://connect.qq.com/widget/shareqq/index.html?url=你的分享网址&sharesource=qzone&title=你的分享标题&pics=你的分享图片地址&summary=你的分享描述&desc=你的分享简述`
            safeOpenUrl(qqUrl)
        }
    }

    const isShowShare = ref(false)
    const shareOptions = [
        // { name: '微信', icon: 'wechat' },
        // { name: 'QQ', icon: 'qq' },
        // { name: '微博', icon: 'weibo' },
        { name: '复制链接', icon: 'link' },
        // { name: '分享海报', icon: 'poster' },
        // { name: '二维码', icon: 'qrcode' },
    ]
    const onSelectShare = option => {
        const title = '在线聊天'
        const url = shareUrl.value
        switch (option.icon) {
            case 'qq':
                shareQQ({ title, url })
                break
            case 'link':
                copy(url)
                break
            default:
                break
        }
        isShowShare.value = false
    }

    return {
        openQQ,
        shareUrl,
        isShowShare,
        shareOptions,
        onSelectShare
    }
}
