<template>
  <div class="page h-full">
    <title-bar :title="$t('mine')" class="z-20" show-back></title-bar>
    <div class="w-full row items-center p-16 press" @click="isShowEdit = true">
      <avatar :name="userInfo.nickName" :src="header" size="48"></avatar>
      <view class="flex-1 line-clamp-1 text-black-25 font-bold text-16 px-8">
        {{ userInfo.nickName }}
      </view>
      <van-icon name="arrow" />
    </div>
    <div class="line-hor"></div>
    <div class="w-full flex-1 col p-16">
      <!-- <div class="item" @click="() => $router.push({ path: '/session' })">
        <text class="flex-1">联系客服</text>
        <van-icon name="arrow" />
      </div>
      <div class="line-hor"></div> -->
      <!-- <div class="item" @click="isShowShare = true">
        <text class="flex-1">分享链接</text>
        <van-icon name="arrow" />
      </div> -->
      <!-- <div class="line-hor"></div> -->
      <div class="item" @click="copy(userId)">
        <div class="text-black-25 text-14 flex-1">
          ID：
          <span class="font-gradient">{{ userId }}</span>
        </div>
        <div class="row items-center">
          <text class="text-12 text-primary mr-4">点击复制</text>
          <img class="w-14" src="/images/ic_copy.svg" />
        </div>
      </div>
      <div class="line-hor"></div>
      <div class="item" @click="() => $router.push({ path: '/forgetPwd', query: { phone: mobile } })">
        <text class="flex-1">修改密码</text>
        <van-icon name="arrow" />
      </div>
      <div class="line-hor"></div>
    </div>

    <div class="w-full box-border p-32">
      <div class="common-btn" @click="clickLogout">退出登录</div>
    </div>

    <edit-nickname v-model:show="isShowEdit"></edit-nickname>
    <van-share-sheet
      v-model:show="isShowShare"
      title="立即分享给好友"
      :options="shareOptions"
      @select="onSelectShare"
    ></van-share-sheet>
  </div>
</template>
<script setup>
import TitleBar from '@/components/TitleBar.vue'
import Avatar from '@/components/Avatar.vue'
import EditNickname from './components/EditNickname.vue'
import { ShareSheet as VanShareSheet } from 'vant'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store'
import { storeToRefs } from 'pinia'
import { useFeedback, useThird, useTools } from '@/composable/tools'
import { CHAT_CONFIG_KEY } from '@/composable'
import { getDictByCodeKey } from '@/api'
import { nextTick, onMounted, ref } from 'vue'

const { copy } = useTools()
const { showConfirm, showFail } = useFeedback()
const { openQQ, isShowShare, shareOptions, onSelectShare } = useThird()
const userStore = useUserStore()
const { userInfo, userId, header, mobile } = storeToRefs(userStore)
const router = useRouter()

const isShowEdit = ref(false)
const clickLogout = () => {
  showConfirm({
    message: '确认退出登录',
    success: () => {
      userStore.exit()
      nextTick(() => {
        router.replace({ path: '/login', query: { redirect: '/home' } })
        location.reload()
      })
    },
  })
}

const serviceQQ = ref('')
const loadServiceQQ = () => {
  getDictByCodeKey(CHAT_CONFIG_KEY, 'service_qq').then(res => {
    serviceQQ.value = res.dicValue
  })
}

const clickQQService = () => {
  if (serviceQQ.value) {
    openQQ(serviceQQ.value)
  } else {
    showFail('未配置手机号')
  }
}

onMounted(() => {
  loadServiceQQ()
})
</script>
<style lang="scss" scoped>
.item {
  @apply w-full row items-center text-16 font-bold text-black-25 py-16 press;
}
</style>
