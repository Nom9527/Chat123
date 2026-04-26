<template>
  <div></div>
</template>
<script setup name="RefreshPage">
import usePageNav from '@/composable/page'

const { params, replaceAddParams } = usePageNav()

const { redirectPath, redirectName } = params.value
replaceAddParams({ name: redirectName, path: redirectPath, params: { ...params.value } })
</script>
<style lang="scss" scoped></style>
