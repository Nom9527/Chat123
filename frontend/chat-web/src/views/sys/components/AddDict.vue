<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="isUpdate ? '修改字典' : '新增字典'"
    @ok="onClickOk"
    @cancel="onCancel">
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item
        label="字典编码"
        name="dicCode"
        :rules="[{ required: true, message: '请输入字典编码', whitespace: true }]">
        <a-input v-model:value="formState.dicCode" :maxlength="48" />
      </a-form-item>

      <a-form-item label="上级编码" name="parentCode">
        <a-input v-model:value="formState.parentCode" :maxlength="48" />
      </a-form-item>

      <a-form-item
        label="字典Key"
        name="dicKey"
        :rules="[{ required: true, message: '请输入字典Key', whitespace: true }]">
        <a-input v-model:value="formState.dicKey" :maxlength="48" />
      </a-form-item>

      <a-form-item
        label="字典值"
        name="dicValue"
        :rules="[{ required: true, message: '请输入字典值', whitespace: true }]">
        <a-textarea
          v-model:value="formState.dicValue"
          :autoSize="{ minRows: 2, maxRows: 8 }"
          allowClear
          placeholder="输入字典值"></a-textarea>
      </a-form-item>

      <a-form-item label="排序" name="sort">
        <a-input-number v-model:value="formState.sort" :min="1" :precision="0" />
      </a-form-item>

      <a-form-item
        label="字典描述"
        name="description">
        <a-textarea
          v-model:value="formState.description"
          :autoSize="{ minRows: 2, maxRows: 8 }"
          placeholder="输入字典描述"
          :maxlength="480"></a-textarea>
      </a-form-item>

      <a-form-item label="是否启用">
        <a-radio-group v-model:value="formState.enabled">
          <a-radio :value="1">启用</a-radio>
          <a-radio :value="0">停用</a-radio>
        </a-radio-group>
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, reactive, watch, toRefs, computed } from 'vue'
import { useFeedback } from '@/composable'
import { saveDict } from '@/api'
import { isNull, debounceFn } from '@/utils'

const props = defineProps({
  show: {
    type: Boolean,
    default: false
  },
  item: {
    type: Object,
    default: () => {}
  }
})
const { show, item } = toRefs(props)
const detail = ref(item.value)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const emit = defineEmits(['update:show', 'success'])

const defaultForm = {
  description: '',
  dicCode: '',
  dicKey: '',
  dicValue: '',
  parentCode: '',
  sort: 1,
  enabled: 1
}

const isUpdate = computed(() => !isNull(detail.value))
const rForm = ref()
const formState = reactive(defaultForm)
watch(
  item,
  v => {
    detail.value = v
    Object.assign(formState, !isNull(v) ? v : defaultForm)
  },
  { immediate: true }
)

const { requestWithLoading } = useFeedback()
const onClickOk = debounceFn(() => {
  rForm.value
    .validate()
    .then(() => {
      requestWithLoading(async () => {
        await saveDict({ ...formState })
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
<style lang="scss" scoped></style>
