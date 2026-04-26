<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="isUpdate ? '修改菜单' : '新增菜单'"
    @ok="onClickOk"
    @cancel="onCancel"
  >
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item label="类型">
        <a-radio-group v-model:value="formState.menuType">
          <a-radio :value="0">菜单</a-radio>
          <a-radio :value="1">按钮</a-radio>
        </a-radio-group>
      </a-form-item>
      <a-form-item label="名称" name="name" :rules="[{ required: true, message: '请输入名称', whitespace: true }]">
        <a-input v-model:value="formState.name" />
      </a-form-item>

      <a-form-item label="上级菜单" name="pid" :rules="[{ required: true }]">
        <a-cascader
          v-model:value="formState.pid"
          :options="parentMenus"
          :field-names="{ label: 'name', value: 'id', children: 'children' }"
          change-on-select
          placeholder="上级菜单"
        />
      </a-form-item>

      <a-form-item v-if="isMenu" label="路由" name="url">
        <a-input v-model:value="formState.url" />
      </a-form-item>

      <a-form-item label="排序" name="sort">
        <a-input-number v-model:value="formState.sort" :min="0" :precision="0" />
      </a-form-item>

      <a-form-item label="授权标识" name="permissions">
        <a-input v-model:value="formState.permissions" />
      </a-form-item>

      <a-form-item v-if="isMenu" label="图标" name="icon">
        <a-select v-model:value="formState.icon" :open="isOpenIconBox" allow-clear @focus="isOpenIconBox = true">
          <template #dropdownRender>
            <div class="w-full col">
              <div class="w-full grid grid-cols-10 gap-8 max-h-[50vh] overflow-scroll">
                <r-icon
                  v-for="(icon, index) in currentIcons"
                  :key="index"
                  :icon="icon"
                  class="text-black"
                  @click="selectedIcon(icon)"
                ></r-icon>
              </div>
              <a-pagination
                v-model:current="iconCurrent"
                :total="icons.length"
                :pageSize="iconPageSize"
                hideOnSinglePage
                :showSizeChanger="false"
              />
            </div>
          </template>
        </a-select>
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, reactive, watch, toRefs, computed } from 'vue'
import { useFeedback } from '@/composable'
import { icons } from '@/core/icons'
import { isNull } from '@/utils'
import { isArray } from 'lodash'
import { getMenuList, updateMenu, saveMenu } from '@/api'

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
const isShow = ref(show.value)
const detail = ref(item.value)
watch(show, v => {
  isShow.value = v
  if (v) {
    loadMenus()
  }
})

const isUpdate = computed(() => !isNull(detail.value))
const emit = defineEmits(['update:show', 'success'])

const menus = ref([])
const loadMenus = async () => {
  const resp = await getMenuList()
  menus.value = resp
}
const parentMenus = computed(() => {
  const first = { id: '0', name: '一级菜单' }
  return [first, ...menus.value]
})

const isOpenIconBox = ref(false)
const iconCurrent = ref(1)
const iconPageSize = 100
const currentIcons = computed(() =>
  icons.slice((iconCurrent.value - 1) * iconPageSize, Math.min(iconCurrent.value * iconPageSize, icons.length)),
)

const findMenusByPid = pid => {
  if (!pid) return null
  const path = []
  function searchMenu(mList, targetPid) {
    for (const menu of mList) {
      if (menu.pid == targetPid) {
        path.push(menu)
        return true // 找到目标，返回 true
      }
      if (menu.children) {
        path.push(menu) // 先记录当前节点
        const found = searchMenu(menu.children, targetPid) // 递归搜索
        if (found) return true // 如果找到目标，直接返回 true
        path.pop() // 没找到目标，回溯
      }
    }
    return false // 遍历完当前层，未找到目标
  }
  searchMenu(menus.value, pid) // 调用递归函数
  return path // 返回路径
}

const defaultForm = {
  menuType: 0,
  name: '',
  pid: '',
  url: '',
  sort: 0,
  permissions: '',
  icon: '',
}

const rForm = ref()
const formState = reactive(defaultForm)
const isMenu = computed(() => formState.menuType == '0')
watch(
  item,
  v => {
    detail.value = v
    Object.assign(formState, !isNull(v) ? v : defaultForm)
  },
  { immediate: true },
)

watch(menus, v => {
  const pMenus = findMenusByPid(formState.pid)
  if (pMenus && pMenus.length > 1) {
    const arr = pMenus.slice(0, pMenus.length - 1)
    formState.pid = arr.map(m => m.id)
  }
})

const selectedIcon = icon => {
  formState.icon = icon
  isOpenIconBox.value = false
}

const { requestWithLoading } = useFeedback()

const onClickOk = () => {
  rForm.value
    .validate()
    .then(() => {
      requestWithLoading(async () => {
        const { menuType, name, pid, url, sort, permissions, icon } = formState
        const p = isArray(pid) && pid.length > 0 ? pid[pid.length - 1] : pid
        if (isUpdate.value) {
          await updateMenu({ menuType, name, pid: p, url, sort, permissions, icon: icon || '', id: detail.value.id })
        } else {
          await saveMenu({ menuType, name, pid: p, url, sort, permissions, icon: icon || '' })
        }
        emit('success')
        isShow.value = false
        onCancel()
      })
    })
    .catch(e => {
      console.error('validate err:', e)
    })
}

const onCancel = () => {
  isOpenIconBox.value = false
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped></style>
