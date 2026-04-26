<template>
  <a-modal
    v-model:open="isShow"
    width="50vw"
    :title="isUpdate ? '修改用户' : '新增用户'"
    @ok="onClickOk"
    @cancel="onCancel">
    <a-form ref="rForm" class="w-full box-border p-32" :model="formState" :label-col="{ md: 4 }">
      <a-form-item
        label="登录账号"
        name="username"
        :rules="[{ required: true, message: '请输入登录账号', whitespace: true }]">
        <a-input v-model:value="formState.username" :maxlength="24" />
      </a-form-item>

      <a-form-item
        label="真实姓名"
        name="realName"
        :rules="[{ required: true, message: '请输入真实姓名', whitespace: true }]">
        <a-input v-model:value="formState.realName" :maxlength="24" />
      </a-form-item>

      <a-form-item
        label="密码"
        name="password"
        :rules="[{ required: !isUpdate, pattern: /^.{6,24}$/, message: '请输入6~24位新密码', whitespace: true }]">
        <a-input-password v-model:value="formState.password" />
      </a-form-item>

      <a-form-item
        label="确认密码"
        name="surePassword"
        :rules="[{ required: !isUpdate, validator: surePwdValidator, trigger: 'blur' }]">
        <a-input-password v-model:value="formState.surePassword" />
      </a-form-item>

      <a-form-item label="性别">
        <a-radio-group v-model:value="formState.gender">
          <a-radio value="0">男</a-radio>
          <a-radio value="1">女</a-radio>
        </a-radio-group>
      </a-form-item>

      <a-form-item
        label="联系电话"
        name="mobile"
        :rules="[{ required: true, message: '请输入联系电话', whitespace: true }]">
        <a-input v-model:value="formState.mobile" :maxlength="11" />
      </a-form-item>

      <a-form-item label="部门" name="deptIds" :rules="[{ required: true }]">
        <a-cascader
          v-model:value="formState.deptIds"
          :options="parentDepts"
          :field-names="{ label: 'name', value: 'id', children: 'children' }"
          change-on-select
          placeholder="部门"/>
      </a-form-item>

      <a-form-item label="角色" name="roleIdList">
        <a-select v-model:value="formState.roleIdList" mode="multiple" placeholder="选择角色">
          <a-select-option v-for="role in roles" :key="role.id" :value="role.id">{{ role.name }}</a-select-option>
        </a-select>
      </a-form-item>

      <a-form-item label="是否启用">
        <a-radio-group v-model:value="formState.status">
          <a-radio value="1">启用</a-radio>
          <a-radio value="0">禁用</a-radio>
        </a-radio-group>
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script setup>
import { ref, watch, toRefs, computed, onMounted, nextTick } from 'vue'
import { useFeedback } from '@/composable'
import { saveUser, updateUser, getUser } from '@/api'
import { isNull } from '@/utils'
import { debounce } from 'lodash'
import { useCacheStore } from '@/store'
import { storeToRefs } from 'pinia'

const props = defineProps({
  show: {
    type: Boolean,
    default: false
  },
  item: {
    type: Object,
    default: () => {}
  }
})
const { show, item } = toRefs(props)
const detail = ref(item.value)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const defaultForm = {
  username: '',
  realName: '',
  password: '',
  surePassword: '',
  gender: '0',
  mobile: '',
  deptIds: [],
  roleIdList: [],
  status: '1'
}
const emit = defineEmits(['update:show', 'success'])

const isUpdate = computed(() => !isNull(detail.value))
const rForm = ref()
const formState = ref(defaultForm)
watch(item, v => {
  detail.value = v
  if (!isNull(v) && v.id) {
    nextTick(() => {
      loadUserDetail(v.id)
    })
  } else {
    formState.value = defaultForm
  }
}, { immediate: true })

const surePwdValidator = val =>
  formState.value.password == formState.value.surePassword ? Promise.resolve() : Promise.reject('输入密码不一致')

const cache = useCacheStore()
const { roles, depts } = storeToRefs(cache)
const { loadDepts, loadRoles, findDeptGroup } = cache
const parentDepts = computed(() => depts.value)

const loadUserDetail = async id => {
  const resp = await getUser(id)
  const { username, password, gender, realName, mobile, deptId, roleIdList, status } = resp
  const depts = findDeptGroup(deptId)
  formState.value = {
    username,
    password,
    gender: `${gender}`,
    realName,
    mobile,
    deptIds: depts.map(it => it.id),
    roleIdList,
    status: `${status}`
  }
}

const { requestWithLoading } = useFeedback()
const onClickOk = debounce(
  () => {
    rForm.value
      .validate()
      .then(() => {
        requestWithLoading(async () => {
          const { username, password, gender, mobile, deptIds, realName, roleIdList, status } = formState.value
          const deptId = deptIds[deptIds.length - 1]
          if (isUpdate.value) {
            await updateUser({
              username,
              realName,
              password,
              gender,
              mobile,
              deptId,
              status,
              roleIdList,
              id: detail.value.id
            })
          } else {
            await saveUser({ username, realName, password, gender, mobile, deptId, status, roleIdList })
          }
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
  { leading: true, trailing: false }
)

const onCancel = () => {
  emit('update:show', isShow.value)
}

onMounted(() => {
  loadDepts()
  loadRoles()
})
</script>
<style lang="scss" scoped></style>
