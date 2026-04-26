import { defineConfig } from 'vite'
import path from 'path'
import vue from '@vitejs/plugin-vue'
import cdn from 'vite-plugin-cdn-import'
import vueSetupExtend from 'vite-plugin-vue-setup-extend'
import { ViteImageOptimizer } from 'vite-plugin-image-optimizer'
import AutoImport from 'unplugin-auto-import/vite'
import Components from 'unplugin-vue-components/vite'
import dynamicImport from 'vite-plugin-dynamic-import'
import { AntDesignVueResolver } from 'unplugin-vue-components/resolvers'
import UnoCSS from 'unocss/vite'
import postcssConfig from './postcss.config.js'


// https://vitejs.dev/config/
export default defineConfig({
  resolve: {
    alias: {
      '@': path.resolve(__dirname, './src'),
      '/images': path.resolve(__dirname, './src/assets/images'),
      'vue-i18n': 'vue-i18n/dist/vue-i18n.cjs.js'
    }
  },
  // build: {
  //   sourcemap: false, // 或者使用 'inline' 等其他选项
  // },
  plugins: [
    vue(),
    UnoCSS(),
    vueSetupExtend(),
    dynamicImport(),
    AutoImport({
      include: [
        /\.[tj]sx?$/, // .ts, .tsx, .js, .jsx
        /\.vue$/, /\.vue\?vue/, /\.vue\?mpType/, // .vue
      ],
      imports: [
        // presets
        'vue'
      ],
      vueTemplate: true,
    }),
    ViteImageOptimizer(),
    // 组件按需引入
    Components({
      resolvers: [ AntDesignVueResolver({ importStyle: 'less' }) ]
    }),
    // cdn({
    //   modules: [ 'vue', 'axios', 'lodash', 'vue-router', 'dayjs',
    //     {
    //       name: 'vue-demi',
    //       var: 'VueDemi',
    //       path: 'https://cdn.jsdelivr.net/npm/vue-demi@0.14.10/lib/index.iife.min.js'
    //     },
    //   ]
    // }),
  ],
  css: {
    postcss: postcssConfig,
    preprocessorOptions: {
      scss: {
        additionalData: `@import "@/assets/style/global.scss";`
      },
      less: {
        javascriptEnabled: true
      }
    }
  },
  server: {
    open: true,
    port: 5289,
    proxy: {
      '/admin': {
        // target: `http://192.168.1.36:23080`,
        // target: `http://127.0.0.1:9022`,
        target: `https://chatconsole.fengwan360.com`,
        secure: false,
        changeOrigin: true
        // rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  },
  preview: {
    port: 5290,
    open: true,
    proxy: {
      '/admin': {
        target: `http://43.138.179.222:23080`,
        secure: false,
        changeOrigin: true
        // rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  },
})
