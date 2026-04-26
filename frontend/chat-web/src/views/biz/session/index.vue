<template>
  <content-card title="聊天信息" use-default-style>
    <a-form layout="inline" class="w-full">
      <a-form-item label="用户昵称" name="nickName">
        <a-input v-model:value="queryForm.nickName" :maxlength="48" />
      </a-form-item>
      <a-form-item label="内容" name="content">
        <a-input v-model:value="queryForm.content" :maxlength="88" />
      </a-form-item>
      <a-form-item>
        <a-space>
          <a-button type="primary" @click="clickQuery">查询</a-button>
          <a-button @click="clickReset">重置</a-button>
          <a-button v-permission="`biz:session:clearAll`" @click="clickClearAll">一键清空</a-button>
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
            <a-popconfirm
              v-if="record.fromUserId != -1"
              :title="`确定${record.blackList ? '解封' : '封禁'}当前用户？`"
              :ok-text="`${record.blackList ? '解封' : '封禁'}`"
              cancel-text="取消"
              @confirm="clickDisableUser(record)"
            >
              <a-button v-permission="`biz:session:stop`" type="default" :danger="!record.blackList">
                {{ record.blackList ? '解封' : '封禁' }}
              </a-button>
            </a-popconfirm>
            <a-button v-if="record.fromUserId != -1 && !record.blackList" type="default" @click="clickReply(record)">
              回复
            </a-button>
            <a-popconfirm
              :title="`确定删除当前消息？`"
              :ok-text="`删除`"
              cancel-text="取消"
              @confirm="clickDelMsg(record)"
            >
              <a-button v-permission="`biz:session:delete`" type="default" danger>删除</a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </template>
    </a-table>
    <reply-message v-if="isShowReply" v-model:show="isShowReply" :item="replyItem" @success="refreshCurPage" />
  </content-card>
</template>
<script setup>
import { ref } from 'vue'
import { getRoomRecord, delRoomChat, handleUser, delRoomAll } from '@/api'
import { useTablePage, useFeedback, useDayjs } from '@/composable'
import ReplyMessage from './components/ReplyMessage.vue'

const { format } = useDayjs()

const columns = [
  { title: 'id', dataIndex: 'id', width: 80, key: 'id' },
  { title: '发送人Id', dataIndex: 'fromUserId', width: 120, key: 'fromUserId' },
  { title: '发送人昵称', dataIndex: 'fromNickname', width: 120, key: 'fromNickname' },
  { title: '内容', dataIndex: 'content', width: 120, key: 'content' },
  { title: '回复内容', dataIndex: 'recoverContent', width: 120, key: 'recoverContent' },
  { title: '发送时间', dataIndex: 'createTime', width: 100, customRender: ({ text }) => format(text) },
  { title: '操作', width: '100px', dataIndex: 'operation', key: 'operation' },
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
      nickName: null,
      content: null,
    }
  },
  queryApi: getRoomRecord,
})

const { requestWithLoading, showConfirm } = useFeedback()

const isShowReply = ref(false)
const replyItem = ref({})
const clickReply = item => {
  replyItem.value = item
  isShowReply.value = true
}

const clickDelMsg = item => {
  requestWithLoading(async () => {
    await delRoomChat([item.id])
    refreshCurPage()
  })
}

const clickDisableUser = item => {
  requestWithLoading(async () => {
    await handleUser(item.fromUserId)
    refreshCurPage()
  })
}

const clickClearAll = () => {
  showConfirm({
    message: '确定要一键删除所有消息',
    success: () => {
      requestWithLoading(async () => {
        await delRoomAll()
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
