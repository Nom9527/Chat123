<template>
  <div class="border border-grey-d9 border-solid">
    <Toolbar :editor="editorRef" :defaultConfig="toolbarConfig" :mode="mode" style="border-bottom: 1px solid #ccc" />
    <Editor
      v-model="valueHtml"
      :defaultConfig="editorConfig"
      :mode="mode"
      style="height: 400px; overflow-y: hidden"
      @onCreated="handleCreated"
      @onChange="handleChange"
      @onBlur="handleBlur"
      @customAlert="customAlert"
      @customPaste="customPaste"
    />
  </div>
</template>
<script setup>
import '@wangeditor/editor/dist/css/style.css'
import { onBeforeUnmount, ref, watch, onMounted, toRefs, nextTick } from 'vue'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { DomEditor } from '@wangeditor/editor'
import { useUpload } from '@/composable'

const emit = defineEmits(['update:modelValue'])
const { uploadImg } = useUpload()

const props = defineProps({
  mode: {
    type: String,
    default: 'default',
  },
  prefixCls: {
    type: String,
    default: 'ant-editor-wang',
  },
  modelValue: {
    type: String,
    default: '',
  },
})
const { modelValue } = toRefs(props)

const editorRef = shallowRef()
const toolbar = ref(null)
const valueHtml = ref('')
const toolbarConfig = { excludeKeys: ['group-video', '"uploadVideo"', '"insertVideo"'] }
const editorConfig = {
  placeholder: '请输入内容',
  MENU_CONF: {},
}
editorConfig.MENU_CONF['uploadImage'] = {
  customUpload: (file, insertFn) => {
    uploadImg({ file }).then(res => {
      insertFn(res.objectUrl)
    })
  },
}
watch(
  modelValue,
  v => {
    valueHtml.value = v
  },
  { immediate: true }
)

// 编辑器回调函数
const handleCreated = editor => {
  console.log('created', editor)
  editorRef.value = editor // 记录 editor 实例，重要！
  nextTick(() => {
    toolbar.value = DomEditor.getToolbar(editor)
    // console.error('handleCreated toolbarKeys ', toolbar.value.getConfig().toolbarKeys)
  })
}
const handleChange = editor => {
  emit('update:modelValue', editor.getHtml())
}
const handleBlur = editor => {
  console.log('blur', editor)
}
const customAlert = (info, type) => {
  alert(`${type} - ${info}`)
}
const customPaste = (editor, event, callback) => {
  // console.log('ClipboardEvent 粘贴事件对象', event)

  // 自定义插入内容
  // editor.insertText('xxx')

  // 返回值（注意，vue 事件的返回值，不能用 return）
  callback(true) // 返回 false ，阻止默认粘贴行为
  // callback(true) // 返回 true ，继续默认的粘贴行为
}

const insertText = text => {
  const editor = editorRef.value
  if (editor == null) return
  editor.insertText(text)
}

const printHtml = () => {
  const editor = editorRef.value
  if (editor == null) return
  console.log(editor.getHtml())
}

const disable = () => {
  const editor = editorRef.value
  if (editor == null) return
  editor.disable()
}

onMounted(() => {})

onBeforeUnmount(() => {
  editorRef.value?.destroy()
  editorRef.value = null
})

defineExpose({
  insertText,
  printHtml,
  disable,
})
</script>
<style lang="scss" scoped></style>
