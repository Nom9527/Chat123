<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="isUpdate ? '修改部门' : '新增部门'"
    :okButtonProps="{ loading }"
    @ok="onClickOk"
    @cancel="onCancel">
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item label="名称" name="name" :rules="[{ required: true, message: '请输入名称', whitespace: true }]">
        <a-input v-model:value="formState.name" :maxlength="24" />
      </a-form-item>

      <a-form-item label="上级单位" name="pid">
        <a-cascader
          v-model:value="formState.pid"
          :options="parentDepts"
          :field-names="{ label: 'name', value: 'id', children: 'children' }"
          change-on-select
          placeholder="上级单位"/>
      </a-form-item>

      <a-form-item label="排序" name="sort">
        <a-input-number v-model:value="formState.sort" :min="0" :precision="0" />
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, watch, toRefs, computed, onMounted, nextTick } from 'vue'
import { useFeedback } from '@/composable'
import { isNull } from '@/utils'
import { updateDept, saveDept } from '@/api'
import { useCacheStore } from '@/store'
import { storeToRefs } from 'pinia'

const cache = useCacheStore()
const { depts } = storeToRefs(cache)
const { loadDepts, findDeptGroup } = cache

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
const isShow = ref(show.value)
const detail = ref(item.value)
const defaultForm = {
  name: '',
  pid: '',
  sort: 0
}
watch(show, v => {
  isShow.value = v
})

const isUpdate = computed(() => !isNull(detail.value))
const emit = defineEmits(['update:show', 'success'])

const parentDepts = computed(() => depts.value)

const rForm = ref()
const formState = ref(defaultForm)
watch(
  item,
  v => {
    detail.value = v
    if (!isNull(v)) {
      formState.value = { ...detail.value }
      nextTick(() => {
        const list = findDeptGroup(v.pid)
        formState.value.pid = list.map(it => it.id)
      })
    } else {
      formState.value = defaultForm
    }
  },
  { immediate: true }
)
const { requestWithLoading } = useFeedback()

const loading = ref(false)
const onClickOk = () => {
  if (loading.value) return
  loading.value = true
  rForm.value
    .validate()
    .then(
      () => {
        requestWithLoading(async () => {
          const { name, pid, sort } = formState.value
          let parentId = pid
          if (pid.length === 0 || pid[0] === '') {
            parentId = null
          } else {
            parentId = pid[pid.length - 1]
          }
          if (isUpdate.value) {
            await updateDept({ name, pid: parentId, sort, id: detail.value.id })
          } else {
            await saveDept({ name, pid: parentId, sort })
          }
          await loadDepts()
          emit('success')
          isShow.value = false
          onCancel()
        })
      },
      {
        complete: () => {
          loading.value = false
        }
      }
    )
    .catch(e => {
      console.error('validate err:', e)
    })
    .finally(() => {
      loading.value = false
    })
}

const onCancel = () => {
  emit('update:show', isShow.value)
}

onMounted(() => {
  loadDepts()
})
</script>
<style lang="scss" scoped></style>
