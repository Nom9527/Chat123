<template>
  <div class="page h-full">
    <title-bar title="在线直播" show-back></title-bar>
    <div class="w-full flex-1 col flex-center bg-black">
      <video-player :url="liveUrl"></video-player>
    </div>
  </div>
</template>
<script setup>
import VideoPlayer from '@/components/VideoPlayer.vue'
import TitleBar from '@/components/TitleBar.vue'
import { ref } from 'vue'
import { useRoute } from 'vue-router'
import { safeBack } from '@/router'
import { useFeedback } from '@/composable'
const route = useRoute()
const { showFail } = useFeedback()

const liveUrl = ref(route.query.url)

if (!liveUrl.value || liveUrl.value.length == 0) {
  showFail('直播地址不存在')
  safeBack()
}
</script>
<style lang="scss" scoped></style>
