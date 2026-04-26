<template>
  <van-dialog v-model:show="isShow" :show-confirm-button="false" closeOnClickOverlay @closed="onClosed">
    <div class="w-full col box-border px-16 py-22">
      <div class="w-full text-center text-16 text-g-63 font-bold">修改用户信息</div>
      <van-form class="form-root w-full col mt-20" @submit="submitEdit">
        <text class="text-14 text-g-63 mb-10">昵称:</text>
        <van-field
          v-model="name"
          class="input-field"
          placeholder="请输入昵称"
          :rules="[{ pattern: /^.{2,16}$/, message: '请输入2-16个字符', trigger: 'onBlur' }]"
        />
        <text class="text-14 text-g-63 my-10">头像:</text>
        <van-uploader v-model="imgList" reupload max-count="1" :preview-image="true"></van-uploader>
        <!-- <div class="mt-10 w-full grid grid-cols-4 gap-8 max-h-36vh overflow-scroll">
          <img v-for="(item, index) in photos" :key="index" class="w-full aspect-square rounded-full"
            :class="selectPhoto == item ? 'border-4 border-solid border-green-91' : ''" :src="item"
            @click="selectPhoto = item"></img>
        </div> -->

        <div class="w-full row space-x-10 mt-20">
          <van-button type="primary" color="#CDCDCD" class="flex-1" @click="isShow = false">取消</van-button>
          <van-button type="primary" color="#896C40" class="flex-1" native-type="submit">修改</van-button>
        </div>
      </van-form>
    </div>
  </van-dialog>
</template>
<script setup>
import { Form as VanForm, Field as VanField, Uploader as VanUploader, Button as VanButton } from 'vant'
import { onMounted, ref, toRefs, watch } from 'vue'
import { useFeedback } from '@/composable/tools'
import { useUserStore } from '@/store'
import useImage from '@/composable/image'
import { uploadImage } from '@/api/request'
import { storeToRefs } from 'pinia'
import { updateUserInfo, getPhotos } from '@/api'

const { createUploadForm } = useImage()
const { requestWithLoading, showSuccess } = useFeedback()
const user = useUserStore()
const { nickname, header } = storeToRefs(user)
const name = ref(nickname.value)
const props = defineProps({
  show: {
    type: Boolean,
    default: false,
  },
})
const { show } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})
const emit = defineEmits(['update:show', 'success'])

const selectPhoto = ref('')
const photos = ref([])
const loadPhotos = () => {
  getPhotos().then(res => {
    photos.value = res
  })
}
const imgList = ref([])

const submitEdit = () => {
  if (imgList.value.length > 0) {
    const img = imgList.value[0]
    selectPhoto.value = img.url || img.objectUrl
  }
  if (name.value == nickname.value && selectPhoto.value == header.value) {
    // 没有变化
    isShow.value = false
    return
  }
  requestWithLoading(
    async () => {
      if (imgList.value.length > 0) {
        const img = imgList.value[0]
        if (img.file) {
          const { fd } = await createUploadForm(img.file)
          fd.append('type', 'image')
          const { objectUrl } = await uploadImage(fd)
          selectPhoto.value = objectUrl
        }
      }
      await updateUserInfo({
        nickName: name.value,
        avatar: selectPhoto.value || header.value,
      })
      emit('success')
      user.loadUserInfo()
      await showSuccess(`修改昵称${name.value}成功`)
      isShow.value = false
    },
    { forbidClick: true },
  )
}

const onClosed = () => {
  emit('update:show', isShow.value)
}

onMounted(() => {
  // loadPhotos()
  if (header.value) {
    imgList.value.push({ url: header.value })
  }
})
</script>
<style lang="scss" scoped>
.form-root {
  --van-field-placeholder-text-color: var(--g-8F);
  --van-cell-line-height: 1;
}
</style>
