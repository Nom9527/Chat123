import Compressor from 'compressorjs'

// 压缩 参考 https://github.com/fengyuanchen/compressorjs
export default function useImage () {

    const createUploadForm = async (file) => {
        // 1. 读取尺寸
        const img = await readImgSize(file)
        const { width, height } = img
        const { type } = file

        const fd = new FormData()
        fd.append('width', width)
        fd.append('height', height)
        // 2. 压缩
        if (type !== 'image/gif') {
            // 手机屏幕宽，使用常用的1080
            const w = Math.min(width, 1080)
            const h = height * w / (width || 1)
            const compressedFile = await compressImg(file, { width: w, height: h })
            fd.append('file', compressedFile, file.name)
        } else {
            fd.append('file', file, file.name)
        }
        // 3. 上传
        return { fd, width, height }
    }

    const readImgSize = (file) => {
        return new Promise((resolve, reject) => {
            const reader = new FileReader()
            reader.onerror = function (err) {
                reject(err)
            }
            reader.onload = (function () {
                return function (e) {
                    const img = new Image()
                    img.src = e.target.result
                    img.onload = function () {
                        const { width, height } = img
                        const src = e.target.result
                        resolve({ src, width, height })
                    }
                }
            })(file)
            reader.readAsDataURL(file)
        })
    }

    const compressImg = (file, options) => {
        const { width, height } = options
        console.log(`compressImg width:${width} height:${height}`)
        return new Promise((resolve, reject) => {
            // eslint-disable-next-line no-new
            new Compressor(file, {
                width,
                height,
                quality: 0.8,
                success (result) {
                    resolve(result)
                },
                error (err) {
                    console.log(err.message)
                    reject(err)
                }
            })
        })
    }
    return {
        createUploadForm,
        readImgSize,
        compressImg
    }
}