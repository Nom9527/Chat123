<template>
  <van-skeleton title avatar :row="skeletonRow" :loading="isFirstLoad">
    <van-pull-refresh
      v-model="isRefreshing"
      :success-text="refreshSuccessText"
      :pulling-text="pullingText"
      :loosing-text="loosingText"
      :loading-text="loadingText"
      animation-duration="0"
      :disabled="isLoadFinished || isAddScrolled"
      @refresh="onRefresh"
    >
      <div ref="listRef" class="w-full overflow-y-auto max-h-84vh">
        <van-list
          v-model:loading="isLoading"
          v-model:error="isLoadError"
          :immediate-check="isImmediateCheck"
          :finished="isLoadFinished"
          :finished-text="finishedText"
          :loading-text="loadingText"
          :error-text="errorText"
          class="w-full space-y-12"
          :disabled="disabledLoadMore"
        >
          <div v-for="(item, index) in list" :key="index" class="w-full" :id="`chat-${item.id || item.msgId}`">
            <slot name="item" :item="item" :index="index"></slot>
          </div>
        </van-list>
      </div>
    </van-pull-refresh>
  </van-skeleton>
</template>
<script setup>
import { ref, toRefs, onMounted, onUnmounted, watch, nextTick, computed } from 'vue'
import { PullRefresh as VanPullRefresh, List as VanList, Skeleton as VanSkeleton } from 'vant'
import i18n from '@/locales'
import { sleep } from '@/utils'

const { t } = i18n.global

const emit = defineEmits(['newCount', 'toBottom'])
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
  enablePolling: {
    type: Boolean,
    default: true,
  },
})
const { loadList, enablePolling } = toRefs(props)

const isRefreshing = ref(false)
const isLoading = ref(false)
const pullingText = ref(t('pull.load'))
const loosingText = ref(t('loose.load'))
const loadingText = ref(t('loading'))
const listRef = ref({})

const refreshSuccessText = ref(t('loading.success'))
const finishedText = ref('')
const errorText = ref(t('load.fail'))
const isLoadError = ref(false)
const isImmediateCheck = ref(true)

const currentPage = ref(1)
const total = ref(1)
const isFirstLoad = ref(true)
const list = ref([])
const isLoadFinished = ref(false)
const isRequesting = ref(false)
const disabledLoadMore = ref(true)
// 是否手动滚动
const isManualScroll = ref(false)
const isAddScrolled = ref(false)
const isUnload = ref(false)
// 是否正在轮询请求
const isPolling = ref(false)
const _pollTimer = ref(null)
// 轮询间隔
const POLL_INTERVAL = 2000
const polling = ref(enablePolling.value)
const stopPolling = () => {
  if (_pollTimer.value) {
    clearTimeout(_pollTimer.value)
    _pollTimer.value = null
  }
}

watch(
  enablePolling,
  v => {
    polling.value = v
    if (!v) {
      stopPolling()
    }
  },
  { immediate: true }
)

const lastItem = ref(null)
const lastScrollTop = ref(0)
const curScrollTop = ref(-1)
const isUpScroll = computed(() => {
  return curScrollTop.value - lastScrollTop.value < 0
})
watch(listRef, v => {
  if (v) {
    listRef.value.addEventListener('scroll', function () {
      lastScrollTop.value = curScrollTop.value
      // const scrollTop = document.documentElement.scrollTop || window.pageYOffset || document.body.scrollTop
      const scrollTop = listRef.value.scrollTop
      const scrollHeight = listRef.value.scrollHeight
      curScrollTop.value = scrollTop
      // console.error('addEventListener scroll 位置：', scrollTop, scrollHeight, listRef.value.clientHeight)
      // console.error('addEventListener scroll ', curScrollTop.value, lastScrollTop.value)
      const isBottom = scrollTop + listRef.value.clientHeight >= scrollHeight - 15
      if (isBottom) {
        isManualScroll.value = false
        emit('toBottom')
      } else if (scrollTop == 0 || isUpScroll.value) {
        isManualScroll.value = true
        if (scrollTop == 0) {
          isAddScrolled.value = false
          // console.error('addEventListener scroll 设置 isAddScrolled', isAddScrolled.value)
        }
        // 在这里添加你的逻辑，例如隐藏回到顶部按钮
        // const result = loadFromCache()
        // if (result) {
        //   scrollToTop()
        // }
      }
      // console.error('addEventListener scroll 结果 ', isManualScroll.value, isAddScrolled.value)
    })
  }
})

const onRefresh = () => {
  isManualScroll.value = true
  // console.error('onRefresh isManualScroll ', isManualScroll.value)
  loadData(true)
}

const loadData = async isLoadMore => {
  if (isRequesting.value) return
  isRequesting.value = true
  isLoadError.value = false
  const page = isLoadMore ? currentPage.value + 1 : 1
  try {
    const resp = await loadList.value({ page, lastItem: lastItem.value })
    const { pageNum } = resp || {}
    const arr = resp.list || []
    if (isLoadMore) {
      if (arr.length > 0) {
        lastItem.value = arr[arr.length - 1]
      }
      const oldScrollTop = listRef.value.scrollTop
      const oldScrollH = listRef.value.scrollHeight
      arr.forEach(item => {
        const index = list.value.findIndex(it => `${it.id || it.msgId}` == `${item.id || item.msgId}`)
        if (index === -1) {
          list.value.unshift(item)
        }
      })
      list.value.sort((a, b) => (a.time || a.sendTime) - (b.time || b.sendTime))
      nextTick(() => {
        const newScrollH = listRef.value.scrollHeight
        const top = oldScrollTop + newScrollH - oldScrollH - 132
        // console.error('--  top ', oldScrollTop, newScrollH)
        // console.error('--  top oldScrollH', oldScrollTop, newScrollH, oldScrollH)
        isAddScrolled.value = true
        // console.error('--  listRef.value ', listRef.value, isAddScrolled.value)
        // console.error('listRef 设置 001 isAddScrolled', isAddScrolled.value)
        listRef.value.scrollTop = top
      })
    } else {
      if (list.value.length === 0) {
        if (arr.length > 0) {
          lastItem.value = arr[arr.length - 1]
        }
      } else {
        lastItem.value = null
      }
      list.value.splice(0, list.value.length)
      if (arr.length > 0) {
        arr.forEach(item => {
          addItem(item)
        })
        // list.value.push(...arr)
        list.value.sort((a, b) => (a.time || a.sendTime) - (b.time || b.sendTime))
      }
    }
    currentPage.value = pageNum
    total.value = resp?.total || 0
    isLoadFinished.value = list.value.length >= total.value
    if (isFirstLoad.value) {
      setTimeout(() => {
        // 开始
        // 手动滚动了，就自动滚动到底
        // console.error('--首次 scrollToBottom -')
        isAddScrolled.value = true
        scrollToBottom()
        if (polling.value) {
          pollLoadLatest()
        }
      }, 100)
    }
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

// 加载最新的消息
const pollLoadLatest = async () => {
  if (isPolling.value) return
  isPolling.value = true
  try {
    const resp = await loadList.value({ page: 1 })
    const arr = resp.list || []
    if (arr.length === 0) return
    let newMessageCount = 0
    arr.forEach(item => {
      const index = list.value.findIndex(it => `${it.id || it.msgId}` == `${item.id || item.msgId}`)
      if (index === -1) {
        list.value.push(item)
        newMessageCount++
      }
    })
    // 没有更新的
    if (newMessageCount == 0) return
    list.value.sort((a, b) => (a.id || a.msgId) - (b.id || b.msgId))
    list.value[list.value.length - 1].isLatest = true
    // 手动滚动了，就不自动滚动到底
    if (isManualScroll.value) {
      emit('newCount', newMessageCount)
      return
    }
    scrollToBottom()
  } catch (err) {
    console.error('polling load list err', err)
  } finally {
    isPolling.value = false
    if (!isUnload.value && polling.value) {
      _pollTimer.value = setTimeout(() => {
        pollLoadLatest()
      }, POLL_INTERVAL)
    }
  }
}

const scrollToBottom = () => {
  nextTick(() => {
    listRef.value.scrollTo({
      top: listRef.value.scrollHeight,
      behavior: 'smooth',
    })
    // window.scrollTo({
    //   top: listRef.value.scrollHeight || document.documentElement.scrollHeight || document.body.scrollHeight,
    //   behavior: 'smooth',
    // })
    // listRef.value.scrollTop = listRef.value.scrollHeight + 400
    isManualScroll.value = false
  })
}

const scrollToTop = () => {
  nextTick(() => {
    window.scrollTo({
      top: 0,
      behavior: 'instant',
    })
  })
}

const addItem = item => {
  const index = list.value.findIndex(it => `${it.id || it.msgId}` == `${item.id || item.msgId}`)
  if (index === -1) {
    list.value.push(item)
  }
}

const delItem = item => {
  const index = list.value.findIndex(it => `${it.id || it.msgId}` == `${item.id || item.msgId}`)
  if (index !== -1) {
    list.value.splice(index, 1)
  }
}

const delByUserId = userId => {
  list.value = list.value.filter(it => `${it.fromUserId}` !== `${userId}`)
}

const addNewItems = items => {
  items.forEach(item => {
    const index = list.value.findIndex(it => `${it.id || it.msgId}` == `${item.id || item.msgId}`)
    if (index === -1) {
      list.value.unshift(item)
    }
  })
  list.value.sort((a, b) => (a.time || a.sendTime) - (b.time || b.sendTime))
}

const updateManualScroll = enable => {
  isManualScroll.value = enable
}

onMounted(() => {
  loadData(false)
})

onUnmounted(() => {
  isUnload.value = true
  stopPolling()
})

// 暴露給父組件
defineExpose({
  list,
  onRefresh,
  addItem,
  addNewItems,
  delItem,
  delByUserId,
  isManualScroll,
  updateManualScroll,
  scrollToBottom,
})
</script>
<style lang="scss" scoped></style>
