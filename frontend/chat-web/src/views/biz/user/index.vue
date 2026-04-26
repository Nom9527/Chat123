<template>
  <content-card title="用户管理" use-default-style>
    <a-form layout="inline" class="w-full">
      <a-form-item label="ID" name="id">
        <a-input v-model:value="queryForm.id" :maxlength="48" />
      </a-form-item>
      <a-form-item label="手机号" name="phone">
        <a-input v-model:value="queryForm.phone" :maxlength="11" />
      </a-form-item>
      <a-form-item label="邀请码" name="userNo">
        <a-input v-model:value="queryForm.userNo" :maxlength="24" />
      </a-form-item>
      <a-form-item>
        <a-space>
          <a-button type="primary" @click="clickQuery">查询</a-button>
          <a-button @click="clickReset">重置</a-button>
        </a-space>
      </a-form-item>
    </a-form>
    <a-table
      ref="tableRef"
      :columns="columns"
      :data-source="list"
      :row-key="record => record.id"
      :pagination="pagination"
      :loading="loading"
      bordered
      :scroll="scrollConfig"
      @change="handleTableChange"
    >
      <template #bodyCell="{ column, text, record }">
        <template v-if="column.key === 'photo'">
          <a-image v-for="(img, i) in text" :key="i" :width="80" :src="img.objectUrl" placeholder alt="cover"></a-image>
        </template>
        <template v-if="column.key === 'userNo'">
          <a-space>
            <a-popconfirm
              :title="`确定修改邀请码？`"
              :ok-text="`修改`"
              cancel-text="取消"
              :disabled="!aRouter.btnPermission('biz:user:update')"
              @confirm="clickUpdateInvite(record)"
            >
              <a-button type="link" :disabled="!aRouter.btnPermission('biz:user:update')">
                <a href="#">{{ text }}</a>
                <EditOutlined color="blue" />
              </a-button>
            </a-popconfirm>
          </a-space>
        </template>
        <template v-if="column.key === 'enabled'">
          <a-space>
            <a-popconfirm
              :title="`确定${+text === 1 ? '封禁' : '解封'}当前用户？`"
              :ok-text="`${+text === 1 ? '封禁' : '解封'}`"
              cancel-text="取消"
              :disabled="!aRouter.btnPermission('biz:user:enable')"
              @confirm="clickEnable(record)"
            >
              <a-button type="default" :disabled="!aRouter.btnPermission('biz:user:enable')" :danger="+text !== 1">
                {{ +text === 1 ? '封禁' : '解封' }}
              </a-button>
            </a-popconfirm>
          </a-space>
        </template>
        <template v-if="column.key === 'operation'">
          <div class="w-full row flex-wrap">
            <a-popconfirm
              :title="record.isCrAdmin ? `确认取消管理员` : `确认设为管理员`"
              ok-text="修改"
              cancel-text="取消"
              :disabled="!aRouter.btnPermission('biz:user:manage')"
              @confirm="clickAdmin({ id: record.id, manage: !record.isCrAdmin })"
            >
              <a-button type="link" :disabled="!aRouter.btnPermission('biz:user:manage')">
                {{ record.isCrAdmin ? `取消管理员` : `设为管理员` }}
              </a-button>
            </a-popconfirm>
          </div>
        </template>
      </template>
    </a-table>

    <update-invite
      v-if="isShowInvite"
      v-model:show="isShowInvite"
      :item="inviteItem"
      @success="refreshCurPage"
    ></update-invite>
  </content-card>
</template>
<script setup>
import { ref } from 'vue'
import UpdateInvite from './components/UpdateInvite.vue'
import { EditOutlined } from '@ant-design/icons-vue'
import { getUsers, setManger, handleUser } from '@/api'
import { useTablePage, useFeedback, useDayjs } from '@/composable'
import { useElementSize } from '@vueuse/core'
import { useAsyncRouter } from '@/store'

const aRouter = useAsyncRouter()
const { format } = useDayjs()

const columns = [
  { title: 'id', dataIndex: 'id', width: 80, key: 'id' },
  { title: '用户名', dataIndex: 'userName', width: 120, key: 'userName' },
  { title: '昵称', dataIndex: 'nickName', width: 120, key: 'nickName' },
  { title: '手机号', dataIndex: 'phone', width: 120, key: 'phone' },
  { title: '邀请码', dataIndex: 'userNo', width: 120, key: 'userNo' },
  { title: '邀请人邀请码', dataIndex: 'fUserNo', width: 120, key: 'fUserNo' },
  { title: '邀请人用户名', dataIndex: 'fUserName', width: 120, key: 'fUserName' },
  { title: '启用状态', dataIndex: 'enabled', width: 120, key: 'enabled' },
  { title: '创建时间', dataIndex: 'createTime', width: 120, customRender: ({ text }) => format(text) },
  { title: '操作', width: '100px', dataIndex: 'operation', width: 120, key: 'operation', fixed: 'right' },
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
      id: null,
      phone: null,
      userNo: null,
    }
  },
  queryApi: getUsers,
})

const tableRef = ref()
const { height: wrapperElHeight } = useElementSize(tableRef)

const scrollConfig = computed(() => {
  return {
    y: wrapperElHeight.value - 72,
    x: toValue(720),
  }
})

const { requestWithLoading } = useFeedback()
const clickAdmin = params => {
  requestWithLoading(async () => {
    await setManger(params)
    refreshCurPage()
  })
}

const clickEnable = item => {
  requestWithLoading(async () => {
    await handleUser(item.id)
    refreshCurPage()
  })
}

const isShowInvite = ref(false)
const inviteItem = ref({})
const clickUpdateInvite = item => {
  inviteItem.value = item
  isShowInvite.value = true
}
</script>
<style lang="scss" scoped>
.ant-form-item {
  margin-bottom: 8px;
}
</style>
