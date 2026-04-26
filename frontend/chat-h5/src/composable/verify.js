import storage from 'store'
import { ref, computed, onMounted, onBeforeUnmount, watch } from 'vue'
import { sendEmailVerify, sendSmsVerify } from '@/api'
import { sleep } from '@/utils'
/**
 * 驗證碼計時器
 */

const KEY_LAST_TIME = 'KeyLastTime'
const VERIFY_INTERVAL = 60 * 1000
export const VERIFY_PHONE = Symbol('phone')
export const VERIFY_EMAIL = Symbol('email')

export const VERIFY_TYPE_LOGIN = 'login'
export const VERIFY_TYPE_REGISTER = 'register'
export const VERIFY_TYPE_PWD = 'reset_password'
export const VERIFY_TYPE_DESTROY = 'destroy'

export default function useVerifyTimer () {
    let _timer = null
    let lastStartTime = 0
    const countDown = ref(0)

    const verifyCode = ref('')
    const verifyType = ref(VERIFY_PHONE)
    const isEmailVerify = computed(() => verifyType.value === VERIFY_EMAIL)

    const stopTimer = () => {
        if (_timer) {
            clearInterval(_timer)
            _timer = null
        }
    }

    const startTimer = async () => {
        stopTimer()
        lastStartTime = storage.get(KEY_LAST_TIME, 0)
        const intervalLast = Date.now() - lastStartTime
        if (intervalLast >= VERIFY_INTERVAL) {
            lastStartTime = Date.now()
            storage.set(KEY_LAST_TIME, lastStartTime)
        }
        _timer = setInterval(() => {
            const interval = Date.now() - lastStartTime
            countDown.value = parseInt(`${(VERIFY_INTERVAL - interval) / 1000}`)
            if (countDown.value <= 0) {
                stopTimer()
            }
        }, 1000)
    }

    const checkStartTimer = () => {
        lastStartTime = storage.get(KEY_LAST_TIME, 0)
        const intervalLast = Date.now() - lastStartTime
        if (intervalLast < VERIFY_INTERVAL) {
            startTimer()
        }
    }

    const sendVerifyParams = async ({ account, type, isEmail = false }) => {
        if (isEmail) {
            await sendEmailVerify({
                email: account,
                type
            })
        } else {
            await sendSmsVerify({
                phone: account,
                smsType: type
            })
        }
        await startTimer()
        await sleep(1000)
    }

    onMounted(() => {
        checkStartTimer()
    })

    onBeforeUnmount(() => {
        stopTimer()
    })


    const refs = { verifyCode, verifyType, isEmailVerify, countDown }
    const methods = { checkStartTimer, stopTimer, sendVerifyParams }
    return {
        ...refs,
        ...methods
    }
}