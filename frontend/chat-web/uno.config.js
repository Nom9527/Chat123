import { defineConfig, presetUno, presetAttributify, presetIcons } from 'unocss'
import transformerDirectives from '@unocss/transformer-directives'
import { presetShades } from '@viarotel-org/unocss-preset-shades'
import presetRemToPx from '@unocss/preset-rem-to-px'

const primaryColor = '#1890ff'

const presets = [
  presetUno(),
  presetAttributify(),
  presetIcons(),
  presetShades(primaryColor)
]
presets.push(presetRemToPx({
  baseFontSize: 4
}))
const transformers = [ transformerDirectives() ]
const rules = []

export default defineConfig({
  theme: {
    colors: {
      'black-25': '#252525',
      'blue-a5': '#005FA5',
      'blue-f9': '#3D89F9',
      'grey-82': '#7D7F82',
      'green-91': '#19D591',
      'yellow-50': '#FF8A50',
      'red-60': '#FF6060',
      'green-f6': '#E5EFF6',
      'grey-f7': '#F7F7F7',
      'grey-eb': '#EBEBEB',
      'grey-fc': '#F8FBFC',
      'grey-999': '#999999',
      'grey-333': '#333333',
      'grey-d9': '#D9D9D9',
      'blue-65': '#005FA565'
    }
  },
  // @ts-ignore
  presets,
  transformers,
  rules,

  shortcuts: {
    'inset-center': 'absolute top-1/2 left-1/2 transform -translate-y-1/2 -translate-x-1/2',
    'inset-x-center': 'absolute left-1/2 transform -translate-x-1/2',
    'inset-y-center': 'absolute top-1/2 transform -translate-y-1/2',
    'col': 'flex flex-col',
    'row': 'flex flex-row',
    'flex-center': 'justify-center items-center',
    'line-hor': 'w-full h-1 bg-grey-eb',
    'press': 'cursor-pointer hover:opacity-80 active:opacity-60',
    'text-break': 'break-all break-words whitespace-break-spaces'
  }
})
