<template>
  <van-dialog v-model:show="isShow" :show-confirm-button="false" closeOnClickOverlay @closed="onClosed">
    <div class="w-full col center box-border px-20 pt-14 pb-56">
      <img class="w-44 self-end float-right mb-10" src="/images/ic_close.svg" @click="isShow = false" />
      <qr-code :data="shareUrl"></qr-code>
      <div class="w-full mt-20 bg-g-F1 box-border p-18 rounded-10">
        <text class="text-g-63 text-20 line-clamp-1">{{ shareUrl }}</text>
      </div>
      <div
        class="h-fit mt-20 box-border px-44 py-12 text-g-63 rounded-10 text-28 bg-border-yellow"
        @click="copy(shareUrl)">
        {{ $t('share.copy') }}
      </div>
      <text class="mt-40 w-full text-g-63 text-20">
        <span class="text-red mr-8">*</span>
        {{ $t('share.qr') }}
      </text>
      <i18n-t keypath="share.invite.code" tag="text" class="mt-10 w-full text-g-63 text-20" scope="global">
        <template #code>
          <span class="text-blue">{{ inviteCode }}</span>
        </template>
      </i18n-t>
      <div class="w-full mt-20 row space-x-20 text-g-63 text-20">
        <div class="flex-1 bg-g-F1 rounded-10 box-border px-18 py-12">
          {{ $t('share.mine.id') }}:
          <span class="text-blue">{{ userInfo.id || '' }}</span>
        </div>
        <div class="flex-1 bg-g-F1 rounded-10 box-border px-18 py-12">
          {{ $t('share.parent.id') }}:
          <span class="text-blue">{{ userInfo.pid || '' }}</span>
        </div>
      </div>

      <div class="w-full mt-56 row justify-evenly">
        <a class="share-item" :href="tgUrl" target="_blank">
          <img src="/images/img_tg.png" />
          <text class="mt-10">Telegram</text>
        </a>
        <a class="share-item" :href="twitterUrl" target="_blank">
          <img src="/images/img_twitter.png" />
          <text class="mt-10">Twitter</text>
        </a>
        <a class="share-item" :href="whatsappUrl" target="_blank">
          <img src="/images/img_whats.png" />
          <text class="mt-10">Whatsapp</text>
        </a>
      </div>
    </div>
  </van-dialog>
</template>
<script setup>
import { ref, toRefs, watch, computed } from 'vue'
import { useTools } from '@/composable/tools'
import { useUserStore } from '@/store'
import { storeToRefs } from 'pinia'
import QrCode from './QrCode.vue'
import i18n from '@/locales'
const { t } = i18n.global

const { userInfo } = storeToRefs(useUserStore())
const inviteCode = computed(() => userInfo.value.inviteCode || '')
const shareUrl = computed(() => `${window.location.protocol}//${window.location.host}?inviteCode=${inviteCode.value}`)
const tgUrl = computed(() => `https://t.me/share/url?url=${shareUrl.value}&text=${t('share.desc')}`)
const whatsappUrl = computed(
  () =>
    `https://api.whatsapp.com/send?text=${encodeURIComponent(t('share.desc'))}:${encodeURIComponent(shareUrl.value)}`
)
const twitterUrl = computed(
  () =>
    `https://twitter.com/intent/tweet?url=${encodeURIComponent(shareUrl.value)}&text=${encodeURIComponent(
      t('share.desc')
    )}`
)
const { copy } = useTools()
const props = defineProps({
  show: {
    type: Boolean,
    default: false
  }
})
const emit = defineEmits(['update:show', 'update:date'])
const { show } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})
const onClosed = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped>
.share-item {
  @apply flex flex-col justify-center items-center active:opacity-80 text-g-63 text-20;
  img {
    @apply w-64;
  }
}
</style>
