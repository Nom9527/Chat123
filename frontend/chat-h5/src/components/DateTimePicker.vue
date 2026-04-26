<template>
  <van-popup v-model:show="isShow" safe-area-inset-bottom close-on-click-overlay position="bottom" @closed="onClosed">
    <van-picker-group :title="title" :tabs="tabs" @confirm="onConfirm" @cancel="onCancel">
      <van-date-picker v-model="currentDate" :min-date="minDate" :max-date="maxDate" />
      <van-time-picker v-if="showTime" v-model="currentTime" />
    </van-picker-group>
  </van-popup>
</template>
<script setup>
import dayjs from 'dayjs'
import {
  PickerGroup as VanPickerGroup,
  DatePicker as VanDatePicker,
  TimePicker as VanTimePicker,
  Popup as VanPopup
} from 'vant'
import { computed, ref, toRefs, watch } from 'vue'
import i18n from '@/locales'
const { t } = i18n.global

const props = defineProps({
  title: {
    type: String,
    default: '選擇時間'
  },
  show: {
    type: Boolean,
    default: false
  },
  showTime: {
    type: Boolean,
    default: false
  },
  date: {
    type: Date,
    default: new Date()
  }
})
const { show, showTime } = toRefs(props)
const isShow = ref(show.value)
watch(show, v => {
  isShow.value = v
})

const emit = defineEmits(['update:show', 'update:date'])

const tabs = computed(() => (showTime.value ? [t('select.date'), t('select.time')] : [t('select.date')]))
const day = dayjs()
const currentDate = ref([`${day.year()}`, `${day.month() + 1}`, `${day.date()}`])
const currentTime = ref([`${day.hour()}`, `${day.minute()}`])
const maxDate = ref(new Date())
const minDate = ref(new Date(day.year() - 1, day.month(), day.date()))
const onConfirm = () => {
  isShow.value = false
  emit(
    'update:date',
    new Date(
      currentDate.value[0],
      currentDate.value[1] - 1,
      currentDate.value[2],
      currentTime.value[0],
      currentTime.value[1]
    )
  )
}

const onCancel = () => {
  isShow.value = false
}

const onClosed = () => {
  emit('update:show', isShow.value)
}
</script>
<style lang="scss" scoped></style>
