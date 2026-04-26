
import { reactive, computed, watch } from 'vue'
import { usePagination } from 'vue-request'
import { useLoading } from 'vue-loading-overlay'
/**
 * 表格分页加载
 */
export const useTablePage = ({ initQuery, queryApi, defaultSize = 10, globalLoading = false }) => {
    const $loading = useLoading()

    const list = computed(() => data.value?.list || data.value || [])

    const queryForm = reactive(initQuery && initQuery())

    const { data, run, loading, current, pageSize, total } = usePagination(queryApi, {
        defaultParams: [ { limit: defaultSize, ...queryForm } ],
        pagination: {
            currentKey: 'pageNum',
            pageSizeKey: 'pageSize',
            totalKey: 'total'
        }
    })
    const pagination = computed(() => ({
        total: total.value,
        current: current.value,
        pageSize: pageSize.value
    }))
    const handleTableChange = (pag, filters, sorter) => {
        run({
            pageSize: pag.pageSize,
            pageNum: pag?.current,
            ...queryForm
        })
    }

    const clickReset = () => {
        Object.assign(queryForm, initQuery && initQuery())
        run({
            pageNum: 1,
            pageSize: defaultSize,
            ...queryForm
        })
    }

    const clickQuery = () => {
        run({
            pageNum: 1,
            pageSize: defaultSize,
            ...queryForm
        })
    }

    const refreshCurPage = () => {
        run({
            pageNum: pagination.value.current || 1,
            pageSize: defaultSize,
            ...queryForm
        })
    }

    let loader
    watch(loading, v => {
        if (!globalLoading) return
        if (v) {
            loader = $loading.show({
                color: '#1890FF'
            })
        } else {
            loader && loader.hide()
        }
    }, { immediate: true })

    return {
        list,
        loading,
        pagination,
        queryForm,
        handleTableChange,
        clickReset,
        clickQuery,
        refreshCurPage
    }
}