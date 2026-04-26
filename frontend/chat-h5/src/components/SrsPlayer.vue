<template>
  <div class="w-full h-full bg-black block">
    <video id="video-srs-player" ref="playerRef" class="w-full h-full" preload="auto" playsinline autoplay></video>
  </div>
</template>
<script setup>
import { nextTick } from 'vue'
import { ref, watch, onUnmounted, toRefs } from 'vue'

const playerRef = ref(null)

const props = defineProps({
  url: {
    type: String,
    default: '',
  },
  show: {
    type: Boolean,
    default: false,
  },
})

const { url, show } = toRefs(props)

const rtcPlayer = ref(null)
const initPlayer = () => {
  rtcPlayer.value = new SrsRtcWhipWhepAsync()
  playerRef.value.srcObject = rtcPlayer.value.stream
  // video标签
  rtcPlayer.value
    .play(url.value, {})
    .then(result => {
      console.log('play result ', result)
    })
    .catch(err => {
      console.error('play err ', err)
      rtcPlayer.value.close()
    })
}
const distroyPlayer = () => {
  if (rtcPlayer.value) {
    rtcPlayer.value.close()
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
watch(show, v => {
  console.log('show:', v)
})

onUnmounted(() => {
  distroyPlayer()
})
</script>
<style lang="scss" scoped></style>
