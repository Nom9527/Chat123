<template>
  <div class="w-full col">
    <a-page-header :title="title">
      <template #breadcrumb>
        <a-breadcrumb :routes="routeBreadcrumb">
          <template #itemRender="{ route }">
            <span v-if="routeBreadcrumb.indexOf(route) === routeBreadcrumb.length - 1">
              {{ route.breadcrumbName }}
            </span>
            <router-link v-else :to="route.path">
              {{ route.breadcrumbName }}
            </router-link>
          </template>
        </a-breadcrumb>
      </template>
      <template #extra><slot name="header-extra"></slot></template>
      <template #footer><slot name="header-footer"></slot></template>
      <slot name="header-content"></slot>
    </a-page-header>
    <div class="w-full box-border p-16 min-h-[480px]">
      <div class="w-full box-border flex flex-col relative" :class="useDefaultStyle ? 'p-16 bg-white' : ''">
        <slot></slot>
      </div>
    </div>
  </div>
</template>
<script setup>
import { watch, computed } from 'vue'
import { useRoute } from 'vue-router'
import { useAsyncRouter } from '@/store'
import { storeToRefs } from 'pinia'
import storage from 'store'
import { CACHE_BREADCRUMB_LIST } from '@/store/types'

defineProps({
  title: {
    type: String,
    default: ''
  },
  useDefaultStyle: {
    type: Boolean,
    default: false
  }
})

const vRoute = useRoute()
const asyncRouter = useAsyncRouter()
const { breadcrumbList } = storeToRefs(asyncRouter)
const { findMenus } = asyncRouter
const routeBreadcrumb = computed(() => {
  const arr = breadcrumbList.value.map(item => ({ path: item.path, breadcrumbName: item.name }))
  if (arr.length > 1) {
    if (!arr[0].path || arr[0].path.length === 0) {
      arr[0].path = arr[1].path + '/'
    }
  }
  return arr
})
watch(
  vRoute,
  v => {
    if (v.meta && v.meta.isLocal) {
      const index = breadcrumbList.value.findIndex(item => item.path == v.path)
      if (index === -1) {
        breadcrumbList.value.push({
          path: v.path,
          name: v.meta.title || v.name
        })
      } else {
        breadcrumbList.value.splice(index + 1, breadcrumbList.value.length)
      }
    } else {
      const menus = findMenus(v.meta.menuId)
      breadcrumbList.value.splice(0, breadcrumbList.value.length)
      breadcrumbList.value.push(...menus)
    }
    storage.set(CACHE_BREADCRUMB_LIST, breadcrumbList.value)
  },
  { immediate: true }
)
</script>
<style lang="scss" scoped></style>
