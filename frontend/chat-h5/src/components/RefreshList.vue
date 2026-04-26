<template>
  <van-skeleton title avatar :row="skeletonRow" :loading="isFirstLoad">
    <van-pull-refresh
      v-model="isRefreshing"
      :success-text="refreshSuccessText"
      :pulling-text="pullingText"
      :loosing-text="loosingText"
      :loading-text="loadingText"
      class="min-h-[90vh]"
      @refresh="onRefresh"
    >
      <van-list
        v-model:loading="isLoading"
        v-model:error="isLoadError"
        :immediate-check="isImmediateCheck"
        :finished="isLoadFinished"
        :finished-text="finishedText"
        :loading-text="loadingText"
        :error-text="errorText"
        :class="listClass"
        @load="onLoadMore"
      >
        <div v-for="(item, index) in list" :key="index" class="w-full">
          <slot name="item" :item="item" :index="index"></slot>
        </div>
      </van-list>
    </van-pull-refresh>
  </van-skeleton>
</template>
<script setup>
import { PullRefresh as VanPullRefresh, List as VanList, Skeleton as VanSkeleton } from 'vant'
import { ref, toRefs, onMounted } from 'vue'
import i18n from '@/locales'
const { t } = i18n.global

const props = defineProps({
  loadList: {
    type: Function,
    default: () => {
      return []
    },
  },
  skeletonRow: {
    type: Number,
    default: 16,
  },
  listClass: {
    type: String,
    default: '',
  },
  isImmediateCheck: {
    type: Boolean,
    default: true,
  },
})
const { loadList, isImmediateCheck } = toRefs(props)

const isRefreshing = ref(false)
const isLoading = ref(false)
const pullingText = ref(t('pull.refresh'))
const loosingText = ref(t('loose.refresh'))
const loadingText = ref(t('loading'))

const refreshSuccessText = ref(t('refresh.success'))
const finishedText = ref(t('load.no.more'))
const errorText = ref(t('load.fail'))
const isLoadError = ref(false)

const currentPage = ref(1)
const total = ref(1)
const isFirstLoad = ref(true)
const list = ref([])
const isLoadFinished = ref(false)
const isRequesting = ref(false)

const onLoadMore = () => {
  loadData(false)
}
const onRefresh = () => {
  loadData(true)
}
const loadData = async isRefresh => {
  if (isRequesting.value) return
  isRequesting.value = true
  isLoadError.value = false
  const page = isRefresh || isFirstLoad.value ? 1 : currentPage.value + 1
  try {
    const resp = await loadList.value(page)
    const { pageNum } = resp || {}
    if (isRefresh) {
      list.value.splice(0, list.value.length)
    }
    list.value.push(...(resp.list || []))
    currentPage.value = pageNum
    total.value = resp.total
    isLoadFinished.value = list.value.length >= total.value
  } catch (err) {
    console.error('load list err', err)
    isLoadError.value = true
  } finally {
    isFirstLoad.value = false
    isRefreshing.value = false
    isLoading.value = false
    isRequesting.value = false
  }
}

onMounted(() => {
  loadData(true)
})

// 暴露給父組件
defineExpose({
  list,
  onRefresh,
})
</script>
<style lang="scss" scoped></style>
