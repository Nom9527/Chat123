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
import Hls from 'hls.js'
import { nextTick } from 'vue'
import { useFeedback } from '@/composable'
import { ref, watch, onUnmounted, toRefs } from 'vue'

const { showFail } = useFeedback()
const playerRef = ref({})
const player = ref(null)

const props = defineProps({
  url: {
    type: String,
    default: '',
  },
})

const { url } = toRefs(props)

const hls = ref(null)
const initPlayer = () => {
  if (Hls.isSupported()) {
    hls.value = new Hls()
    hls.value.on(Hls.Events.MEDIA_ATTACHED, function () {
      console.log('video and hls.js are now bound together !')
    })
    hls.value.on(Hls.Events.MANIFEST_PARSED, function (event, data) {
      console.log('manifest loaded, found ' + data.levels.length + ' quality level')
    })
    hls.value.on(Hls.Events.ERROR, function (event, data) {
      console.error('error happened: ' + data.type, data.details, data.fatal)
    })
    hls.value.loadSource(url.value)
    hls.value.attachMedia(playerRef.value)
  } else {
    showFail('当前浏览器不支持HLS')
  }
}
const distroyPlayer = () => {
  if (hls.value) {
    hls.value.destroy()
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
