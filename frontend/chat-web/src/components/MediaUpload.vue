<template>
  <div>
    <a-upload-dragger
      v-model:file-list="mediaList"
      name="file"
      :accept="acceptType"
      list-type="text"
      :action="uploadUrl(audio ? 'audio' : 'video')"
      :maxCount="maxCount"
      :multiple="maxCount > 1"
      @change="onChange"
    >
      <p class="ant-upload-drag-icon">
        <inbox-outlined></inbox-outlined>
      </p>
      <p class="ant-upload-text">点击或拖拽{{ audio ? '音频' : '视频' }}文件到此处上传</p>
    </a-upload-dragger>
  </div>
</template>
<script setup>
import { InboxOutlined } from '@ant-design/icons-vue'
import { uploadUrl } from '@/api'
import { computed } from 'vue'

const emit = defineEmits(['update:modelValue'])
const props = defineProps({
  modelValue: {
    type: Array,
    default: () => [],
  },
  urls: {
    type: Array,
    default: () => [],
  },
  audio: {
    type: Boolean,
    default: false,
  },
  maxCount: {
    type: Number,
    default: 1,
  },
})

const { urls, modelValue, audio } = toRefs(props)
const mediaList = ref(urls.value.map(url => ({ url })) || [])
const acceptType = computed(() => (audio.value ? 'audio/*' : 'video/*'))
watch(
  modelValue,
  v => {
    if (v && v.length > 0) {
      mediaList.value = []
      v.forEach(item => {
        if (item) {
          mediaList.value.push({
            url: item.objectUrl || item.url,
            ...item,
            name: item.objectId,
            type: acceptType.value,
          })
        }
      })
    }
  },
  { immediate: true }
)

const onChange = ({ file, fileList }) => {
  if (file && file.response) {
    const resp = file.response
    if (resp.status == 1000) {
      file.objectId = resp.content?.objectId
      file.url = resp.content?.objectUrl
    }
  }
  emit('update:modelValue', fileList)
  emit('upload', mediaList.value)
}
</script>
<style lang="scss" scoped></style>
