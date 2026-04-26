<template>
  <a-layout-sider
    v-if="leftMenus.length > 0"
    v-model:collapsed="collapsed"
    collapsible
    class="text-start"
    theme="light">
    <a-menu
      v-model:selectedKeys="selectedKeys"
      :open-keys="openKeys"
      :items="leftMenus"
      mode="inline"
      @click="clickMenu"></a-menu>
    <template #trigger>
      <div class="w-full border-t text-start">
        <menu-unfold-outlined v-if="collapsed" class="trigger" />
        <menu-fold-outlined v-else class="trigger" />
      </div>
    </template>
  </a-layout-sider>
</template>
<script setup>
import { ref, watch } from 'vue'
import { useAsyncRouter } from '@/store'
import { storeToRefs } from 'pinia'
import storage from 'store'
import { useRoute, useRouter } from 'vue-router'
import { MenuUnfoldOutlined, MenuFoldOutlined } from '@ant-design/icons-vue'

const KEY_OPEN_KEYS = 'KeyOpenKeys'
const KEY_SELECT_KEYS = 'KeySelectKeys'

const emit = defineEmits(['update:width'])

const router = useRouter()
const route = useRoute()
const asyncRouter = useAsyncRouter()
const { leftMenus, contentTabs, routes } = storeToRefs(asyncRouter)

const selectedKeys = ref(storage.get(KEY_SELECT_KEYS, []))
const openKeys = ref(storage.get(KEY_OPEN_KEYS, []))
const collapsed = ref(false)
watch(collapsed, v => {
  emit('update:width', v ? 80 : 200)
})

const clickMenu = menu => {
  const route = routes.value.find(it => it.meta.menuId === menu.key)
  if (route) {
    router.replace({ name: route.name })
  }
}

watch(
  route,
  v => {
    if (v.meta && v.meta.isTable) return
    let tab = contentTabs.value.find(it => it.name == v.name)
    if (!tab) {
      tab = {
        ...v,
        name: v.name,
        params: { ...v.params },
        query: { ...v.query }
      }
      contentTabs.value.push(tab)
    }
    asyncRouter.updateActiveName(tab.name)
    selectedKeys.value = [v.meta.menuId]
    openKeys.value = [tab.meta.parentId]
    storage.set(KEY_SELECT_KEYS, selectedKeys.value)
    storage.set(KEY_OPEN_KEYS, openKeys.value)
  },
  { immediate: true }
)
</script>
<style lang="scss" scoped>
.trigger {
  font-size: 18px;
  line-height: 64px;
  padding: 0 24px;
  cursor: pointer;
  transition: color 0.3s;
  &:hover {
    color: #1890ff;
  }
}

.custom {
  :global(.ant-layout-sider-children) {
    overflow: scroll;
  }
}

</style>
