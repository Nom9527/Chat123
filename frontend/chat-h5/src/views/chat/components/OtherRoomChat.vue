<template>
  <div class="w-full row">
    <div class="flex-1 row items-start">
      <div class="row items-center">
        <avatar size="44" :src="headerUrl" :name="username"></avatar>
        <div class="triangle" :class="isSysMessage ? 'triangle-sys' : ''"></div>
      </div>
      <div class="flex-1 w-0 flex flex-col">
        <div class="w-full row items-center mb-4">
          <div class="text-12 font-bold line-clamp-1" :class="item.role == 1 ? 'font-gradient' : 'text-g-8F'">
            {{ item.fromUserNickName || '' }}
          </div>
          <text class="text-10 text-white bg-green px-4 py-2 rounded-4 font-bold ml-4">
            #{{ item.fromUserId || '' }}
          </text>
          <text v-if="isAdminMessage" class="text-10 px-4 py-2 text-white bg-red-60 rounded-4 font-bold ml-4">
            管理员
          </text>
        </div>
        <van-popover
          v-model:show="isShowOptions"
          :actions="chatOptions"
          trigger="manual"
          theme="light"
          :placement="optionPlacement"
          :show-arrow="false"
          @select="onClickChatOption"
        >
          <template #reference>
            <div
              v-if="imgs.length > 0"
              class="w-full grid gap-12 box-border p-4 overflow-hidden rounded-8 bg-white"
              :class="gridCols"
            >
              <van-image
                v-for="(img, i) in imgs"
                :key="i"
                class="w-full aspect-square"
                fit="cover"
                :radius="8"
                :src="img"
                @click="showImagePreview({ images: imgs, startPosition: i })"
              ></van-image>
            </div>
            <div
              v-if="hasValidContent"
              v-long-press="onChatLongPress"
              class="col box-border w-fit max-w-[100%] py-4 px-8 rounded-10 long-press-style"
              :class="isSysMessage ? 'bg-yellow-8c' : 'bg-white'"
            >
              <chat-quote v-if="item.quote" :quote="item.quote"></chat-quote>
              <div class="text-16 text-black text-break">
                {{ item.content }}
                <text class="text-right text-16 ml-4 float-right text-g-8F">{{ HM(item.sendTime) }}</text>
              </div>
            </div>
          </template>
        </van-popover>
      </div>
    </div>
    <div class="w-[4%]"></div>
  </div>
</template>
<script setup>
import { toRefs, computed } from 'vue'
import { showImagePreview, Popover as VanPopover } from 'vant'
import Avatar from '@/components/Avatar.vue'
import { useChatRoomItem } from '../composable/chatRoom'
import { useDayjs } from '@/composable/tools'
import ChatQuote from './ChatQuote.vue'

const { HM } = useDayjs()
const emit = defineEmits(['del', 'delAll', 'reply'])
const props = defineProps({
  item: {
    type: Object,
    default: () => {},
  },
  singleChat: {
    type: Boolean,
    default: false,
  },
})
const { item, singleChat } = toRefs(props)
const {
  imgs,
  hasValidContent,
  gridCols,
  isSysMessage,
  defaultHeader,
  isAdmin,
  isAdminMessage,
  onChatLongPress,
  optionPlacement,
  isShowOptions,
  chatOptions,
  onClickChatOption,
} = useChatRoomItem(item, emit, singleChat)

const headerUrl = computed(() => item.value.fromUserPhoto)
const username = computed(() => item.value.fromUserNickName)
</script>
<style lang="scss" scoped>
.triangle {
  width: 0;
  height: 0;
  border-top: 8px solid transparent;
  border-right: 16px solid white;
  border-bottom: 8px solid transparent;
  transform: scaleX(0.6);
  margin-right: -4px;
}

.triangle-sys {
  border-right: 16px solid #ffe68c !important;
}
</style>
