<template>
  <content-card title="客服聊天记录" use-default-style>
    <a-form layout="inline" class="w-full">
      <a-form-item label="发送人昵称" name="fromNickname">
        <a-input v-model:value="queryForm.fromNickname" :maxlength="48" />
      </a-form-item>
      <a-form-item>
        <a-space>
          <a-button type="primary" @click="clickQuery">查询</a-button>
          <a-button @click="clickReset">重置</a-button>
          <a-button v-permission="`biz:service:clearAll`" @click="clickClearAll">一键清空</a-button>
        </a-space>
      </a-form-item>
    </a-form>
    <a-table
      :columns="columns"
      :data-source="list"
      :row-key="record => record.id"
      :pagination="pagination"
      :loading="loading"
      bordered
      tableLayout="fixed"
      @change="handleTableChange"
    >
      <template #bodyCell="{ column, text, record }">
        <template v-if="column.key === 'content'">
          <a-image v-if="record.contentType == 2" :width="80" :src="text" placeholder alt="cover"></a-image>
          <text v-else>{{ text }}</text>
        </template>
        <template v-if="column.key === 'operation'">
          <a-space direction="vertical">
            <a-button v-if="record.fromUserId != -1 && !record.blackList" type="default" @click="clickReply(record)">
              回复
            </a-button>
          </a-space>
        </template>
      </template>
    </a-table>
  </content-card>
</template>
<script setup>
import { getServiceChats, delServiceAllChats } from '@/api'
import { useTablePage, useDayjs, useFeedback } from '@/composable'

const { format } = useDayjs()
const { requestWithLoading, showConfirm } = useFeedback()

const columns = [
  { title: 'id', dataIndex: 'id', width: 80, key: 'id' },
  { title: '发送人Id', dataIndex: 'fromUserId', width: 120, key: 'fromUserId' },
  { title: '发送人昵称', dataIndex: 'fromNickname', width: 120, key: 'fromNickname' },
  { title: '内容', dataIndex: 'content', width: 120, key: 'content' },
  { title: '回复内容', dataIndex: 'recoverContent', width: 120, key: 'recoverContent' },
  { title: '接收人Id', dataIndex: 'toUserId', width: 120, key: 'toUserId' },
  { title: '接收人昵称', dataIndex: 'toNickname', width: 120, key: 'toNickname' },
  { title: '发送时间', dataIndex: 'createTime', width: 100, customRender: ({ text }) => format(text) },
  // { title: '操作', width: '100px', dataIndex: 'operation', key: 'operation' },
]

const {
  list,
  loading,
  pagination,
  handleTableChange,
  queryForm,
  clickReset,
  clickQuery,
  refreshCurPage,
} = useTablePage({
  initQuery: () => {
    return {
      fromNickname: null,
    }
  },
  queryApi: getServiceChats,
})

const clickClearAll = () => {
  showConfirm({
    message: '确定要一键删除所有消息',
    success: () => {
      requestWithLoading(async () => {
        await delServiceAllChats()
        refreshCurPage()
      })
    },
  })
}
</script>
<style lang="scss" scoped>
.ant-form-item {
  margin-bottom: 8px;
}
</style>
