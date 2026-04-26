// 自定义指令
export const vLongPress = {
    mounted (el, binding) {
        if (typeof binding.value !== 'function') {
            throw 'callback must be a function'
        }
        // 定义变量
        let pressTimer = null
        const start = (e) => {
            if (e.type === 'click' && e.button !== 0) {
                return // 如果点击不是鼠标左键，则不做任何事情
            }
            if (pressTimer === null) {
                pressTimer = setTimeout(() => {
                    handler(e) // 执行函数
                }, 500) // 定义长按时间为1000毫秒
            }
        }
        const cancel = (e) => {
            // 取消计时器
            if (pressTimer !== null) {
                clearTimeout(pressTimer)
                pressTimer = null
            }
        }
        // 运行函数
        const handler = (e) => {
            binding.value(e)
        }
        el.start = start
        el.cancel = cancel
        // 添加事件监听器
        el.addEventListener('mousedown', start)
        el.addEventListener('touchstart', start)
        // 取消计时器的事件
        el.addEventListener('click', cancel)
        el.addEventListener('mouseout', cancel)
        el.addEventListener('touchend', cancel)
        el.addEventListener('touchcancel', cancel)
    },
    unmounted (el) {
        // 移除事件监听器
        el.removeEventListener('mousedown', el.start)
        el.removeEventListener('touchstart', el.start)
        el.removeEventListener('click', el.cancel)
        el.removeEventListener('mouseout', el.cancel)
        el.removeEventListener('touchend', el.cancel)
        el.removeEventListener('touchcancel', el.cancel)
    }
}
