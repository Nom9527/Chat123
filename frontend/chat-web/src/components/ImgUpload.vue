<template>
  <div>
    <a-upload
      v-model:file-list="imgList"
      name="file"
      list-type="picture-card"
      :action="uploadUrl('image')"
      :maxCount="maxCount"
      :multiple="maxCount > 1"
      @change="onChange"
      @preview="handlePreview"
    >
      <div v-if="imgList.length < maxCount">
        <plus-outlined />
        <div style="margin-top: 8px">上传(最多{{ maxCount }}张)</div>
      </div>
    </a-upload>
    <a-modal :open="previewVisible" :title="previewTitle" :footer="null" @cancel="handleCancel">
      <img alt="example" style="width: 100%" :src="previewImage" />
    </a-modal>
  </div>
</template>
<script setup>
import { PlusOutlined } from '@ant-design/icons-vue'
import { uploadUrl } from '@/api'
import { useUpload } from '@/composable/upload'

const { readImgSize } = useUpload()
const emit = defineEmits(['update:modelValue', 'upload'])
const props = defineProps({
  modelValue: {
    type: Array,
    default: () => [],
  },
  urls: {
    type: Array,
    default: () => [],
  },
  maxCount: {
    type: Number,
    default: 9,
  },
})

const { urls, modelValue } = toRefs(props)
const imgList = ref(urls.value.map(url => ({ url })) || [])
watch(
  modelValue,
  v => {
    if (v && v.length > 0) {
      imgList.value = []
      v.forEach(item => {
        if (item) {
          imgList.value.push({
            url: item.objectUrl || item.url,
            ...item,
            name: item.objectId,
            type: 'image/*',
          })
        }
      })
    }
  },
  { immediate: true }
)

const previewVisible = ref(false)
const previewImage = ref('')
const previewTitle = ref('')
const handleCancel = () => {
  previewVisible.value = false
  previewTitle.value = ''
}

const getBase64 = file => {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.readAsDataURL(file)
    reader.onload = () => resolve(reader.result)
    reader.onerror = error => reject(error)
  })
}
const handlePreview = async file => {
  if (!file.url && !file.preview) {
    file.preview = await getBase64(file.originFileObj)
  }
  // 获取图片file的宽高

  previewImage.value = file.url || file.preview
  previewVisible.value = true
  previewTitle.value = file.name || file.url.substring(file.url.lastIndexOf('/') + 1)
}

const emitChange = () => {
  emit('update:modelValue', imgList.value)
  emit('upload', imgList.value)
}

const onChange = ({ file, fileList }) => {
  if (file && file.response) {
    const resp = file.response
    if (resp.status == 1000) {
      file.objectId = resp.content?.objectId
      file.url = resp.content?.objectUrl
      readImgSize(file.originFileObj)
        .then(res => {
          const { width, height } = res
          file.width = width
          file.height = height
        })
        .finally(() => {
          emitChange()
        })
    } else {
      emitChange()
    }
  } else {
    emitChange()
  }
}
</script>
<style lang="scss" scoped></style>
