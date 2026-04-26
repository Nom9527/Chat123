import { createVNode } from 'vue'
import * as icons from '@ant-design/icons-vue'

export const antIcon = icon => {
    return createVNode(icons[ icon ])
}