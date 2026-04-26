<template>
  <div class="frame">
    <iframe
      id="my-iframe"
      src="/h5"
      allow="camera *; geolocation *; microphone *; autoplay *"
      name="page-frame"
      :style="[{width:screenW},{height:screenH}]"
      :width="screenW"
      :height="screenH"
      @load="onLoad">
    </iframe>
  </div>
</template>

<script setup name="Frame">

import {computed} from 'vue'

const screenW = computed(() => {
    const w = Math.min(window.screen.width, 360)
    return `${w}px`
})

const screenH = computed(() => {
    const screenHeight = window.screen.height - 60
    const h = Math.min(screenHeight, 720)
    return `${h}px`
})

const onLoad = () => {
}
</script>

<style lang="scss" scoped>
.frame {
    width: 100%;
    height: 100vh;
    display: flex;
    align-items: center;
    justify-content: center;
    background-image: linear-gradient(to top, #ebbba7 0%, #cfc7f8 100%);
}

#my-iframe {
    background: white;
    border-radius: 12px;
    border: none;
    &::-webkit-scrollbar {
        width: 0;
        display: none;
    }
}
</style>
