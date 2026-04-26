import { defineStore } from 'pinia'
import { createVNode } from 'vue'
import { staticRoutes, layoutRoute } from '@/router'
import { localRoutes } from '@/router/local'
import { isURL, tree2List } from '@/utils'
import storage from 'store'
import { CACHE_BREADCRUMB_LIST } from '@/store/types'
import { getCurrentNavMenu, getRolePermissions } from '@/api'
// import routerJson from '@/assets/router.json'
import RIcon from '@/components/RIcon.vue'

export const useAsyncRouter = defineStore('asyncRouter', {
    state: () => ({
        routes: [], // 在Layout下的路由列表
        addRouters: [], // 最终所有的路由列表
        menuList: [], // 动态路由展开的所有菜单列表
        leftMenus: [], // 左侧的菜单列表
        contentTabs: [], // 选择过的tab列表
        curPermissions: [], // 当前用户权限树
        contentTabsActiveName: '', // 当前激活的tab
        breadcrumbList: storage.get(CACHE_BREADCRUMB_LIST, []) // 当前路由层级面包屑
    }),
    getters: {
    },
    actions: {
        updateActiveName (name) {
            this.contentTabsActiveName = name
        },
        async loadPermissions () {
            if (this.curPermissions.length === 0) {
                const res = await getRolePermissions({})
                this.curPermissions = Array.isArray(res) ? res : []
            }
        },
        findPermissionByUrl (url) {
            if (!url) return null
            const paths = []
            function searchPermission (list, targetUrl) {
                for (const node of list) {
                    if (node.url === targetUrl) {
                        paths.push(node)
                        return true // 找到目标，返回 true
                    }
                    if (node.children) {
                        paths.push(node) // 先记录当前节点
                        const found = searchPermission(node.children, targetUrl) // 递归搜索
                        if (found) return true // 如果找到目标，直接返回 true
                        paths.pop() // 没找到目标，回溯
                    }
                }
                return false // 遍历完当前层，未找到目标
            }
            searchPermission(this.curPermissions, url) // 调用递归函数
            return paths // 返回路径
        },
        async loadAsyncRouters () {
            // 根据登录信息加载远程动态路由列表
            const routerJson = await getCurrentNavMenu()
            // 生成路由
            this.routes.splice(0, this.routes.length)
            this.routes.push(...this.assembleRoutes(routerJson))
            // 生成菜单列表
            this.menuList = tree2List(routerJson)
            // 生成菜单树，用于侧边菜单栏
            this.leftMenus = this.assembleChildrenMenu(routerJson, (item) => !item.hidden)

            const menuChildren = this.routes.concat(layoutRoute.children || [])
            menuChildren.push(...localRoutes)
            const menuRoute = {
                ...layoutRoute,
                children: menuChildren
            }
            // 修改默认跳转的页面，若不修改，则跳转到/home下
            menuRoute.redirect = { name: menuChildren[ 0 ].name }

            this.addRouters = staticRoutes.concat(menuRoute)
            // 需要将匹配所有的404页面放到最后
            this.addRouters.push({ path: '/:pathMatch(.*)*', redirect: { name: '404' } })
        },
        hasBtnPermission (path, btnScope) {
            const buttons = [];
            const permissions = this.findPermissionByUrl(path);
            permissions?.forEach(it => {
                if (it.url == path && it.children && it.children.length > 0) {
                    buttons.push(...it.children)
                }
            })
            const index = buttons.findIndex(it => it.permissions === btnScope)
            return index !== -1
        },
        btnPermission (btnScope) {
            let path = new URL(window.location.href).pathname
            // 删除path最前面一个/
            path = path.replace(/^\//, '')
            return this.hasBtnPermission(path, btnScope)
        },
        assembleChildrenMenu (menus = [], filter) {
            const items = []
            if (menus && menus.length > 0) {
                menus.forEach(item => {
                    const menuItem = {
                        url: item.url || '404',
                        label: item.name,
                        key: item.id,
                        icon: item.icon ? createVNode(RIcon, { icon: item.icon }) : ''
                    }
                    menuItem.type = ''
                    if (item.children && item.children.length > 0) {
                        menuItem.children = this.assembleChildrenMenu(item.children)
                    }
                    if (filter) {
                        if (filter(item)) {
                            items.push(menuItem)
                        }
                    } else {
                        items.push(menuItem)
                    }
                })
            }
            return items
        },
        assembleRoutes (menuTree = [], parentId) {
            const tempList = []
            menuTree.forEach(menu => {
                if (menu.children && menu.children.length > 0) {
                    tempList.push(...this.assembleRoutes(menu.children, menu.id))
                } else {
                    // 组装路由
                    const route = {
                        meta: {
                            menuId: menu.id,
                            title: menu.name,
                            iframeURL: '',
                            parentId: parentId || menu.id,
                            keepAlive: false
                        }
                    }
                    let URL = (menu.url || '').replace(/{{([^}}]+)?}}/g, (s1, s2) => eval(s2)) // URL支持{{ window.xxx }}占位符变量
                    menu.path = route.path = URL.startsWith('/') ? URL : `/${URL || '404'}`
                    if (isURL(URL)) {
                        route.name = `i-${menu.id}`
                        menu.path = route.path = URL
                        route[ 'meta' ][ 'iframeURL' ] = URL
                    } else {
                        URL = URL.replace(/^\//, '').replace(/_/g, '-')
                        route.name = URL.replace(/\//g, '-') || '404'
                        route.component = () => import(`@/views/${URL || '404'}.vue`)
                    }
                    tempList.push(route)
                }
            })
            return tempList
        },
        findMenus (id) {
            const menus = []
            const menu = this.menuList.find(item => item.id === id)
            if (menu) {
                menus.push(menu)
                if (menu.pid && menu.pid != 0) {
                    menus.unshift(...this.findMenus(menu.pid))
                }
            }
            return menus
        },
        findFirstRouter (menus = []) {
            for (const menu of menus) {
                if (menu.url && menu.url.length > 0) {
                    const router = this.routes.find(item => item.meta.menuId === menu.key)
                    if (router) return router
                } else if (menu.children && menu.children.length > 0) {
                    const router = this.findFirstRouter(menu.children)
                    if (router) return router
                }
            }
            return null
        }
    }
})
