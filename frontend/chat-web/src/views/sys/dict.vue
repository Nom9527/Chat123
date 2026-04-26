<template>
  <content-card title="字典管理" use-default-style>
    <a-form layout="inline" class="w-full">
      <a-form-item label="值" name="dicKey">
        <a-input v-model:value="queryForm.dicKey" placeholder="值" />
      </a-form-item>
      <a-form-item label="编码" name="dicCode">
        <a-input v-model:value="queryForm.dicCode" placeholder="编码" />
      </a-form-item>
      <a-form-item label="字典Key" name="key">
        <a-input v-model:value="queryForm.dicKey" placeholder="key" />
      </a-form-item>
      <a-form-item label="启用状态：" name="enabled">
        <a-select v-model:value="queryForm.enabled" style="width: 160px">
          <a-select-option :value="1">启用</a-select-option>
          <a-select-option :value="0">停用</a-select-option>
        </a-select>
      </a-form-item>
      <a-form-item>
        <a-space>
          <a-button type="primary" @click="clickQuery">查询</a-button>
          <a-button @click="clickReset">重置</a-button>
        </a-space>
      </a-form-item>
    </a-form>
    <a-button type="primary" class="w-fit my-16" @click="clickAdd">新增</a-button>
    <a-table
      :columns="columns"
      :data-source="list"
      :row-key="record => record.id"
      :pagination="pagination"
      :loading="loading"
      bordered
      tableLayout="fixed"
      @change="handleTableChange">
      <template #bodyCell="{ column, text, record }">
        <template v-if="column.key === 'enabled'">
          <a-space>
            <a-popconfirm
              :title="`确定${+text === 1 ? '停用' : '启用'}当前字典？`"
              :ok-text="`${+text === 1 ? '停用' : '启用'}`"
              cancel-text="取消"
              @confirm="clickEnable(record)">
              <a-button type="link">{{ +text === 1 ? '启用' : '停用' }}</a-button>
            </a-popconfirm>
          </a-space>
        </template>
        <template v-if="column.key === 'operation'">
          <a-space direction="vertical">
            <a-button type="primary" @click="clickUpdate(record)">修改</a-button>
            <a-popconfirm title="确定删除当前配置？" ok-text="删除" cancel-text="取消" @confirm="clickDel(record)">
              <a-button type="default">删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
    </a-table>

    <add-dict
      v-if="isShowAdd"
      v-model:show="isShowAdd"
      :item="updateItem"
      @success="refreshCurPage"></add-dict>
  </content-card>
</template>
<script setup>
import { ref } from 'vue'
import { getDicts, delDict ,enableDict} from '@/api'
import AddDict from './components/AddDict.vue'
import { useTablePage, useFeedback } from '@/composable'

const columns = [
  { title: 'id', dataIndex: 'id', width: 80, key: 'id' },
  { title: '编码', dataIndex: 'dicCode', width: 120, key: 'dicCode' },
  { title: '上级编码', dataIndex: 'parentCode',  width: 100, key: 'parentCode' },
  { title: 'key', dataIndex: 'dicKey', width: 120, key: 'dicKey' },
  { title: '值', dataIndex: 'dicValue', key: 'dicValue' },
  { title: '字典描述', dataIndex: 'description', key: 'description' },
  { title: '启用状态', dataIndex: 'enabled', width: 90, key: 'enabled' },
  { title: '操作', width: '100px', dataIndex: 'operation', key: 'operation' }
]

const {
  list,
  loading,
  pagination,
  handleTableChange,
  queryForm,
  clickReset,
  clickQuery,
  refreshCurPage
} = useTablePage({
  initQuery: () => {
    return {
      dicKey: null,
      dicCode: null,
      dicValue: null,
      enabled: null
    }
  },
  queryApi: getDicts
})

const { requestWithLoading } = useFeedback()
const clickDel = item => {
  requestWithLoading(async () => {
    await delDict(item.id)
    if (list.value < 2) {
      clickReset()
    } else {
      refreshCurPage()
    }
  })
}

const clickEnable = item => {
  requestWithLoading(async () => {
    await enableDict(item.id)
    refreshCurPage()
  })
}

const isShowAdd = ref(false)
const updateItem = ref({})
const clickUpdate = item => {
  updateItem.value = item
  isShowAdd.value = true
}
const clickAdd = () => {
  updateItem.value = {}
  isShowAdd.value = true
}
</script>
<style lang="scss" scoped>
.ant-form-item {
  margin-bottom: 8px;
}
</style>
