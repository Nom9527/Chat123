<template>
  <div class="page h-full">
    <van-nav-bar
      :title="isAdmin ? '玩家列表' : '客服列表'"
      left-arrow
      :fixed="true"
      :placeholder="true"
      :clickable="false"
      safe-area-inset-top
      class="root-nav"
      @click-left="safeBack"
    >
      <template v-if="isAdmin" #right>
        <div class="box-border" @click="clickDelAll">
          <van-icon name="delete-o" size="24" color="#896C40" />
        </div>
      </template>
    </van-nav-bar>
    <refresh-list ref="rList" :load-list="loadList" list-class="w-full col divide-y divide-grey-f7">
      <template #item="{ item }">
        <van-swipe-cell>
          <template v-if="isAdmin" #right>
            <div class="w-fit px-16 h-full bg-red-60 row flex-center press" @click="clickDelItem(item)">
              <text class="text-white text-16 font-bold">删除</text>
            </div>
          </template>
          <div class="w-full col press bg-white p-12" @click="clickSession(item)">
            <div class="w-full row items-center">
              <van-badge :show-zero="false" :content="item.unreadNum" position="bottom-right" :offset="[-6, -6]">
                <avatar
                  class="shrink-0"
                  size="44"
                  :src="item.csId == userId ? item.userPhoto : item.csPhoto"
                  :name="item.csId == userId ? item.userNickname : item.csNickname"
                ></avatar>
              </van-badge>
              <div class="flex-1 text-14 text-black-25 pl-8">
                {{ item.csId == userId ? item.userNickname : item.csNickname }}
              </div>
            </div>
            <div v-if="item.lastContent" class="mt-12 rounded-8 bg-grey-f7 col p-8">
              <text class="text-break text-14 text-black-25">
                {{
                  item.lastMessageType == MESSAGE_TYPE_TEXT ? item.lastContent : findMessageType(item.lastMessageType)
                }}
              </text>
            </div>
          </div>
        </van-swipe-cell>
      </template>
    </refresh-list>
  </div>
</template>
<script setup>
import RefreshList from '@/components/RefreshList.vue'
import Avatar from '@/components/Avatar.vue'
import { Badge as VanBadge, SwipeCell as VanSwipeCell, NavBar as VanNavBar } from 'vant'
import { getServiceChatList, deleteAllSession, deleteChat } from '@/api'
import { PAGE_SIZE } from '@/store/types'
import { useRouter } from 'vue-router'
import { findMessageType, MESSAGE_TYPE_TEXT, EVENT_SINGLE_MESSAGE } from '@/store/types'
import { onActivated, onMounted, onUnmounted, ref } from 'vue'
import { storeToRefs } from 'pinia'
import { useUserStore, emitter } from '@/store'
import { useFeedback } from '@/composable/tools'
import { safeBack } from '@/router'

const { userId, isAdmin } = storeToRefs(useUserStore())
const { requestWithLoading, showSuccess, showFail, showConfirm } = useFeedback()

const router = useRouter()
const rList = ref({})

const loadList = page => getServiceChatList({ limit: PAGE_SIZE, page })

const clickSession = item => {
  router.push({
    path: '/chat',
    query: {
      sessionId: item.id,
      csId: item.csId,
      userId: item.userId,
      name: item.csId == userId.value ? item.userNickname : item.csNickname,
    },
  })
}

const clickDelItem = item => {
  if (item.unreadNum > 0) {
    showFail('当前会话还有未处理消息')
    return
  }
  showConfirm({
    message: '确认删除当前会话',
    success: () => {
      requestWithLoading(async () => {
        await deleteChat({ ids: [item.id] })
        showSuccess('删除成功')
        rList.value.onRefresh()
      })
    },
  })
}
const clickDelAll = () => {
  showConfirm({
    message: '确认删除所有会话',
    success: () => {
      requestWithLoading(async () => {
        await deleteAllSession()
        showSuccess('删除成功')
        rList.value.onRefresh()
      })
    },
  })
}

const eventNewMessage = data => {
  rList.value.onRefresh()
}

onActivated(() => {
  rList.value.onRefresh()
})

onMounted(() => {
  emitter.on(EVENT_SINGLE_MESSAGE, eventNewMessage)
})

onUnmounted(() => {
  emitter.off(EVENT_SINGLE_MESSAGE, eventNewMessage)
})
</script>
<style lang="scss" scoped></style>
