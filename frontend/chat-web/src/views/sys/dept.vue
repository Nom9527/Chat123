<template>
  <content-card title="部门管理" use-default-style>
    <a-space>
      <a-button type="primary" class="w-fit mb-16" @click="clickAdd">新增</a-button>
    </a-space>
    <a-table :columns="columns" :data-source="tableData" bordered>
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'operation'">
          <a-space>
            <a-button type="primary" @click="clickUpdate(record)">修改</a-button>
            <a-popconfirm title="确定删除当前部门？" ok-text="删除" cancel-text="取消" @confirm="clickDelArea(record)">
              <a-button type="default">删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
    </a-table>
    <add-dept v-if="isShowAdd" v-model:show="isShowAdd" :item="updateDeptItem" @success="loadDepts"></add-dept>
  </content-card>
</template>
<script setup>
import { computed, ref, onMounted } from 'vue'
import { useTools, useFeedback } from '@/composable'
import AddDept from './components/AddDept.vue'
import { delDept } from '@/api'
import { useCacheStore } from '@/store'
import { storeToRefs } from 'pinia'

const isShowAdd = ref(false)
const cache = useCacheStore()
const { depts } = storeToRefs(cache)
const { loadDepts, findDeptGroup } = cache

const columns = [
  { title: '名称', dataIndex: 'name', key: 'name' },
  {
    title: '上级单位',
    dataIndex: 'id',
    customRender: ({ text }) =>
      findDeptGroup(text)
        .filter(dept => dept.id !== text)
        .map(it => it.name)
        .join('/')
  },
  { title: '排序', dataIndex: 'sort', width: '80px', key: 'sort' },
  { title: '操作', dataIndex: 'operation', width: '100px', key: 'operation' }
]

const { formatTableData } = useTools()
const tableData = computed(() => formatTableData(depts.value))

const updateDeptItem = ref({})
const clickUpdate = item => {
  updateDeptItem.value = item
  isShowAdd.value = true
}
const clickAdd = () => {
  updateDeptItem.value = {}
  isShowAdd.value = true
}

const { requestWithLoading } = useFeedback()
const clickDelArea = item => {
  requestWithLoading(async () => {
    await delDept(item.id)
    await loadDepts()
  })
}

onMounted(() => {
  loadDepts()
})
</script>
<style lang="scss" scoped></style>
