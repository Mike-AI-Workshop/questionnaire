import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'


//开发环境里，前端调用后端接口时，优先写相对路径 /api/...
export default defineConfig({
  plugins: [react()],
  //这是 Vite 开发服务器的配置区域
  server:{
    //这是代理规则集合
    proxy:{
      //这是匹配规则
      '/api':{
        target:'http://localhost:8080',
        //这是让代理请求时把请求头里的源信息改成目标地址
        changeOrigin:true,
      }
    }
  },
})
