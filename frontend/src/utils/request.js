import axios from 'axios'
import { Message } from 'element-ui'
import store from '@/store'
import router from '@/router'

// 创建axios实例
const service = axios.create({
  baseURL: process.env.VUE_APP_BASE_API || 'http://localhost:10000/api',
  timeout: 10000
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    // 在发送请求之前做些什么
    const token = store.state.user.token
    
    // 如果 store 中没有 token，尝试从 localStorage 直接获取（备用方案）
    const finalToken = token || (typeof window !== 'undefined' ? localStorage.getItem('movie-admin-token') : null)
    
    if (finalToken) {
      config.headers.Authorization = `Bearer ${finalToken}`
      
      // 如果是上传请求，添加调试日志
      if (config.data instanceof FormData) {
        console.log('上传请求 - 已添加 Authorization header')
      }
    } else {
      console.warn('未找到 token，请求可能失败')
    }
    
    // 如果是 FormData，不要手动设置 Content-Type，让浏览器自动设置
    // 这样可以确保正确的 boundary 被设置
    if (config.data instanceof FormData) {
      // 删除可能存在的 Content-Type，让浏览器自动设置
      delete config.headers['Content-Type']
      console.log('FormData 请求 - Content-Type 将由浏览器自动设置')
    }
    
    return config
  },
  error => {
    // 对请求错误做些什么
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    const res = response.data

    // 如果响应不是对象（比如是字符串），直接返回
    if (typeof res !== 'object' || res === null) {
      return res
    }

    // 根据API文档，响应格式为 { success: true/false, message: "...", data: {...} }
    if (res.success === false) {
      Message({
        message: res.message || 'Error',
        type: 'error',
        duration: 5 * 1000
      })

      // 401: 未授权，跳转到登录页
      if (response.status === 401) {
        store.dispatch('user/logout').then(() => {
          router.push('/login')
        })
      }

      return Promise.reject(new Error(res.message || 'Error'))
    } else {
      return res
    }
  },
  error => {
    console.error('响应错误:', error)
    console.error('错误详情:', {
      status: error.response?.status,
      statusText: error.response?.statusText,
      data: error.response?.data,
      message: error.message
    })
    
    let message = '网络错误'
    if (error.response) {
      // 服务器返回了响应，但状态码不在 2xx 范围内
      const data = error.response.data
      if (typeof data === 'object' && data !== null && data.message) {
        message = data.message
      } else if (typeof data === 'string') {
        message = data
      } else {
        message = error.response.statusText || `请求失败 (${error.response.status})`
      }
    } else if (error.request) {
      // 请求已发出，但没有收到响应
      message = '网络连接失败，请检查网络'
    } else {
      // 发送请求时出错
      message = error.message || '请求失败'
    }
    
    Message({
      message: message,
      type: 'error',
      duration: 5 * 1000
    })

    // 401未授权
    if (error.response?.status === 401) {
      store.dispatch('user/logout').then(() => {
        router.push('/login')
      })
    }

    return Promise.reject(error)
  }
)

export default service
