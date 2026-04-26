<template>
  <div class="w-full flex-1 col text-16 box-border p-8 my-4 bg-[#EFFDAD]">
    <text class="text-primary font-bold">{{ $t('room.chat.reply') }} {{ quote.fromName }} :</text>
    <van-image
      v-if="+quote.type === MESSAGE_TYPE_IMAGE"
      class="w-36 aspect-square"
      fit="cover"
      :src="quote.body.content"></van-image>
    <text
      v-else-if="+quote.type === MESSAGE_TYPE_TEXT || +quote.type === MESSAGE_TYPE_SYS"
      class="w-full text-g-63 line-clamp-1">
      {{ quote.body.content }}
    </text>
  </div>
</template>
<script setup>
import { MESSAGE_TYPE_IMAGE,MESSAGE_TYPE_TEXT ,MESSAGE_TYPE_SYS} from '@/store/types'
defineProps({
    quote: {
        type: Object,
        default: () => { }
    }
})
</script>
<style lang="scss" scoped>
</style>