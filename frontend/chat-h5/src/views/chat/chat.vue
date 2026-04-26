<template>
  <div class="page h-full relative bg-grey-f7">
    <!-- <div class="w-full h-full fixed z-0 left-0 top-0 bg-grey-f7" /> -->
    <!-- <img class="w-full h-full fixed z-0 left-0 top-0" src="/images/bg_chat_room.png" /> -->

    <title-bar :title="showTitle" class="z-20" show-back></title-bar>
    <div class="w-full col relative box-border overflow-scroll z-2">
      <div class="box-border p-8">
        <chat-list ref="cList" :load-list="loadChatList" @newCount="onNewMessageCount">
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
              :single-chat="isSingleChat"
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
  </div>
</template>
<script setup name="Chat">
import { computed, onActivated, onMounted, ref, watch } from 'vue'
import TitleBar from '@/components/TitleBar.vue'
import InputBar from '@/components/InputBar.vue'
import ChatList from './components/ChatList.vue'
import MineRoomChat from './components/MineRoomChat.vue'
import OtherRoomChat from './components/OtherRoomChat.vue'
import useChatRoom from './composable/chatRoom.js'
import { MESSAGE_TYPE_IMAGE, MESSAGE_TYPE_TEXT, MESSAGE_TYPE_SYS } from '@/store/types'
import { useFeedback } from '@/composable/tools'
import { useCacheStore } from '@/store'

const { checkLogin } = useFeedback()
const cacheStore = useCacheStore()

const {
  userId,
  disableImg,
  replyMessage,
  cList,
  sendText,
  sendImg,
  loadChatList,
  isSingleChat,
  showTitle,
  newMessageCount,
  onNewMessageCount,
  clickNewMessageCount,
} = useChatRoom()

onMounted(async () => {
  await cacheStore.loadLiveDict()
})

const onDelItem = item => {
  cList.value.delItem(item)
}

const onDelUserItem = item => {
  cList.value.delByUserId(item.fromUserId)
}
</script>
<style lang="scss" scoped>
.ic-size {
  @apply w-60 h-60;
}
</style>
