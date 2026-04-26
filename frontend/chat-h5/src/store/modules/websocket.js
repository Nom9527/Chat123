import { defineStore } from 'pinia'
import { sleep } from '@/utils'
import { useUserStore, emitter } from '@/store'
import { SOCKET_BUSINESS, EVENT_WEBSOCKET_STATUS_CHANGE, CLOSE_LOGOUT } from '@/store/types'

const OPCODE_INVALID = 'invalid' // 参数错误
const OPCODE_DISPATCH = 'dispatch' // 连接成功,服务端进行消息推送
const OPCODE_HEARTBEAT = 'heartbeat' // 客户端发送心跳
const OPCODE_HEARTBEAT_ACK = 'heartbeat_ack' // 心跳回执
const OPCODE_BUSINESS_DATA = 'business_data' // 业务数据

// 心跳间隔
const HEARTBEAT_INTERVAL = 10000
const CLOSE_RECONNECT = 'closeConnect'

export const useWebSocketStore = defineStore('webSocket', {
    state: () => ({
        _socketTask: {},
        _heartbeatTimer: null,
        _isConnected: false,
        _isConnecting: false,
        _lastSerialNumber: 0,
        _currentSerialNumber: 0, // 当前发送序列
        _reConnectTimes: 0, // 重连次数
        _messageQueue: [], // 缓存的发送消息队列
        _reconnectTimer: null,
        serverTime: 0
    }),
    getters: {

    },
    actions: {
        resetParams () {
            this._isConnected = false
            this._lastSerialNumber = 0
            this._currentSerialNumber = 0
        },
        async connectSocket () {
            console.log(
                'socket:connect socket start :',
                this._isConnected,
                this._isConnecting
            )
            if (this._isConnected || this._isConnecting) return
            this._isConnecting = true
            let host = import.meta.env.VITE_APP_WS_HOST
            if (!host || host.length === 0) {
                // host = `ws:${window.location.host}:24080/api/websocket`
                host = `wss:${window.location.host}/api/websocket`
            }
            const user = useUserStore()
            const { userId } = user
            if (!userId || userId.length === 0) return
            try {
                this._socketTask = new WebSocket(`${host}/${userId}`)
            } catch (err) {
                console.error(err)
            }
            this._socketTask.onopen = res => {
                console.log('socket:onSocketTask open :', res)
                this._isConnected = true
                this._reConnectTimes = 0
                this._isConnecting = false
                emitter.emit(EVENT_WEBSOCKET_STATUS_CHANGE, {
                    isConnected: true
                })
                if (this._messageQueue.length > 0) {
                    // 重连后发送断线时缓存的消息，保证消息不会遗漏
                    // 目前没有上行的业务消息，未使用
                }
            }
            this._socketTask.onclose = res => {
                console.log('socket:onSocketTask close :', res)
                this._isConnecting = false
                const { reason } = res
                if (reason === CLOSE_RECONNECT) {
                    console.error(
                        'socket:onSocketTask close 已经处理了重连了，此处不再处理重连'
                    )
                } else if (reason === CLOSE_LOGOUT) {
                    this.resetParams()
                    this.clearTimer()
                } else {
                    this.resetParams()
                    this.clearTimer()
                    this.checkConnect({ reset: false })
                }
            }
            this._socketTask.onerror = err => {
                console.error('socket:onSocketTask err :', err)
                emitter.emit(EVENT_WEBSOCKET_STATUS_CHANGE, {
                    isConnected: false
                })
                this._isConnecting = false
                this._socketTask.close(3001, '连接错误')
            }
            this._socketTask.onmessage = res => {
                console.log('socket:onSocketTask message :', res)
                const { data } = res
                if (data) {
                    this.parseData(data)
                }
            }
        }, // 断线重连
        async reconnect () {
            console.log('socket:重连次数：' + this._reConnectTimes)
            if (this._reConnectTimes >= 4) {
                return
            }
            await sleep(5000)
            this._reConnectTimes++
            this.connectSocket()
        },
        resetAndReconnect () {
            this.closeSocketTask(CLOSE_RECONNECT)
            this.resetParams()
            this.clearTimer()
            if (this._reconnectTimer) {
                clearTimeout(this._reconnectTimer)
            }
            this._reconnectTimer = setTimeout(() => {
                this.checkConnect({ reset: true })
            }, 3000)
        },
    /**
     * 检查连接，若没有连接则重连
     */ async checkConnect (params) {
            if (
                !this._socketTask ||
                (this._socketTask.readyState !== 0 &&
                    this._socketTask.readyState !== 1)
            ) {
                console.log('socket:尝试重连WebSocket！')
                if (params && params.reset) {
                    this._reConnectTimes = 0
                }
                this.reconnect()
            }
        }, // 主动断开
        async closeSocket (reason) {
            this.closeSocketTask(reason)
        },
        async closeSocketTask (reason) {
            if (this._socketTask && this._isConnected) {
                await this._socketTask.close(3002, reason)
            }
        },
        clearTimer () {
            if (this._heartbeatTimer) {
                clearInterval(this._heartbeatTimer)
                this._heartbeatTimer = null
            }
        },
        sendData (data) {
            if (this._socketTask && this._isConnected) {
                let content = data
                if (typeof data != 'string') {
                    content = JSON.stringify(data)
                }
                const { readyState } = this._socketTask
                console.log(
                    `socket:send socket readyState:${readyState} data content :`,
                    content
                )
                if (+readyState === 1) {
                    // 1 已经链接并可以通讯
                    this._socketTask.send(content)
                } else if (+readyState === 3) {
                    // 连接已关闭或者没有链接成功，重新连接
                    console.error(
                        'socket:send data state: ',
                        readyState,
                        this._isConnected
                    )
                    this.resetAndReconnect()
                } else {
                    console.error('socket:send data state err ', readyState)
                    this._messageQueue.push(data)
                }
            }
        },
        parseData (data) {
            let content = data
            if (typeof data == 'string') {
                content = JSON.parse(data)
            }
            console.log('socket:parseData content :', content)

            const { serialNumber, code, timestamp } = content
            this._lastSerialNumber = serialNumber
            this.serverTime = timestamp
            switch (code) {
                case OPCODE_DISPATCH:
                    // 连接成功，定时发送心跳
                    this.onConnectSuccess()
                    break
                case OPCODE_INVALID:
                    console.error('socket: opcode invalid !!!')
                    break
                case OPCODE_BUSINESS_DATA:
                    // 分发业务数据
                    this.handBusiness(content)
                    break
                case OPCODE_HEARTBEAT_ACK:
                default:
                    break
            }
        },
        handBusiness (content) {
            const { type, data } = content
            console.log('socket: handBusiness type:', type, ' data:', data)
            const business = SOCKET_BUSINESS.find(item => item.type === type)
            console.log('socket: handBusiness type business:', business)
            if (business) {
                let dataJson = data
                if (typeof data == 'string') {
                    dataJson = JSON.parse(data)
                }
                emitter.emit(business.event, dataJson)
            }
        },
        onConnectSuccess () {
            this.clearTimer()
            this._heartbeatTimer = setInterval(() => {
                if (
                    this._lastSerialNumber > 0 &&
                    this._lastSerialNumber === this._currentSerialNumber
                ) {
                    // 发送时last与current相同，若正常收到回执，则会在心跳回执中更新last
                    // 若没有收到回执，再次发送心跳时，last与current一样，则断开重连
                    console.error(
                        'socket:没有收到回执，再次发送时序列号一样' +
                        this._lastSerialNumber
                    )
                    this.resetAndReconnect()
                    return
                }
                this._currentSerialNumber = this._lastSerialNumber
                this.sendData({
                    code: OPCODE_HEARTBEAT,
                    data: {
                        serialNumber: this._lastSerialNumber
                    }
                })
            }, HEARTBEAT_INTERVAL)
        }
    }
})