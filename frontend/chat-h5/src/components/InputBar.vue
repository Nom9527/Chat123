<template>
  <div class="w-full">
    <div class="w-full h-64 block"></div>
    <div class="w-full row items-end bg-white px-6 py-8 border-t fixed z-10 left-0 bottom-0 right-0">
      <van-field
        v-model="content"
        clearable
        :placeholder="placeholder || $t('input.placeholder')"
        rows="1"
        autosize
        type="textarea"
        :maxlength="maxlength"
        left-icon="edit"
        class="flex-1 input-field max-h-[20vh] overflow-scroll"
      ></van-field>
      <div class="box-border row pl-8">
        <div v-if="content.trim().length > 0" class="btn-operate text-14 bg-border-yellow" @click="clickSendText">
          {{ $t('send') }}
        </div>
        <van-uploader
          v-else-if="showImg"
          ref="rUploader"
          v-model="imgList"
          max-count="1"
          :preview-image="false"
          :deletable="false"
        >
          <van-icon size="32" name="photo-o" color="gray" />
        </van-uploader>
      </div>
    </div>
  </div>
</template>
<script setup>
import { Field as VanField, Uploader as VanUploader } from 'vant'
import { ref, watch, toRefs } from 'vue'
import { debounce } from 'lodash'

const props = defineProps({
  placeholder: {
    type: String,
    default: '',
  },
  maxlength: {
    type: Number,
    default: 400,
  },
  value: {
    type: String,
    default: '',
  },
  disableImg: {
    type: Boolean,
    default: false,
  },
})
const { disableImg } = toRefs(props)

const emit = defineEmits(['sendText', 'sendImg'])

const showImg = ref(!disableImg.value)
const rUploader = ref()
const imgList = ref([])
const content = ref('')
const clickSendText = debounce(
  () => {
    emit('sendText', content.value.trim())
    content.value = ''
  },
  500,
  { leading: true, trailing: false }
)

watch(imgList, v => {
  if (imgList.value.length > 0) {
    emit('sendImg', imgList.value[0])
    imgList.value.splice(0, imgList.value.length)
  }
})
watch(
  disableImg,
  v => {
    showImg.value = !v
  },
  { immediate: true, deep: true }
)
</script>
<style lang="scss" scoped>
.input-field {
  @apply text-14 bg-g-F1 rounded-8;
}
</style>
