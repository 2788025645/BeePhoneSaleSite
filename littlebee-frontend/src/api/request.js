import axios from 'axios'
import { ElMessage } from 'element-plus'

// 创建axios实例
// 需求 7.1: 前端发送API请求，后端返回JSON格式响应
const request = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  },
  withCredentials: true // 携带cookie用于会话认证
})

// 请求拦截器
request.interceptors.request.use(
  (config) => {
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器
// 需求 7.2, 7.3: 处理认证错误和参数无效错误
request.interceptors.response.use(
  (response) => {
    const res = response.data
    // 业务成功
    if (res.code === 200) {
      return res
    }
    // 业务错误，显示错误信息
    ElMessage.error(res.message || '请求失败')
    return Promise.reject(new Error(res.message || '请求失败'))
  },
  (error) => {
    // HTTP错误处理
    if (error.response) {
      const status = error.response.status
      const data = error.response.data
      
      switch (status) {
        case 401:
          // 未认证，清除本地状态并提示
          ElMessage.error('请先登录')
          // 触发登录状态清除（由调用方处理）
          break
        case 400:
          ElMessage.error(data?.message || '请求参数错误')
          break
        case 404:
          ElMessage.error('请求的资源不存在')
          break
        case 500:
          ElMessage.error('服务器内部错误')
          break
        default:
          ElMessage.error(data?.message || '请求失败')
      }
    } else if (error.request) {
      ElMessage.error('网络连接失败，请检查网络')
    } else {
      ElMessage.error('请求配置错误')
    }
    return Promise.reject(error)
  }
)

export default request
