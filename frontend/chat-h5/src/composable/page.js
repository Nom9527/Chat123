import { useAppStore } from '@/store'
import { router } from '@/router'
import { showFailToast } from 'vant'
import { storeToRefs } from 'pinia'
import { ref, onBeforeUnmount } from 'vue'

export default function usePageNav () {
    const app = useAppStore()
    const key = ref('')

    const pushAddParams = (to) => {
        const { name, path, params } = to || {}
        if (!name || name.length === 0) {
            showFailToast('name is required')
            return
        }
        if (params) {
            app.setPageParams(name, params)
        }
        if (path) {
            router.push({ path })
        } else {
            router.push({ name })
        }
    }

    const replaceAddParams = (to) => {
        const { name, path, params } = to || {}
        if (!name || name.length === 0) {
            showFailToast('name is required')
            return
        }
        if (params) {
            app.setPageParams(name, params)
        }
        if (path) {
            router.replace({ path })
        } else {
            router.replace({ name })
        }
    }

    const getAddParams = (name) => {
        key.value = name
        const { getPageParams } = storeToRefs(app)
        return getPageParams.value(name)
    }

    const delAddedParams = (name) => {
        return app.delPageParams(name)
    }

    const params = ref()
    const loadAddParams = () => {
        const name = router.currentRoute.value.name
        params.value = getAddParams(name)
    }
    const autoClear = () => {
        delAddedParams(key.value)
    }

    loadAddParams()
    // onMounted(loadAddParams)
    onBeforeUnmount(autoClear)
    return {
        params,
        pushAddParams,
        replaceAddParams,
        getAddParams,
        delAddedParams
    }
}