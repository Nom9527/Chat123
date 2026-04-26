import { createRouter, createWebHistory } from 'vue-router'
import Page from '@/views/Page.vue'
import Frame from '@/views/Frame.vue'

const isMobile = /Android|webOS|iPhone|iPad|BlackBerry/i.test(navigator.userAgent)

const routes = [
    {
        path: isMobile ? '/' : '/h5',
        component: Page,
        name: 'Page',
        redirect: '/home',
        children: [
            {
                path: '/home',
                name: 'Home',
                meta: { tabBar: false, keepAlive: false },
                // component: () => import('@/views/home/index.vue')
                component: () => import('@/views/chat/index.vue')
            },
            {
                path: '/chat',
                name: 'Chat',
                meta: { tabBar: false, keepAlive: false },
                // component: () => import('@/views/home/index.vue')
                component: () => import('@/views/chat/chat.vue')
            },
            {
                path: '/article/:id',
                name: 'Article',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/article/index.vue')
            },
            {
                path: '/refreshPage',
                name: 'RefreshPage',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/basic/RefreshPage.vue')
            },
            {
                path: '/chatRoom',
                name: 'ChatRoom',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/chat/index.vue')
            },
            {
                path: '/register',
                name: 'Register',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/account/Register.vue')
            },
            {
                path: '/login',
                name: 'Login',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/account/Login.vue')
            },
            {
                path: '/forgetPwd',
                name: 'ForgetPwd',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/account/ForgetPwd.vue')
            },
            {
                path: '/updatePwd',
                name: 'UpdatePwd',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/account/UpdatePwd.vue')
            },
            {
                path: '/mine',
                name: 'Mine',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/mine/index.vue')
            },
            {
                path: '/live',
                name: 'Live',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/live/index.vue')
            },
            {
                path: '/session',
                name: 'Session',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/service/session.vue')
            },
        ]
    },
    {
        path: '/:pathMatch(.*)*',    // 此处需特别注意至于最底部
        redirect: '/404',
        component: Page,
        children: [
            {
                path: '/404',
                name: '404',
                meta: { tabBar: false, keepAlive: false },
                component: () => import('@/views/basic/404.vue')
            }
        ]
    }
]

const pcRoutes = [
    {
        path: '/',
        component: Frame,
        name: 'Frame',
        hidden: true
    },
    ...routes
]

export const router = new createRouter({
    history: createWebHistory(),
    routes: isMobile ? routes : pcRoutes,
    scrollBehavior (to, from, savedPosition) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                resolve({ top: 0 })
            }, 100)
        })
    }
})

export const safeBack = () => {
    if (window.history.length > 1 && window.history.state.back) {
        router.back()
    } else {
        router.replace({ path: '/' })
    }
}