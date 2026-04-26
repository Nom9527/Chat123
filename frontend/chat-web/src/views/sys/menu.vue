<template>
  <content-card title="菜单管理" use-default-style>
    <a-button type="primary" class="w-fit mb-16" @click="clickAdd">新增</a-button>
    <a-table :columns="columns" :data-source="tableData" bordered>
      <template #bodyCell="{ column, text, record }">
        <template v-if="column.key === 'operation'">
          <a-space>
            <a-button type="primary" @click="clickUpdate(record)">修改</a-button>
            <a-popconfirm title="确定删除当前菜单？" ok-text="删除" cancel-text="取消" @confirm="clickDelRole(record)">
              <a-button type="default">删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
        <template v-else-if="column.key === 'icon'">
          <r-icon :icon="text"></r-icon>
        </template>
        <template v-else-if="column.key === 'menuType'">
          <a-button v-if="text === 0" type="dashed">菜单</a-button>
          <a-button v-else>按钮</a-button>
        </template>
      </template>
    </a-table>
    <add-menu v-model:show="isShowAdd" :item="updateMenuItem" @success="loadMenus"></add-menu>
  </content-card>
</template>
<script setup>
import { computed, ref, onMounted } from 'vue'
import AddMenu from './components/AddMenu.vue'
import RIcon from '@/components/RIcon.vue'
import { useFeedback, useTools } from '@/composable'
import { getMenuList, delMenu } from '@/api'

const isShowAdd = ref(false)

const columns = [
  { title: '名称', dataIndex: 'name', width: '200px', key: 'name' },
  { title: '图标', dataIndex: 'icon', key: 'icon', width: '100px' },
  { title: '类型', dataIndex: 'menuType', key: 'menuType', width: '100px' },
  { title: '排序', dataIndex: 'sort', width: '80px', key: 'sort' },
  { title: '路由', dataIndex: 'url', width: '100px', key: 'url' },
  { title: '授权标识', dataIndex: 'permissions', key: 'permissions' },
  { title: '操作', dataIndex: 'operation', width: '100px', key: 'operation' }
]

const menus = ref([])
const { formatTableData } = useTools()
const tableData = computed(() => formatTableData(menus.value))

const loadMenus = async () => {
  const resp = await getMenuList()
  menus.value = resp
}

const updateMenuItem = ref({})
const clickUpdate = item => {
  updateMenuItem.value = item
  isShowAdd.value = true
}
const clickAdd = () => {
  updateMenuItem.value = {}
  isShowAdd.value = true
}
const { requestWithLoading } = useFeedback()
const clickDelRole = item => {
  requestWithLoading(async () => {
    await delMenu(item.id)
    await loadMenus()
  })
}

onMounted(() => {
  loadMenus()
})
</script>
<style lang="scss" scoped></style>
