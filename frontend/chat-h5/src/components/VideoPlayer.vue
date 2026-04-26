<template>
  <div class="w-full h-full bg-black block">
    <video
      id="video-js-player"
      ref="playerRef"
      class="video-js vjs-default-skin w-full h-full"
      autoplay
      loop
      fluid
      preload="auto"
    >
      <p class="vjs-no-js">
        To view this video please enable JavaScript, and consider upgrading to a web browser that supports HTML5 video
      </p>
    </video>
  </div>
</template>
<script setup>
import videojs from 'video.js'
import 'video.js/dist/video-js.css'
import { nextTick } from 'vue'
import { ref, watch, onUnmounted, toRefs } from 'vue'

const playerRef = ref({})
const player = ref(null)

const props = defineProps({
  url: {
    type: String,
    default: '',
  },
})

const { url } = toRefs(props)

const initPlayer = () => {
  player.value = videojs(
    playerRef.value,
    {
      // width: window.screen.width,
      // height: window.screen.height,
      playsinline: true, // 首选非全屏播放
      enableSmoothSeeking: true,
      sources: [
        {
          type: 'application/x-mpegURL',
          src: url.value,
        },
      ],
    },
    function () {
      player.value.play()
    }
  )
}
const distroyPlayer = () => {
  if (player.value) {
    player.value.dispose()
  }
}

watch(
  url,
  v => {
    if (v) {
      nextTick(() => {
        distroyPlayer()
        initPlayer()
      })
    }
  },
  { immediate: true }
)

onUnmounted(() => {
  distroyPlayer()
})
</script>
<style lang="scss" scoped></style>
