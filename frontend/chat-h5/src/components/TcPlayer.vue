<template>
  <div class="w-full h-full bg-black block">
    <video
      :id="id"
      ref="playerRef"
      class="w-full h-full flex-center"
      playsinline
      webkit-playsinline
      preload="auto"
    ></video>
  </div>
</template>
<script setup>
import TCPlayer from 'tcplayer.js'
import 'tcplayer.js/dist/tcplayer.min.css'
import { nextTick, onBeforeUnmount } from 'vue'
import { ref, watch, toRefs } from 'vue'
import { storeToRefs } from 'pinia'
import { useCacheStore } from '@/store'

const cacheStore = useCacheStore()
const { licenseUrl, licenseKey } = storeToRefs(cacheStore)

const playerRef = ref({})
const player = ref(null)

const props = defineProps({
  url: {
    type: String,
    default: '',
  },
})

const { url } = toRefs(props)
const id = ref(`video-tc-player-${Date.now()}`)

const initPlayer = () => {
  player.value = new TCPlayer(id.value, {
    width: window.screen.width,
    height: window.screen.height,
    sources: [
      {
        type: 'application/x-mpegURL',
        src: url.value,
      },
    ],
    controls: 'system',
    x5_player: true,
    x5_type: 'h5-page',
    x5_fullscreen: true,
    autoplay: true,
    licenseUrl: licenseUrl.value,
    licenseKey: licenseKey.value,
  })
}

watch(
  url,
  v => {
    if (v) {
      nextTick(() => {
        initPlayer()
      })
    }
  },
  { immediate: true }
)

onBeforeUnmount(() => {
  player.value = null
})
</script>
<style lang="scss" scoped></style>
