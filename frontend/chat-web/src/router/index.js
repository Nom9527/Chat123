import { createRouter, createWebHistory } from 'vue-router'
import { shallowRef } from 'vue'
import Layout from '@/layout/index.vue'

export const staticRoutes = [
    {
        path: '/login',
        name: 'login',
        component: () => import('@/views/login/index.vue'),
        hidden: true
    }
    // 使用全局的404页面
    // {
    //     path: '/404',
    //     name: '404',
    //     component: () => import('@/views/404.vue'),
    //     hidden: true
    // }

]

/**
 * 模块路由(基于主入口布局页面)
 */
export const layoutRoute = {
    path: '/',
    component: shallowRef(Layout),
    name: 'main',
    redirect: { name: 'home' },
    meta: { title: '主页' },
    children: [
        { path: '/home', name: 'home', meta: { title: '首页' }, component: () => import('@/views/home/index.vue') },
        // 使用菜单栏下的404页面
        { path: '/404', component: () => import('@/views/404.vue'), name: '404', meta: { title: '404' } }
    ]
}

export const router = createRouter({
    history: createWebHistory(),
    routes: [ ...staticRoutes ],
    scrollBehavior (to, from, savedPosition) {
        return { top: 0 }
    }
})

// 定义一个resetRouter 方法，在退出登录后或token过期后 需要重新登录时，调用即可
export const resetRouter = () => {
    const newRouter = createRouter({
        history: createWebHistory(),
        routes: [],
        scrollBehavior (to, from, savedPosition) {
            return { top: 0 }
        }
    })
    router.matcher = newRouter.matcher
}

export const safeBack = () => {
    if (window.history.length > 1 && window.history.state.back) {
        router.back()
    } else {
        router.replace({ path: '/' })
    }
}