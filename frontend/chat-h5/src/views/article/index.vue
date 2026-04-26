<!-- eslint-disable vue/no-v-html -->
<template>
  <div class="page">
    <title-bar :title="detail.title || ''" show-back></title-bar>
    <div class="w-full col box-border p-20 text-24 text-g-63" v-html="detail.content || ''"></div>
  </div>
</template>
<script setup name="Article">
import TitleBar from '@/components/TitleBar.vue'
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useFeedback } from '@/composable/tools'

const { requestWithLoading } = useFeedback()
const route = useRoute()
const router = useRouter()
const articleId = ref('')
articleId.value = (route.params || {}).id

const detail = ref({})

onMounted(() => {
  requestWithLoading(
    async () => {
      // const resp = await getNoticeDetail(articleId.value)
      const resp = {}
      detail.value = resp || {}
      if (!detail.value.id) {
        router.replace({ path: '/404' })
      }
    },
    {
      fail: () => {
        router.replace({ path: '/404' })
      }
    }
  )
})
</script>
<style lang="scss" scoped></style>
