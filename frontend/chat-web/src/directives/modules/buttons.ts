import { Directive, DirectiveBinding } from 'vue';
import { useAsyncRouter } from '@/store'
/**
 * 角色按钮权限指令
 * @directive 角色权限验证，满足一个则显示（v-permission）
 */
const permission: Directive = {
    async mounted(el: HTMLElement, binding: DirectiveBinding<string[]>, vnode) {
        const { value } = binding;
        const url = vnode.el.baseURI.replace(`${window.location.origin}/`, '')
        let text = ''
        if (vnode.el.innerText) {
            text = vnode.el.innerText.replace(/[ ]/g, '')
        }
        el.style.display = 'none';
        const aRouter = useAsyncRouter()
        const permissions = aRouter.findPermissionByUrl(url);
        const buttons: any[] = [];
        permissions?.forEach(it => {
            if (it.url == url && it.children && it.children.length > 0) {
                buttons.push(...it.children)
            }
        })
        console.log('text buttons', text, value, buttons)
        if (buttons.length > 0) {
            if (value) {
                const index = buttons.findIndex(it => it.permissions === value)
                index > -1 ? el.style.display = '' : el.remove();
            } else if (text) {
                const index = buttons.findIndex(it => it.name === text)
                index > -1 ? el.style.display = '' : el.remove();
            }
        }

    }
}
export default permission;
