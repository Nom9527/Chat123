import useImage from '@/composable/image'
import { uploadImage } from '@/api/request'
import { getRoomMessage, sendRoomMessage, delRoomMsg, delRoomUserMsg, stopRoomSpeaking, stopAllSpeaking, getServiceChatRecord, sendChatMessage, getServiceChatList } from '@/api'
import { nextTick, ref, onMounted, onUnmounted, computed, watch, onActivated } from 'vue'
import { PAGE_SIZE, CHAT_GROUP_ID, CHAT_GROUP_TYPE } from '@/store/types'
import { useUserStore, emitter } from '@/store'
import { EVENT_ROOM_MESSAGE, EVENT_SINGLE_MESSAGE, MESSAGE_TYPE_TEXT, MESSAGE_TYPE_IMAGE, MESSAGE_TYPE_SYS, EVENT_DEL_MESSAGE } from '@/store/types'
import { useFeedback, useTools } from '@/composable/tools'
import { storeToRefs } from 'pinia'
import { useWindowSize } from '@vant/use'
import { useRoute } from 'vue-router'
import i18n from '@/locales'
import imgDefaultHeader from '@/assets/images/img_default_header.svg'
import imgDefaultAdmin from '@/assets/images/img_default_admin.svg'
import { sleep } from '@/utils'

export default function useChatRoom () {
    const route = useRoute()
    const { createUploadForm } = useImage()
    const { userId, userInfo, isAdmin } = storeToRefs(useUserStore())
    const { showAlert, showFail } = useFeedback()
    const sessionId = ref(route.query.sessionId)
    const csId = ref(route.query.csId)
    const csUserId = ref(route.query.userId)
    const showTitle = ref(route.query.name || i18n.global.t('room.chat'))
    const singleMessages = ref([])
    const singleUnreadCount = ref(0)
    const newMessageCount = ref(0)
    const cList = ref()
    const replyMessage = ref(null)
    // 是否禁用发图,管理员才能发图
    const isSingleChat = computed(() => sessionId.value > 0 && csId.value > 0 && csUserId.value > 0)
    // 相同就是客服
    const singleChatUserId = computed(() => csId.value == userId.value ? csUserId.value : csId.value)
    const disableImg = computed(() => parseInt(userInfo.value.role) !== 1 && !isSingleChat.value)

    const scrollToBottom = () => {
        // nextTick(() => {
        //     window.scrollTo(0, document.documentElement.scrollHeight)
        // })
        if (!cList.value.isManualScroll) {
            cList.value.scrollToBottom()
            newMessageCount.value = 0
        }
    }

    const onNewMessageCount = count => {
        newMessageCount.value += count
    }

    const clickNewMessageCount = () => {
        cList.value.scrollToBottom()
        newMessageCount.value = 0
    }

    const sendText = async content => {
        try {
            const params = {
                content,
                groupId: CHAT_GROUP_ID,
                groupType: CHAT_GROUP_TYPE,
                messageType: MESSAGE_TYPE_TEXT, //消息类型，1文字 2图片 3语音 4系统消息 99:自定义表情
                recoverId: (replyMessage.value || {}).msgId
            }
            let resp
            if (isSingleChat.value) {
                params.csId = csId.value
                params.toUserId = singleChatUserId.value
                resp = await sendChatMessage(params)
            } else {
                resp = await sendRoomMessage(params)
            }
            replyMessage.value = null
            cList.value.updateManualScroll(false)
            cList.value.addItem(resp)
            scrollToBottom()
        } catch (err) {
            showFail(err.message || i18n.global.t('loading.fail'))
        }
    }

    const sendImg = async img => {
        if (!img || !img.file) return
        const { fd, width, height } = await createUploadForm(img.file)
        fd.append('type', 'image')
        const { objectUrl } = await uploadImage(fd)
        if (objectUrl) {
            try {
                const params = {
                    url: objectUrl,
                    groupId: CHAT_GROUP_ID,
                    groupType: CHAT_GROUP_TYPE,
                    messageType: 2,
                    recoverId: (replyMessage.value || {}).msgId,
                    width,
                    height
                }
                let resp
                if (isSingleChat.value) {
                    params.csId = csId.value
                    params.toUserId = singleChatUserId.value
                    resp = await sendChatMessage(params)
                } else {
                    resp = await sendRoomMessage(params)
                }
                replyMessage.value = null
                cList.value.addItem(resp)
                cList.value.updateManualScroll(false)
                scrollToBottom()
            } catch (err) {
                showFail(err.message || i18n.global.t('loading.fail'))
            }
        }
    }

    const loadChatList = ({ page, lastItem }) => {
        if (isSingleChat.value) {
            return getServiceChatRecord({
                csId: csId.value,
                userId: csUserId.value,
                limit: page == 1 ? PAGE_SIZE : PAGE_SIZE,
                page,
                id: (lastItem || {}).id
            })
        }
        return getRoomMessage({
            groupId: CHAT_GROUP_ID,
            limit: page == 1 ? PAGE_SIZE : PAGE_SIZE,
            page,
            id: (lastItem || {}).id
        })
    }

    const loadAddNewMessage = async () => {
        let resp
        if (isSingleChat.value) {
            resp = await getServiceChatRecord({ limit: PAGE_SIZE, csId: csId.value, userId: csUserId.value, page: 1 })
        } else {
            resp = await getRoomMessage({ limit: PAGE_SIZE, groupId: CHAT_GROUP_ID, page: 1 })
        }
        const arr = resp.list || []
        cList.value.addNewItems(arr)
        scrollToBottom()
        if (cList.value.isManualScroll) {
            // 手动滚动了，先记录
            newMessageCount.value += arr.length
        }
    }

    const eventNewMessage = data => {
        if (data) {
            if (csUserId.value && data.toUserId != csUserId.value) {
                // 不是当前用户的
                return
            }
            if (data.content) {
                // 直接添加
                cList.value.addNewItems([ data ])
                scrollToBottom()
                if (cList.value.isManualScroll) {
                    // 手动滚动了，先记录
                    newMessageCount.value += 1
                }
            } else {
                // 数据无效，重新加载
                loadAddNewMessage()
            }
        }
    }

    const eventDelMessage = data => {
        cList.value.delItem(data)
    }

    const loadSingUnreadNum = async () => {
        try {
            const resp = await getServiceChatList({ limit: 1000, page: 1 })
            const arr = resp.list || []
            // 遍历arr，累加unreadNum的值
            let total = 0
            arr.forEach(item => {
                total += item.unreadNum
            })
            if (total !== singleUnreadCount.value) {
                singleUnreadCount.value = total
            }
        } catch (err) {
            console.error('loadSingUnreadNum err', err)
        } finally {
            await sleep(3000)
            loadSingUnreadNum()
        }
    }

    const eventSingleMessage = data => {
        // if (data) {
        //     if (data.content) {
        //         const index = singleMessages.value.findIndex(it => `${it.id || it.msgId}` == `${data.id || data.msgId}`)
        //         if (index === -1) {
        //             singleMessages.value.push(data)
        //         }
        //     }
        // }
        loadSingUnreadNum()
    }

    onMounted(() => {
        if (isSingleChat.value) {
            emitter.on(EVENT_SINGLE_MESSAGE, eventNewMessage)
        } else {
            emitter.on(EVENT_ROOM_MESSAGE, eventNewMessage)
            emitter.on(EVENT_DEL_MESSAGE, eventDelMessage)
            emitter.on(EVENT_SINGLE_MESSAGE, eventSingleMessage)
        }
        loadSingUnreadNum()
    })

    onUnmounted(() => {
        if (isSingleChat.value) {
            emitter.off(EVENT_SINGLE_MESSAGE, eventNewMessage)
        } else {
            emitter.off(EVENT_ROOM_MESSAGE, eventNewMessage)
            emitter.off(EVENT_DEL_MESSAGE, eventDelMessage)
            emitter.off(EVENT_SINGLE_MESSAGE, eventSingleMessage)
        }
    })
    return {
        userId,
        disableImg,
        replyMessage,
        showTitle,
        cList,
        sendText,
        sendImg,
        loadChatList,
        isSingleChat,
        singleUnreadCount,
        loadSingUnreadNum,
        newMessageCount,
        onNewMessageCount,
        clickNewMessageCount
    }
}

export const CHAT_OPTION_REPLY = Symbol('reply')
export const CHAT_OPTION_COPY = Symbol('copy')
export const CHAT_OPTION_REPORT = Symbol('report')
export const CHAT_OPTION_STOP = Symbol('stop')
export const CHAT_OPTION_CANCEL_STOP = Symbol('cancel-stop')
export const CHAT_OPTION_DEL = Symbol('del')
export const CHAT_OPTION_DEL_ALL = Symbol('del-all')
export const CHAT_OPTION_STOP_ALL = Symbol('stop-all')
export const CHAT_OPTION_CANCEL_ALL = Symbol('cancel-stop-all')

export const useChatRoomItem = (item, emit, singleChat) => {
    const { userInfo, isAdmin } = storeToRefs(useUserStore())
    const imgs = computed(() => {
        if (+item.value.messageType === MESSAGE_TYPE_IMAGE) {
            return [ item.value.content ]
        }
        return (item.value.chatProblemImgList || []).map(it => it.imgUrl)
    })
    const hasValidContent = computed(() => (+item.value.messageType === MESSAGE_TYPE_TEXT || +item.value.messageType === MESSAGE_TYPE_SYS) && item.value.content)
    const gridCols = computed(() => {
        if (imgs.value.length === 4) {
            return 'grid-cols-2'
        }
        return `grid-cols-${Math.min(imgs.value.length, 3)}`
    })

    const isSysMessage = computed(() => (+item.value.messageType === MESSAGE_TYPE_SYS))
    const isAdminMessage = computed(() => (+item.value.role === 1))
    const defaultHeader = computed(() => isSysMessage.value ? imgDefaultAdmin : imgDefaultHeader)

    const { height } = useWindowSize()
    const isShowOptions = ref(false)
    const optionPlacement = ref('bottom')
    const onChatLongPress = e => {
        if (e.targetTouches && e.targetTouches.length > 0) {
            const touch = e.targetTouches[ 0 ]
            const isOverHalf = touch.clientY > height.value / 2
            optionPlacement.value = isOverHalf ? 'top' : 'bottom'
        }
        isShowOptions.value = true
    }

    const chatOptions = computed(() => {
        const arr = [
            { text: i18n.global.t('room.chat.reply'), option: CHAT_OPTION_REPLY, color: '#896C40' }
            // { text: '举报', option: CHAT_OPTION_REPORT, color: '#896C40' }
        ]
        if (hasValidContent.value) {
            arr.push({ text: i18n.global.t('room.chat.copy'), option: CHAT_OPTION_COPY, color: '#896C40' })
        }
        if (isAdmin.value) {
            // 管理员
            arr.push({ text: i18n.global.t('delete'), option: CHAT_OPTION_DEL, color: '#896C40' })
            arr.push({ text: i18n.global.t('room.chat.del.all'), option: CHAT_OPTION_DEL_ALL, color: '#896C40' })
            arr.push({ text: i18n.global.t('room.chat.stop'), option: CHAT_OPTION_STOP, color: '#896C40' })
            arr.push({ text: '解禁', option: CHAT_OPTION_CANCEL_STOP, color: '#896C40' })
            if (!singleChat.value) {
                arr.push({ text: '全部禁言', option: CHAT_OPTION_STOP_ALL, color: '#896C40' })
                arr.push({ text: '解除全部禁言', option: CHAT_OPTION_CANCEL_ALL, color: '#896C40' })
            }
        }
        return arr
    })

    const { requestWithLoading, showSuccess, showConfirm } = useFeedback()
    const delMessage = () => {
        showConfirm({
            message: i18n.global.t('room.chat.del.hint'),
            success: () => {
                requestWithLoading(async () => {
                    await delRoomMsg(item.value.msgId)
                    showSuccess(i18n.global.t('room.chat.del.success'))
                    emit('del', item.value)
                })
            }
        })
    }
    const delUserAllMessage = () => {
        showConfirm({
            message: i18n.global.t('room.del.all.hint'),
            success: () => {
                requestWithLoading(async () => {
                    await delRoomUserMsg(item.value.fromUserId)
                    showSuccess(i18n.global.t('room.chat.del.success'))
                    emit('delAll', item.value)
                })
            }
        })
    }
    // 对用户禁言
    const stopUser = () => {
        showConfirm({
            message: i18n.global.t('room.chat.stop.sure'),
            success: () => {
                requestWithLoading(async () => {
                    await stopRoomSpeaking(item.value.fromUserId, CHAT_GROUP_ID, 1)
                    showSuccess('禁言成功')
                })
            }
        })
    }
    // 解禁
    const cancelStopUser = () => {
        showConfirm({
            message: i18n.global.t('room.chat.stop.sure'),
            success: () => {
                requestWithLoading(async () => {
                    await stopRoomSpeaking(item.value.fromUserId, CHAT_GROUP_ID, 0)
                    showSuccess('解禁成功')
                })
            }
        })
    }
    // 全部禁言
    const stopAll = () => {
        showConfirm({
            message: '确认全部禁言？',
            success: () => {
                requestWithLoading(async () => {
                    await stopAllSpeaking(CHAT_GROUP_ID, 1)
                    showSuccess('禁言成功')
                })
            }
        })
    }
    // 取消全员禁言
    const cancelStopAll = () => {
        showConfirm({
            message: '确认解除全部禁言？',
            success: () => {
                requestWithLoading(async () => {
                    await stopAllSpeaking(CHAT_GROUP_ID, 0)
                    showSuccess('解除禁言成功')
                })
            }
        })
    }

    const { copy } = useTools()
    const onClickChatOption = (option) => {
        switch (option.option) {
            case CHAT_OPTION_REPLY:
                emit('reply', item.value)
                break
            case CHAT_OPTION_COPY:
                copy(item.value.content)
                break
            case CHAT_OPTION_REPORT:
                break
            case CHAT_OPTION_DEL:
                delMessage()
                break
            case CHAT_OPTION_DEL_ALL:
                delUserAllMessage()
                break
            case CHAT_OPTION_STOP:
                stopUser()
                break
            case CHAT_OPTION_CANCEL_STOP:
                cancelStopUser()
                break
            case CHAT_OPTION_STOP_ALL:
                stopAll()
                break
            case CHAT_OPTION_CANCEL_ALL:
                cancelStopAll()
                break
            default:
                break
        }
    }

    return {
        imgs, hasValidContent, gridCols, onChatLongPress, optionPlacement, isSysMessage, defaultHeader,isAdminMessage, isAdmin,
        isShowOptions, chatOptions, onClickChatOption, delMessage, delUserAllMessage
    }
}
