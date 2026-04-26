import { post, get, put, del } from './request'


/**
 * 发送短信验证码
 */
export const sendSmsVerify = (params) => get('/api/common/smsCode', params)
/**
 * 发送邮件验证码
 */
export const sendEmailVerify = (params) => get('/api/sendEmail', params)
/**
 * 登录
 */
export const login = (params) => post('/api/login', params)
/**
 * 获取用户信息
 */
export const getUserInfo = (params) => get('/api/userInfo', params)
/**
 * 获取AccessToken
 */
export const refreshToken = (params) => get('/api/login/refreshToken', params)
/**
 * 注册
 */
export const register = (params) => post('/api/userInfo/register', params)
/**
 * 重置密码
 */
export const resetPassWord = (params) => put('/api/userInfo/resetPassWord', params)
/**
 * 修改密码
 */
export const updatePwd = (params) => put('/api/userInfo/changePassWord', params)
/**
 * 修改用户信息
 */
export const updateUserInfo = (params) => put('/api/userInfo/update', params)
/**
 * 加载头像列表
 */
export const getPhotos = (params) => get('/api/userInfo/photos', params)
/**
 * 聊天室-删除指定消息
 */
export const delRoomMsg = (msgId, params) => del(`/api/api/chat/group/deleteMsg/${msgId}`, params)
/**
 * 聊天室-删除指定用户发送的所有消息
 */
export const delRoomUserMsg = (userId, params) => del(`/api/api/chat/group/deleteUserAllMsg/${userId}`, params)
/**
 * 聊天室-获取群聊消息
 */
export const getRoomMessage = (params) => get('/api/api/chat/group/groupMessage', params)
/**
 * 聊天室-禁言
 */
export const stopRoomSpeaking = (userId, groupId, status, params) => post(`/api/api/chat/group/noSpeaking/${userId}/${groupId}/${status}`, params)
/**
 * 聊天室-全部禁言
 */
export const stopAllSpeaking = (groupId, status, params) => post(`/api/api/chat/group/prohibit/${groupId}/${status}`, params)
/**
 * 聊天室-发送消息
 */
export const sendRoomMessage = (params) => post(`/api/api/chat/group/sendMessage`, params)
/**
 * 根据code和key获取字典
 */
export const getDictByCodeKey = (code, key, params) => get(`/api/sys/dictionary/code/${code}/${key}`, params)
/**
 * 客服-聊天列表
 */
export const getServiceChatList = (params) => get(`/api/api/chat/list`, params)
/**
 * 客服-聊天记录
 */
export const getServiceChatRecord = (params) => get(`/api/api/chat/record`, params)
/**
 * 客服-发送消息
 */
export const sendChatMessage = (params) => post(`/api/api/chat/sendMessage`, params)
/**
 * 客服-删除会话
 */
export const deleteChat = (params) => del(`/api/api/chat/deleteChat`, params)
/**
 * 客服-删除所有会话
 */
export const deleteAllSession = (params) => del(`/api/api/chat/deleteChatAll`, params)