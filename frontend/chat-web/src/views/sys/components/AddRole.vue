<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="isUpdate ? '修改角色' : '新增角色'"
    @ok="onClickOk"
    @cancel="onCancel"
  >
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item label="名称" name="name" :rules="[{ required: true, message: '请输入名称', whitespace: true }]">
        <a-input v-model:value="formState.name" :maxlength="24" />
      </a-form-item>

      <a-form-item label="备注" name="remark">
        <a-input v-model:value="formState.remark" :maxlength="48" />
      </a-form-item>
      <a-form-item label="菜单授权" name="menus">
        <a-tree
          v-model:checkedKeys="checkedMenuIdList"
          checkable
          checkStrictly
          :tree-data="tableData"
          @check="onCheckMenu"
        >
          <template #title="{ name }">
            {{ name }}
          </template>
        </a-tree>
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, watch, toRefs, computed, onMounted, nextTick } from 'vue'
import { useFeedback } from '@/composable'
import { useTools } from '@/composable'
import { isNull } from '@/utils'
import { getMenuList, saveRole, updateRole, getRole } from '@/api'
import { debounce } from 'lodash'
import { useCacheStore } from '@/store'

const { loadRoles } = useCacheStore()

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

const isUpdate = computed(() => !isNull(detail.value))
const menus = ref([])
const { formatTableData } = useTools()
const tableData = computed(() => formatTableData(menus.value))

const rForm = ref()
const defaultForm = {
  name: '',
  remark: '',
  menuIdList: [],
}
const formState = ref(defaultForm)
const checkedMenuIdList = ref([])

watch(
  item,
  v => {
    detail.value = v
    if (!isNull(v) && v.id) {
      nextTick(() => {
        loadRoleDetail(v.id)
      })
    } else {
      formState.value = defaultForm
    }
  },
  { immediate: true },
)

const loadRoleDetail = async id => {
  const resp = await getRole(id)
  const { name, remark, menuIdList } = resp
  formState.value = { name, remark, menuIdList }
  checkedMenuIdList.value.splice(0, checkedMenuIdList.value.length)
  checkedMenuIdList.value.push(...menuIdList)
}

const findMenusById = id => {
  if (!id) return null
  const paths = []
  function searchMenu(list, targetId) {
    for (const node of list) {
      if (node.id === targetId) {
        paths.push(node)
        return true // 找到目标，返回 true
      }
      if (node.children) {
        paths.push(node) // 先记录当前节点
        const found = searchMenu(node.children, targetId) // 递归搜索
        if (found) return true // 如果找到目标，直接返回 true
        paths.pop() // 没找到目标，回溯
      }
    }
    return false // 遍历完当前层，未找到目标
  }
  searchMenu(tableData.value, id) // 调用递归函数
  return paths // 返回路径
}

const findMenu = id => {
  if (!id) return null
  const menus = findMenusById(id)
  if (menus && menus.length > 0) {
    return menus.find(it => it.id == id)
  }
  return null
}

const onCheckMenu = e => {
  const { checked, halfChecked } = e
  const uncheckedList = formState.value.menuIdList.filter(item => !checked.includes(item))
  const checkedList = checked.filter(item => !formState.value.menuIdList.includes(item))
  function checkChild(id) {
    const menu = findMenu(id)
    if (menu && menu.children && menu.children.length > 0) {
      menu.children.forEach(it => {
        if (!checked.includes(it.id)) {
          checked.push(it.id)
        }
        checkChild(it.id)
      })
    }
  }
  checkedList.forEach(id => {
    checkChild(id)
  })
  function uncheckChild(id) {
    const menu = findMenu(id)
    if (menu && menu.children && menu.children.length > 0) {
      menu.children.forEach(it => {
        const index = checked.indexOf(it.id)
        if (index > -1) {
          checked.splice(index, 1)
        }
        uncheckChild(it.id)
      })
    }
  }
  uncheckedList.forEach(id => {
    uncheckChild(id)
  })
  formState.value.menuIdList = [...checked, ...halfChecked]
}

const { requestWithLoading } = useFeedback()
const onClickOk = debounce(
  () => {
    rForm.value
      .validate()
      .then(() => {
        requestWithLoading(async () => {
          const { name, remark, menuIdList } = formState.value
          if (isUpdate.value) {
            await updateRole({ name, remark, menuIdList, id: detail.value.id })
          } else {
            await saveRole({ name, remark, menuIdList })
          }
          await loadRoles()
          emit('success')
          isShow.value = false
          onCancel()
        })
      })
      .catch(e => {
        console.error('validate err:', e)
      })
  },
  1000,
  { leading: true, trailing: false },
)

const onCancel = () => {
  emit('update:show', isShow.value)
}

const loadMenus = async () => {
  const resp = await getMenuList()
  menus.value = resp
}

onMounted(() => {
  loadMenus()
})
</script>
<style lang="scss" scoped></style>
