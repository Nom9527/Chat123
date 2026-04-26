<template>
  <div class="page h-full relative bg-grey-f7">
    <!-- <img class="w-full h-full fixed z-0 left-0 top-0" src="/images/bg_chat_room.png" /> -->
    <!-- <div class="w-full h-full fixed z-0 left-0 top-0 bg-grey-f7" /> -->

    <title-bar :title="$t('room.chat')">
      <template #left>
        <div class="row items-center">
          <div @click.stop="clickMine">
            <avatar :name="nickname" :src="header"></avatar>
          </div>
          <div class="ml-12" @click.stop="clickSession">
            <van-icon
              name="friends-o"
              size="28"
              color="#896C40"
              :badge="singleUnreadCount"
              :badge-props="{ position: 'bottom-right', offset: [-6, -6], 'show-zero': false }"
            />
          </div>
        </div>
      </template>
      <template #right>
        <div class="row items-center">
          <!-- <view v-if="hasLive" class="px-12 box-border">
            <img class="w-28 h-28" src="/images/Live.svg" />
          </view> -->
          <view v-if="hasLive" class="box-border pr-24" @click="isShowLive = !isShowLive">
            <img class="w-24 h-24" :src="isShowLive ? imgLiveClose : imgLiveOpen" />
          </view>
          <view class="box-border" @click="isShowShare = true">
            <van-icon name="share-o" size="24" color="#896C40" />
          </view>
        </div>
      </template>
    </title-bar>
    <div v-if="hasLive" v-show="isShowLive" class="w-full aspect-video bg-black fixed z-10 top-48 left-0 right-0">
      <tc-player :url="liveStreamUrl"></tc-player>
      <!-- <hls-player :url="liveStreamUrl"></hls-player> -->
      <!-- <video-player :url="liveStreamUrl"></video-player> -->
      <!-- <srs-player :url="liveStreamUrl" :show="isShowLive"></srs-player> -->
    </div>
    <div v-if="hasLive && isShowLive" class="w-full shrink-0 aspect-video bg-transparent z-2"></div>
    <div class="w-full col relative box-border overflow-scroll z-2" :class="isShowLive ? '' : ''">
      <div class="box-border p-8">
        <chat-list ref="cList" :load-list="loadChatList" @newCount="onNewMessageCount" @toBottom="newMessageCount = 0">
          <template #item="{ item }">
            <mine-room-chat
              v-if="item.fromUserId == userId"
              :item="item"
              @del="onDelItem"
              @delAll="onDelUserItem"
              @reply="e => (replyMessage = e)"
            ></mine-room-chat>
            <other-room-chat
              v-else
              :item="item"
              @del="onDelItem"
              @delAll="onDelUserItem"
              @reply="e => (replyMessage = e)"
            ></other-room-chat>
          </template>
        </chat-list>
      </div>
    </div>

    <div
      v-if="replyMessage"
      class="w-full row items-center box-border p-8 bg-white fixed z-30 left-0 bottom-[58px] right-0"
    >
      <div class="flex-1 col text-14 box-border px-4 border-0 border-l-1 border-primary border-solid">
        <text class="text-primary font-bold">{{ $t('room.chat.reply') }} {{ replyMessage.fromUserNickName }} :</text>
        <van-image
          v-if="+replyMessage.messageType === MESSAGE_TYPE_IMAGE"
          class="w-72 aspect-square"
          fit="cover"
          :src="replyMessage.content"
        ></van-image>
        <text
          v-else-if="+replyMessage.messageType === MESSAGE_TYPE_TEXT || +replyMessage.messageType === MESSAGE_TYPE_SYS"
          class="w-full text-g-63 line-clamp-1"
        >
          {{ replyMessage.content }}
        </text>
      </div>
      <img class="w-24 h-24 flex-shrink-0" src="/images/ic_close.svg" @click="replyMessage = null" />
    </div>

    <div
      v-if="newMessageCount > 0"
      class="fixed z-10 right-0 bottom-72 w-fit px-8 py-4 bg-white rounded-8 row border border-green border-solid"
      @click="clickNewMessageCount"
    >
      <text class="text-green text-12 font-bold">{{ newMessageCount }}条新消息</text>
    </div>

    <input-bar
      :disable-img="disableImg"
      @sendText="e => checkLogin(txt => sendText(txt), e)"
      @sendImg="e => checkLogin(img => sendImg(img), e)"
    ></input-bar>

    <van-share-sheet
      v-model:show="isShowShare"
      title="立即分享给好友"
      :options="shareOptions"
      @select="onSelectShare"
    ></van-share-sheet>
  </div>
</template>
<script setup name="Home">
import { computed, onActivated, onMounted, ref, watch } from 'vue'
import { ShareSheet as VanShareSheet } from 'vant'
import Avatar from '@/components/Avatar.vue'
import TcPlayer from '@/components/TcPlayer.vue'
import HlsPlayer from '@/components/HlsPlayer.vue'
import SrsPlayer from '@/components/SrsPlayer.vue'
import VideoPlayer from '@/components/VideoPlayer.vue'
import TitleBar from '@/components/TitleBar.vue'
import InputBar from '@/components/InputBar.vue'
import ChatList from './components/ChatList.vue'
import MineRoomChat from './components/MineRoomChat.vue'
import OtherRoomChat from './components/OtherRoomChat.vue'
import useChatRoom from './composable/chatRoom.js'
import imgLiveOpen from '@/assets/images/ic_live_open.svg'
import imgLiveClose from '@/assets/images/ic_live_close.svg'
import { useRouter } from 'vue-router'
import { MESSAGE_TYPE_IMAGE, MESSAGE_TYPE_TEXT, MESSAGE_TYPE_SYS } from '@/store/types'
import { useFeedback, useThird } from '@/composable/tools'
import { storeToRefs } from 'pinia'
import { useUserStore, useCacheStore } from '@/store'

const router = useRouter()
const { header, nickname } = storeToRefs(useUserStore())
const { checkLogin } = useFeedback()
const { isShowShare, shareOptions, onSelectShare } = useThird()
const cacheStore = useCacheStore()
const { liveUrl } = storeToRefs(cacheStore)
const liveStreamUrl = ref(liveUrl.value)
const hasLive = computed(() => {
  return liveStreamUrl.value && liveStreamUrl.value.length > 0
})
const {
  userId,
  disableImg,
  replyMessage,
  cList,
  sendText,
  sendImg,
  loadChatList,
  singleUnreadCount,
  newMessageCount,
  onNewMessageCount,
  clickNewMessageCount,
} = useChatRoom()

const isShowLive = ref(false)

onMounted(async () => {
  await cacheStore.loadLiveDict()
  liveStreamUrl.value = cacheStore.liveUrl
})

const onDelItem = item => {
  cList.value.delItem(item)
}

const onDelUserItem = item => {
  cList.value.delByUserId(item.fromUserId)
}

const clickMine = () => {
  checkLogin(() => {
    router.push({ path: '/mine' })
  })
}

const clickSession = () => {
  checkLogin(() => {
    router.push({ path: '/session' })
  })
}
</script>
<style lang="scss" scoped>
.ic-size {
  @apply w-60 h-60;
}
</style>
