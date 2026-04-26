import { post, get, put, del } from './request'
import storage from 'store'
import { ACCESS_TOKEN } from '@/store/types'
/**
 * 登录
 */
export const login = (params) => post('/admin/login', params)
/**
 * 退出
 */
export const logout = (params) => post('/admin/login/logout', params)
/**
 * 上传的url
 */
export const uploadUrl = (type) => `/admin/sys/file/upload?Authorization=${storage.get(ACCESS_TOKEN)}&type=${type}`
/**
 * 获取用户信息
 */
export const getUserInfo = (params) => get('/admin/sys/user/info', params)
/**
 * 修改密码
 */
export const updatePwd = (params) => put('/admin/sys/user/password', params)
/**
 * 保存菜单
 */
export const saveMenu = (params) => post('/admin/sys/menu', params)
/**
 * 修改菜单
 */
export const updateMenu = (params) => put('/admin/sys/menu', params)
/**
 * 获取菜单列表
 */
export const getMenuList = (params) => get('/admin/sys/menu/list', params)
/**
 * 获取当前用户的导航菜单
 */
export const getCurrentNavMenu = (params) => get('/admin/sys/menu/nav', params)
/**
 * 获取权限标识
 */
export const getPermissions = (params) => get('/admin/sys/menu/permissions', params)
/**
 * 获取角色菜单权限
 */
export const getRolePermissions = (params) => get('/admin/sys/menu/select', params)
/**
 * 获取菜单详情
 */
export const getMenuDetail = (id, params) => get(`/admin/sys/menu/${id}`, params)
/**
 * 删除一个菜单项
 */
export const delMenu = (id, params) => del(`/admin/sys/menu/${id}`, params)
/**
 * 保存角色
 */
export const saveRole = (params) => post('/admin/sys/role', params)
/**
 * 修改角色
 */
export const updateRole = (params) => put('/admin/sys/role', params)
/**
 * 删除角色
 */
export const delRole = (params) => del('/admin/sys/role', params)
/**
 * 获取角色列表
 */
export const getRoles = (params) => get('/admin/sys/role/list', params)
/**
 * 获取角色详情
 */
export const getRole = (id, params) => get(`/admin/sys/role/${id}`, params)
/**
 * 保存部门(区域)
 */
export const saveDept = (params) => post('/admin/sys/dept', params)
/**
 * 修改部门(区域)
 */
export const updateDept = (params) => put('/admin/sys/dept', params)
/**
 * 删除部门(区域)
 */
export const delDept = (id, params) => del(`/admin/sys/dept/${id}`, params)
/**
 * 获取部门(区域)列表
 */
export const getDepts = (params) => get('/admin/sys/dept/list', params)
/**
 * 获取部门(区域)详情
 */
export const getDept = (id, params) => get(`/admin/sys/dept/${id}`, params)
/**
 * 保存用户
 */
export const saveUser = (params) => post('/admin/sys/user', params)
/**
 * 修改用户
 */
export const updateUser = (params) => put('/admin/sys/user', params)
/**
 * 删除用户
 */
export const delUser = (params) => del('/admin/sys/user', params)
/**
 * 分页加载用户
 */
export const getUserPage = (params) => get('/admin/sys/user/page', params)
/**
 * 获取用户详情
 */
export const getUser = (id, params) => get(`/admin/sys/user/${id}`, params)
/**
 * 字典列表
 */
export const getDicts = (params) => get(`/admin/sys/dictionary`, params)
/**
 * 删除字典
 */
export const delDict = (id, params) => del(`/admin/sys/dictionary/${id}`, params)
/**
 * 保存字典
 */
export const saveDict = (params) => post(`/admin/sys/dictionary`, params)
/**
 * 启用-停用字典
 */
export const enableDict = (id, params) => put(`/admin/sys/dictionary/enable/${id}`, params)

/** ------------------------------------------------- 业务相关  -------------------------------------------*/
/**
 * 聊天记录
 */
export const getRoomRecord = (params) => get(`/admin/chatRoomLog/page`, params)
/**
 * 后台回复消息
 */
export const replyChat = (params) => post(`/admin/chatRoomLog/replyMsg`, params)
/**
 * 删除聊天记录
 */
export const delRoomChat = (params) => del(`/admin/chatRoomLog`, params)
/**
 * 删除所有聊天记录
 */
export const delRoomAll = (params) => del(`/admin/chatRoomLog/deleteAll`, params)
/**
 * 用户列表
 */
export const getUsers = (params) => get(`/admin/user/page`, params)
/**
 * 客服聊天列表
 */
export const getServiceChats = (params) => get(`/admin/customerLog/page`, params)
/**
 * 删除所有客服聊天列表
 */
export const delServiceAllChats = (params) => del(`/admin/customerLog/deleteAll`, params)
/**
 * 设置管理员
 */
export const setManger = (params) => post(`/admin/user/setMange`, params)
/**
 * 处理用户-封禁-解封
 */
export const handleUser = (id, params) => post(`/admin/user/handleUser/${id}`, params)
/**
 * 处理用户-修改邀请码
 */
export const updateInviteCode = (params) => put(`/admin/user/updateInviteCode`, params)

/**
 * 文件上传
 */
export const uploadFile = (params) => post(`/admin/sys/file/upload`, params)
