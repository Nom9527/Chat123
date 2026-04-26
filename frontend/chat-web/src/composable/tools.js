import { message, Modal } from 'ant-design-vue'
import { ExclamationCircleOutlined } from '@ant-design/icons-vue'
import { createVNode } from 'vue'
import { useLoading } from 'vue-loading-overlay'
import dayjs from 'dayjs'
import duration from 'dayjs/plugin/duration'

dayjs.extend(duration)

export const useFeedback = () => {
    const $loading = useLoading()

    const requestWithLoading = async (block, { hint = '加载中...', isShowFail = true, fail, complete } = {}) => {
        const loader = $loading.show({
            color: '#1890FF'
        })
        try {
            block && await block()
        } catch (err) {
            console.error('load error>>', err)
            if (isShowFail) {
                message.error(err.message || '加载失败')
            } else {
                loader.hide()
            }
            fail && fail()
        } finally {
            loader.hide()
            complete && complete()
        }
    }

    const showConfirm = ({ title = '提示', message, confirmText = '确定', cancelText = '取消', success, fail }) => {
        Modal.confirm({
            title,
            icon: createVNode(ExclamationCircleOutlined),
            content: message,
            okText: confirmText,
            cancelText: cancelText,
            onOk () {
                success && success()
            },
            onCancel () {
                fail && fail()
            }
        })
    }

    const showSuccess = ({ msg = '操作成功' }) => {
        message.success(msg)
    }

    return { requestWithLoading, showConfirm, showSuccess }
}

export const useTools = () => {
    /**
     * 将列表换成table可识别的字段，替换key
     * @param {*} list
     * @returns
     */
    const formatTableData = (list) => {
        const items = []
        if (list && list.length > 0) {
            list.forEach(item => {
                item.key = item.id
                if (item.children && item.children.length > 0) {
                    item.children = formatTableData(item.children)
                } else {
                    item.children = null
                }
                items.push(item)
            })
        }
        return items
    }

    return {
        formatTableData
    }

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
