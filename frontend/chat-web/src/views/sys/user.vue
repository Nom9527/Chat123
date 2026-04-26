<template>
  <content-card title="用户管理" use-default-style>
    <a-button type="primary" class="w-fit mb-16" @click="clickAdd">新增</a-button>
    <a-table
      :columns="columns"
      :data-source="list"
      :row-key="record => record.id"
      :pagination="pagination"
      :loading="loading"
      bordered
      @change="handleTableChange"
    >
      <template #bodyCell="{ column, text, record }">
        <template v-if="column.key === 'gender'">
          <span>{{ text == '0' ? '男' : '女' }}</span>
        </template>
        <template v-if="column.key === 'operation'">
          <a-space>
            <a-button type="primary" @click="clickUpdate(record)">修改</a-button>
            <a-popconfirm title="确定删除当前用户？" ok-text="删除" cancel-text="取消" @confirm="clickDelUser(record)">
              <a-button type="default">删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
    </a-table>

    <add-user
      v-if="isShowAdd"
      v-model:show="isShowAdd"
      :item="updateUserItem"
      @success="clickReset"
    ></add-user>
  </content-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import AddUser from './components/AddUser.vue'
import { useFeedback, useTablePage } from '@/composable'
import { getUserPage, delUser } from '@/api'
import { useCacheStore } from '@/store'
import { storeToRefs } from 'pinia'

const cache = useCacheStore()
const { roles } = storeToRefs(cache)
const { loadRoles } = cache

const isShowAdd = ref(false)

const columns = [
  { title: '用户名', dataIndex: 'realName', key: 'realName' },
  { title: '性别', dataIndex: 'gender', key: 'gender' },
  {
    title: '角色',
    dataIndex: 'roleIdList',
    key: 'roleIdList',
    customRender: ({ text, record, index, column }) => {
      const names = []
      text.forEach(it => {
        const r = roles.value.find(item => item.id == it)
        names.push((r || {}).name || '')
      })
      return names.length > 0 ? names.join(';') : '-'
    }
  },
  { title: '登录账号', dataIndex: 'username', key: 'username' },
  { title: '联系电话', dataIndex: 'mobile', key: 'mobile' },
  { title: '所属部门', dataIndex: 'deptName', key: 'deptName' },
  { title: '操作', dataIndex: 'operation', width: '100px', key: 'operation' }
]

const updateUserItem = ref({})
const clickUpdate = item => {
  updateUserItem.value = item
  isShowAdd.value = true
}
const clickAdd = () => {
  updateUserItem.value = {}
  isShowAdd.value = true
}

const { requestWithLoading } = useFeedback()

const { list, loading, pagination, handleTableChange, clickReset, refreshCurPage } = useTablePage({
  initQuery: () => {
    return {
      title: null,
      questionType: null,
      enabled: null
    }
  },
  queryApi: getUserPage
})

const clickDelUser = item => {
  requestWithLoading(async () => {
    await delUser([item.id])
    if (list.value < 2) {
      clickReset()
    } else {
      refreshCurPage()
    }
  })
}

onMounted(() => {
  loadRoles()
})
</script>
<style lang="scss" scoped>
.sub-item {
  background: red;
}
</style>
