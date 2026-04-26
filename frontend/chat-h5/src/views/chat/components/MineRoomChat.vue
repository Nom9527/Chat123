<template>
  <div class="w-full row">
    <div class="w-[4%] flex-shrink-0"></div>
    <div class="flex-auto w-0 row items-start">
      <div class="flex-auto w-0 flex flex-col items-end">
        <div class="w-full row items-center justify-end mb-4">
          <text class="text-12 font-bold mr-4 line-clamp-1" :class="isAdmin ? 'font-gradient' : 'text-primary'">
            {{ item.fromUserNickName }}
          </text>
          <text class="text-12 text-green">{{ item.honor || '' }}</text>
        </div>
        <van-popover
          v-model:show="isShowOptions"
          :actions="chatOptions"
          theme="light"
          trigger="manual"
          :show-arrow="false"
          :placement="optionPlacement"
          @select="onClickChatOption"
        >
          <template #reference>
            <div
              v-if="imgs.length > 0"
              class="w-full grid gap-12 box-border p-4 overflow-hidden rounded-8 bg-[#EFFDDE]"
              :class="gridCols"
            >
              <van-image
                v-for="(img, i) in imgs"
                :key="i"
                fit="cover"
                :radius="8"
                class="w-full aspect-square"
                :src="img"
                @click="showImagePreview({ images: imgs, startPosition: i })"
              ></van-image>
            </div>
            <div
              v-if="hasValidContent"
              v-long-press="onChatLongPress"
              class="col box-border w-fit max-w-[100%] py-4 px-8 rounded-8 bg-[#EFFDDE] long-press-style"
            >
              <chat-quote v-if="item.quote" :quote="item.quote"></chat-quote>
              <div class="text-16 text-g-63 text-break">
                {{ item.content }}
                <text class="text-right text-16 ml-4 float-right text-g-8F">{{ HM(item.sendTime) }}</text>
              </div>
            </div>
          </template>
        </van-popover>
      </div>

      <div class="row items-center">
        <div class="triangle"></div>
        <avatar size="44" :src="mineHeader" :name="nickname"></avatar>
      </div>
    </div>
  </div>
</template>
<script setup>
import { toRefs, computed } from 'vue'
import Avatar from '@/components/Avatar.vue'
import { showImagePreview, Popover as VanPopover } from 'vant'
import { useChatRoomItem } from '../composable/chatRoom'
import { useDayjs } from '@/composable/tools'
import { useUserStore } from '@/store'
import { storeToRefs } from 'pinia'
import ChatQuote from './ChatQuote.vue'

const { HM } = useDayjs()
const { header, nickname } = storeToRefs(useUserStore())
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
  defaultHeader,
  isAdmin,
  onChatLongPress,
  optionPlacement,
  isShowOptions,
  chatOptions,
  onClickChatOption,
} = useChatRoomItem(item, emit, singleChat)
const mineHeader = computed(() => header.value || item.value.fromUserPhoto)
</script>

<style lang="scss" scoped>
.triangle {
  width: 0;
  height: 0;
  border-top: 8px solid transparent;
  border-left: 16px solid #effdde;
  border-bottom: 8px solid transparent;
  transform: scaleX(0.6);
  margin-left: -4px;
}
</style>
