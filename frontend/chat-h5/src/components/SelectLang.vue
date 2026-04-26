<template>
  <van-popover
    v-model:show="isShowLang"
    :actions="langOptions"
    theme="dark"
    placement="bottom-end"
    @select="onSelectLang">
    <template #reference>
      <img class="h-50 w-50 ml-20" :src="langIcon" />
    </template>
  </van-popover>
</template>
<script setup>
import { ref, computed } from 'vue'
import { useAppStore } from '@/store'
import { storeToRefs } from 'pinia'
import { Popover as VanPopover } from 'vant'
import { LANGUAGE_EN_US, LANGUAGE_ZH_HK, LANGUAGE_ZH_CN } from '@/store/types'
import flagEn from '@/assets/images/us.png'
import flagTw from '@/assets/images/tw.png'
import flagSg from '@/assets/images/sg.png'

const app = useAppStore()
const { lang } = storeToRefs(app)
const { setLang } = app
const isShowLang = ref(false)
const langIcon = computed(() => {
  switch (lang.value) {
    case LANGUAGE_EN_US:
      return flagEn
    case LANGUAGE_ZH_CN:
      return flagSg
    default:
      return flagTw
  }
})

const langOptions = computed(() => [
  { text: 'English', lang: LANGUAGE_EN_US, icon: flagEn, color: lang.value === LANGUAGE_EN_US ? '#896C40' : '#FFF' },
  { text: '繁體中文', lang: LANGUAGE_ZH_HK, icon: flagTw, color: lang.value === LANGUAGE_ZH_HK ? '#896C40' : '#FFF' },
  { text: '简体中文', lang: LANGUAGE_ZH_CN, icon: flagSg, color: lang.value === LANGUAGE_ZH_CN ? '#896C40' : '#FFF' }
])

const onSelectLang = async res => {
  await setLang(res.lang || LANGUAGE_ZH_HK)
}
</script>
<style lang="scss" scoped></style>
