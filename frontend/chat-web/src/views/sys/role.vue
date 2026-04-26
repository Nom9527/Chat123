<template>
  <content-card title="角色管理" use-default-style>
    <a-button type="primary" class="w-fit mb-16" @click="clickAdd">新增</a-button>
    <a-table :columns="columns" :data-source="tableData" bordered>
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'operation'">
          <a-space>
            <a-button type="primary" @click="clickUpdate(record)">修改</a-button>
            <a-popconfirm title="确定删除当前角色？" ok-text="删除" cancel-text="取消" @confirm="clickDelRole(record)">
              <a-button type="default">删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
    </a-table>
    <add-role v-if="isShowAdd" v-model:show="isShowAdd" :item="updateRoleItem" @success="loadData"></add-role>
  </content-card>
</template>
<script setup>
import { ref, onMounted, computed } from 'vue'
import { useFeedback, useTools, useDayjs } from '@/composable'
import AddRole from './components/AddRole.vue'
import { getRoles, delRole } from '@/api'

const isShowAdd = ref(false)

const roles = ref([])
const { formatTableData } = useTools()
const { format } = useDayjs()
const columns = [
  { title: '名称', dataIndex: 'name', key: 'name' },
  { title: '备注', dataIndex: 'remark', key: 'remark' },
  { title: '创建时间', dataIndex: 'createDate', width: '200px', customRender: ({ text }) => format(text) },
  { title: '操作', dataIndex: 'operation', width: '100px', key: 'operation' }
]
const tableData = computed(() => formatTableData(roles.value))

const loadData = async () => {
  const resp = await getRoles()
  roles.value = resp
}

const updateRoleItem = ref({})
const clickUpdate = item => {
  updateRoleItem.value = item
  isShowAdd.value = true
}
const clickAdd = () => {
  updateRoleItem.value = {}
  isShowAdd.value = true
}

const { requestWithLoading } = useFeedback()
const clickDelRole = item => {
  requestWithLoading(async () => {
    await delRole([item.id])
    await loadData()
  })
}

onMounted(() => {
  loadData()
})
</script>
<style lang="scss" scoped></style>
