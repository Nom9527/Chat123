<template>
  <div class="page">
    <title-bar :title="$t('user.pwd.update')" show-back />
    <div class="w-full col box-border p-16">
      <div class="mt-20 w-full">
        <update-login-pwd></update-login-pwd>
      </div>
    </div>
  </div>
</template>
<script setup name="UpdatePwd">
import TitleBar from '@/components/TitleBar.vue'
import UpdateLoginPwd from './components/UpdateLoginPwd.vue'
</script>
<style lang="scss" scoped></style>
