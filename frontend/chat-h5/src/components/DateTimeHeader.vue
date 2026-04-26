<template>
  <div class="w-full col">
    <van-form class="w-full form-root row items-center" @submit="submitSearch">
      <van-field
        v-model="startText"
        class="flex-1 text-24 text-g-63 bg-g-F1 rounded-10 px-8"
        readonly
        placeholder="2023-06-24"
        @click="clickStartText"/>
      <div class="mx-4 w-12 h-1 bg-black"></div>
      <van-field
        v-model="endText"
        class="flex-1 text-24 text-g-63 bg-g-F1 rounded-10 px-8"
        readonly
        center=""
        placeholder="2023-06-24"
        @click="clickEndText"/>
      <van-button
        native-type="submit"
        class="btn-size ml-20 px-40 h-fit py-16 text-g-63 text-32 bg-border-yellow">
        {{ $t('query') }}
      </van-button>
    </van-form>

    <div v-if="!hiddenTimes" class="mt-20 w-full row space-x-20">
      <div
        v-for="(item, index) in times"
        :key="index"
        class="flex-auto btn-size py-10"
        :class="item.symbol === selectedTime.symbol ? 'bg-border-yellow' : 'bg-border-blue'"
        @click="selectedTime = item">
        {{ item.name }}
      </div>
    </div>

    <date-time-picker
      v-model:show="isShowStartDatePicker"
      v-model:date="startDate"
      :show-time="showTime"></date-time-picker>
    <date-time-picker
      v-model:show="isShowEndDatePicker"
      v-model:date="endDate"
      :show-time="showTime"></date-time-picker>
  </div>
</template>
<script setup>
import DateTimePicker from '@/components/DateTimePicker.vue'
import { Form as VanForm, Field as VanField, Button as VanButton } from 'vant'
import { ref, toRefs, onMounted, computed, watch } from 'vue'
import { useTimeOption } from '@/composable/models'
import dayjs from 'dayjs'
import { nextTick } from 'vue'
import { showFailToast } from 'vant'
import i18n from '@/locales'
const { t } = i18n.global

const props = defineProps({
  hiddenTimes: {
    type: Boolean,
    default: false
  },
  immediate: {
    type: Boolean,
    default: false
  },
  showTime: {
    type: Boolean,
    default: false
  }
})

const { immediate, showTime } = toRefs(props)
const emit = defineEmits(['onSearch'])

const pattern = 'YYYY-MM-DD HH:mm'
const patternYYD = 'YYYY-MM-DD'
const startDate = ref(new Date())
const startText = computed(() => dayjs(startDate.value).format(showTime.value ? pattern : patternYYD))
const endDate = ref(new Date())
const endText = computed(() => dayjs(endDate.value).format(showTime.value ? pattern : patternYYD))

const { noneOption, todayOption, yesterdayOption, weekOption, monthOption } = useTimeOption()
const times = [todayOption, yesterdayOption, weekOption, monthOption]
const selectedTime = ref(times[0])
watch(
  selectedTime,
  v => {
    startDate.value = v.start
    endDate.value = v.end
  },
  { immediate: true }
)

const isShowStartDatePicker = ref(false)
const isShowEndDatePicker = ref(false)

const clickStartText = () => {
  isShowStartDatePicker.value = true
  selectedTime.value = noneOption
}

const clickEndText = () => {
  isShowEndDatePicker.value = true
  selectedTime.value = noneOption
}

const enableDate = () => {
  const enable = dayjs(endDate.value).isAfter(dayjs(startDate.value))
  if (!enable) {
    showFailToast({
      message: t('time.invalid'),
      className: 'custom-toast'
    })
    return false
  }
  return true
}

const submitSearch = () => {
  if (!enableDate()) return
  emit('onSearch', { start: startDate.value, end: endDate.value, type: selectedTime.value.type })
}

onMounted(() => {
  if (immediate.value) {
    nextTick(() => {
      emit('onSearch', { start: startDate.value, end: endDate.value, type: selectedTime.value.type })
    })
  }
})
</script>
<style lang="scss" scoped>
.form-root {
  --van-field-placeholder-text-color: var(--g-8F);
  --van-cell-line-height: 1;
}
</style>
