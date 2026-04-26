<template>
  <div class="w-full h-[60vw] bg-black block">
    <div id="video-rtc-player" ref="playerRef" class="w-full h-full"></div>
  </div>
</template>
<script setup>
import HWLLSPlayer from 'HWLLSPlayer'
import { nextTick } from 'vue'
import { useFeedback } from '@/composable/tools'
import { ref, watch, onUnmounted, toRefs } from 'vue'

const playerRef = ref({})
const player = ref(null)
const { showFail } = useFeedback()

const props = defineProps({
  url: {
    type: String,
    default: ''
  }
})

const { url } = toRefs(props)

const options = {
  elementId: 'video-rtc-player',
  objectFit: 'cover',
  showLoading: true,
  autoPlay: true
}

const initPlayer = async () => {
  const client = HWLLSPlayer.createClient('webrtc')
  client.on('video-start', () => {
    console.log('video-start')
  })

  client.on('audio-start', () => {
    console.log('audio-start')
  })

  client.on('Error', async error => {
    console.error('video client error: ', error)
    if (error.errCode === 50000007 || error.errCode === 50000022) {
      const commonClient = HWLLSPlayer.createClient('flv') // "hls"
      await commonClient.startPlay(url.value, options)
    }
  })

  player.value = client

  try {
    await client.startPlay(url.value, options)
  } catch (error) {
    console.error('startPlay fail', error)
    if (error.getCode && error.getCode() === 50000021) {
      const commonClient = HWLLSPlayer.createClient('flv') // "hls"
      await commonClient.startPlay(url.value, options)
    }
  }
}

const isBrowserSupport = async () => {
  let check = false
  try {
    check = await HWLLSPlayer.checkSystemRequirements()
    console.warn('browser isSupport: ' + check)
  } catch (error) {
    console.error(`check browser isSupport error: ${error.getCode()} - ${error.getMsg()}`)
    if (error.getCode && error.getCode() === 50000006) {
      const commonClient = HWLLSPlayer.createClient('flv') // "hls"
      await commonClient.startPlay(url.value, options)
    }
  }
  return check
}

const start = async () => {
  const support = await isBrowserSupport()
  if (support) {
    nextTick(() => {
      initPlayer()
    })
  } else {
    showFail('current browser is not supported!')
  }
}
const distroyPlayer = () => {
  if (player.value) {
    try {
      player.value.stopPlay()
      player.value.destoryClient()
      console.log('stopPlay success')
    } catch (error) {
      console.error('stopPlay fail', error)
    }
  }
}

watch(
  url,
  v => {
    distroyPlayer()
    if (v) {
      start()
    }
  },
  { immediate: true }
)


onUnmounted(() => {
  distroyPlayer()
})
</script>
<style lang="less" scoped></style>
