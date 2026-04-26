import { defineConfig } from 'vite'
import path from 'path'
import Components from 'unplugin-vue-components/vite'
import { VantResolver } from 'unplugin-vue-components/resolvers'
import vue from '@vitejs/plugin-vue'
import cdn from 'vite-plugin-cdn-import'
import vueSetupExtend from 'vite-plugin-vue-setup-extend'
import { ViteImageOptimizer } from 'vite-plugin-image-optimizer'
// import AutoImport from 'unplugin-auto-import/vite'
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
    plugins: [
        vue(),
        UnoCSS(),
        vueSetupExtend(),
        Components({
            resolvers: [ VantResolver() ]
        }),
        ViteImageOptimizer(),
        // AutoImport({
        //     include: [
        //         /\.[tj]sx?$/, // .ts, .tsx, .js, .jsx
        //         /\.vue$/,
        //         /\.vue\?vue/, // .vue
        //     ],
        //     imports: [
        //         // presets
        //         'vue',
        //     ],
        // }),
        // cdn({
        //     modules: [ 'vue', 'axios', 'lodash', 'vue-router', 'dayjs',
        //         {
        //             name: 'vant',
        //             var: 'vant',
        //             path: 'https://cdn.jsdelivr.net/npm/vant@4.9.4/lib/vant.min.js'
        //         }
        //     ]
        // })
    ],
    css: {
        postcss: postcssConfig
    },
    server: {
        open: true,
        port: 5175,
        proxy: {
            '/api': {
                // target: `http://127.0.0.1:8095`,
                // target: `http://192.168.1.36:24080`,
                target: `https://xb.eo24.cn`,
                secure: false,
                changeOrigin: true
                // rewrite: (path) => path.replace(/^\/api/, '')
            }
        }
    },
    preview: {
        port: 5176,
        open: true,
        proxy: {
            '/api': {
                target: `http://43.136.20.163:23080`,
                secure: false,
                changeOrigin: true
                // rewrite: (path) => path.replace(/^\/api/, '')
            },
        }
    },
})
