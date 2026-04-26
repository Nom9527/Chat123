export const ACCESS_TOKEN = 'Access-Token'
export const ACCESS_UK = 'Access-UK'
export const ACCESS_TOKEN_EXPIRE = 'Access-Token-Expire'

export const APP_LANGUAGE = 'app_language'

export const LANGUAGE_EN_US = 'en-US'

export const LANGUAGE_ZH_HK = 'zh-HK'

export const LANGUAGE_ZH_CN = 'zh-CN'

export const CACHE_USER = 'Cache-UserInfo'

export const CACHE_INVITE_CODE = 'Cache-InviteCode'

export const CACHE_PAGE_PARAMS = 'Cache-Page-Params'

export const CACHE_SHOW_APP = 'Cache-Show-App'

export const PAGE_SIZE = 20

export const CLOSE_LOGOUT = 'logout'
export const EVENT_WEBSOCKET_STATUS_CHANGE = 'EventWebsocketStatusChange'
export const EVENT_UNREAD_DATA = 'event_new_single_message'
export const EVENT_CHAT_MESSAGE = 'event_new_chat_message'
export const EVENT_ROOM_MESSAGE = 'event_new_room_message'
export const EVENT_SINGLE_MESSAGE = 'event_new_single_message'
export const EVENT_DEL_MESSAGE = 'event_del_room_message'
export const SOCKET_UNREAD_DATA = 'unread_message'
export const SOCKET_NEW_MESSAGE = 'new_message'
export const SOCKET_ROOM_MESSAGE = 'chat_group_message'
export const SOCKET_SINGLE_MESSAGE = 'user_chat_message'
export const SOCKET_DEL_MESSAGE = 'chat_group_message_delete'

export const SOCKET_BUSINESS = [
    { type: SOCKET_UNREAD_DATA, event: EVENT_UNREAD_DATA },
    { type: SOCKET_NEW_MESSAGE, event: EVENT_CHAT_MESSAGE },
    { type: SOCKET_ROOM_MESSAGE, event: EVENT_ROOM_MESSAGE },
    { type: SOCKET_DEL_MESSAGE, event: EVENT_DEL_MESSAGE },
    { type: SOCKET_SINGLE_MESSAGE, event: EVENT_SINGLE_MESSAGE }
]

/**
 * 消息类型-文字
 */
export const MESSAGE_TYPE_TEXT = 1
/**
 * 消息类型-图片
 */
export const MESSAGE_TYPE_IMAGE = 2
/**
 * 消息类型-语音
 */
export const MESSAGE_TYPE_VOICE = 3
/**
 * 消息类型-系统消息
 */
export const MESSAGE_TYPE_SYS = 4
/**
 * 消息类型-自定义表情
 */
export const MESSAGE_TYPE_EMOJI = 99
export const messageTypes = [
    new Option('文字', MESSAGE_TYPE_TEXT),
    new Option('图片', MESSAGE_TYPE_IMAGE),
    new Option('语音', MESSAGE_TYPE_VOICE),
    new Option('系统消息', MESSAGE_TYPE_SYS),
    new Option('自定义表情', MESSAGE_TYPE_EMOJI)
]
export const findMessageType = (value) => messageTypes.find(item => parseInt(item.value) === parseInt(value))

export const CHAT_GROUP_ID = 2
export const CHAT_GROUP_TYPE = 2