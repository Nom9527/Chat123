import { router, resetRouter } from '@/router'
import { useUserStore, useAsyncRouter } from '@/store'
import { storeToRefs } from 'pinia'
import NProgress from 'nprogress'
import { message } from 'ant-design-vue'
import { setDocumentTitle, domTitle } from '@/utils/domUtil'

NProgress.configure({ showSpinner: false })
const allowList = [ 'login' ] // no redirect allowList
const loginRoutePath = '/login'
const defaultRoutePath = '/'

router.beforeEach((to, from, next) => {
    NProgress.start()
    to.meta && typeof to.meta.title !== 'undefined' && setDocumentTitle(`${to.meta.title}${domTitle}`)

    const user = useUserStore()
    const { isLogin } = storeToRefs(user)
    if (isLogin.value) {
        if (to.path === loginRoutePath) {
            next({ path: defaultRoutePath })
            NProgress.done()
        } else {
            const asyncRouter = useAsyncRouter()
            const { addRouters } = storeToRefs(asyncRouter)
            const { loadAsyncRouters, loadPermissions } = asyncRouter
            if (addRouters.value.length === 0) {
                loadPermissions()
                loadAsyncRouters().then(() => {
                    resetRouter()
                    addRouters.value.forEach(r => {
                        router.addRoute(r)
                    })
                    // 请求带有 redirect 重定向时，登录自动重定向到该地址
                    const redirect = decodeURIComponent(from.query.redirect || to.path)
                    if (to.path === redirect) {
                        // set the replace: true so the navigation will not leave a history record
                        next({ ...to, replace: true })
                    } else {
                        // 跳转到目的路由
                        next({ path: redirect })
                    }
                }).catch(e => {
                    const { exit } = user
                    console.error('get user menus err', e)
                    message.error('请求用户信息失败，请重试')
                    // 失败时，获取用户信息失败时，调用登出，来清空历史保留信息
                    exit().then(() => {
                        next({ path: loginRoutePath, query: { redirect: to.fullPath } })
                    })
                })
            } else {
                loadPermissions().then(() => {
                    next()
                }).catch((err) => {
                    console.error('get user permission err', err)
                    next()
                })
            }
        }
    } else {
        if (allowList.includes(to.name)) {
            // 在免登录名单，直接进入
            next()
        } else {
            next({ path: loginRoutePath, query: { redirect: to.fullPath } })
            NProgress.done() // if current page is login will not trigger afterEach hook, so manually handle it
        }
    }
})

router.afterEach(() => {
    NProgress.done() // finish progress bar
})
