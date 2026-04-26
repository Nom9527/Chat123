<template>
  <a-sub-menu v-if="menu.children && menu.children.length > 0">
    <template #title>
      <span>
        <user-outlined />
        {{ menu.name }}
      </span>
    </template>
    <side-menu v-for="ch in menu.children" :key="ch.id" :menu="ch"></side-menu>
  </a-sub-menu>
  <a-menu-item v-else :key="menu.id" @click.capture="handleLink(menu.id)">
    <span>{{ menu.name }}</span>
  </a-menu-item>
</template>
<script setup>
import { storeToRefs } from 'pinia'
import SideMenu from './SideMenu.vue'
import { UserOutlined } from '@ant-design/icons-vue'
import { useAsyncRouter } from '@/store'
import { useRouter } from 'vue-router'
defineProps({
  menu: {
    type: Object,
    default: () => {}
  }
})
const { routes } = storeToRefs(useAsyncRouter())
const router = useRouter()
const handleLink = menuId => {
  const route = routes.value.find(it => it.meta.menuId === menuId)
  if (route) {
    router.push({ name: route.name })
  }
}
</script>
<style lang="scss" scoped></style>
