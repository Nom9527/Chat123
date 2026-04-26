import { min } from "lodash"

/**
 * 常用数据类型字典
 *
 */
export class Option {
    constructor(name, value, symbol) {
        this.name = name
        this.value = value
        this.symbol = symbol || Symbol(name)
    }
}

export class TreeOption {
    constructor(label, value, children) {
        this.label = label
        this.value = value
        this.children = children
        this.symbol = Symbol(label)
    }
}

/**
 * 启用状态,1:启用，2:限时封禁，3:永久封禁
 */
export const ENABLE_STATUS = [
    new Option('启用', 1),
    new Option('限时封禁', 2),
    new Option('永久封禁', 3)
]
export const findEnableStatus = (status) => ENABLE_STATUS.find(item => item.value === parseInt(status))