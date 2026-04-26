<template>
  <a-layout-header class="box-border flex header">
    <router-link class="flex items-center justify-center box-border w-[250px]" to="/home">
      <img class="w-24" src="/images/logo.svg" />
      <text class="ml-8 text-white">聊天室</text>
    </router-link>
    <div class="flex-1"></div>
    <div class="w-44 h-full text-white col center" @click="clickToggle">
      <fullscreen-exit-outlined v-if="isFullscreen" />
      <fullscreen-outlined v-else />
    </div>
    <a-dropdown arrow placement="bottomRight">
      <div class="flex items-center">
        <img class="w-24" src="/images/logo.svg" />
        <text class="ml-4 text-white">{{ userInfo.nickname || userInfo.username || '' }}</text>
        <r-icon icon="ri-arrow-down-s-line" class="text-white"></r-icon>
      </div>
      <template #overlay>
        <a-menu>
          <a-menu-item @click="isShowUpdatePwd = true">修改密码</a-menu-item>
          <a-menu-item @click="clickLogout">退出登录</a-menu-item>
        </a-menu>
      </template>
    </a-dropdown>

    <update-pwd v-model:show="isShowUpdatePwd"></update-pwd>
  </a-layout-header>
</template>
<script setup>
import { ref ,createVNode} from 'vue'
import {ExclamationCircleOutlined, FullscreenOutlined, FullscreenExitOutlined } from '@ant-design/icons-vue'
import screenfull from 'screenfull'
import UpdatePwd from '@/components/UpdatePwd.vue'
import { storeToRefs } from 'pinia'
import { Modal } from 'ant-design-vue'
import { useUserStore, useAsyncRouter } from '@/store'
import { useRouter } from 'vue-router'
import { resetRouter } from '@/router'

const isShowUpdatePwd = ref(false)
const router = useRouter()

const isFullscreen = ref(screenfull.isFullscreen)
const clickToggle = async () => {
  if (screenfull.isEnabled) {
    await screenfull.toggle()
  }
  isFullscreen.value = screenfull.isFullscreen
}

const asyncRouter = useAsyncRouter()

const user = useUserStore()
const { userInfo } = storeToRefs(user)
const { exit } = user

const clickLogout = () => {
  Modal.confirm({
    title: '提示',
    icon: createVNode(ExclamationCircleOutlined),
    maskClosable: true,
    okText: '确定',
    content: '确定退出当前账号？',
    async onOk() {
      asyncRouter.$reset()
      resetRouter()
      await exit()
      router.replace({ path: '/login', query: { redirect: '/' } })
    },
    onCancel() {}
  })
}
</script>
<style lang="scss" scoped>
.header {
  @apply h-48;
  padding-left: 0px !important;
}

.menu {
  line-height: 48px !important;
}
</style>
