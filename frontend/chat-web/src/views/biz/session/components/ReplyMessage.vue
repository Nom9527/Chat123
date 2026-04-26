<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="`回复${detail.fromNickname || detail.fromUserName}`"
    @ok="onClickOk"
    @cancel="onCancel"
  >
    <a-form ref="rForm" class="w-full box-border p-s-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item label="回复内容" name="content">
        <a-input v-model:value="formState.content" :maxlength="120" />
      </a-form-item>
      <a-form-item label="回复图片" class="mt-12">
        <img-upload v-model="replayImages" :max-count="1"></img-upload>
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, reactive, watch, toRefs, computed } from 'vue'
import ImgUpload from '@/components/ImgUpload.vue'
import { useFeedback } from '@/composable'
import { replyChat } from '@/api'
import { isNull, debounceFn } from '@/utils'
import { message } from 'ant-design-vue'

const props = defineProps({
  show: {
    type: Boolean,
    default: false,
  },
  item: {
    type: Object,
    default: () => {},
  },
})
const { show, item } = toRefs(props)
const detail = ref(item.value)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const emit = defineEmits(['update:show', 'success'])

const defaultForm = {
  content: '',
  replayImage: null,
}

const replayImages = ref([])

const rForm = ref()
const formState = reactive(defaultForm)
watch(
  item,
  v => {
    detail.value = v
    Object.assign(formState, !isNull(v) ? v : defaultForm)
    formState.content = ''
  },
  { immediate: true }
)

const { requestWithLoading } = useFeedback()
const onClickOk = debounceFn(() => {
  if (replayImages.value == 0 && !formState.content) {
    message.error('请输入回复内容或图片')
    return
  }
  rForm.value
    .validate()
    .then(() => {
      requestWithLoading(async () => {
        formState.groupId = 2
        formState.groupType = 2
        formState.recoverId = item.value?.id
        if (replayImages.value.length > 0) {
          // 回复图片
          for (const img of replayImages.value) {
            formState.messageType = 2
            formState.width = img.width
            formState.high = img.height
            await replyChat({ ...formState, content: img.url })
          }
        }
        if (formState.content) {
          formState.messageType = 1 //消息类型，1文字 2图片 3语音 4系统消息 99:自定义表情
          // 回复内容
          await replyChat({ ...formState })
        }
        emit('success')
        isShow.value = false
        onCancel()
      })
    })
    .catch(e => {
      console.error('validate err:', e)
    })
})

const onCancel = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="less" scoped></style>
