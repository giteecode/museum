import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

// 创建axios实例
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
})

// 请求拦截器 - 添加token
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

// 响应拦截器 - 处理错误
apiClient.interceptors.response.use(
  (response) => response.data,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

// 导出apiClient供其他模块使用
export { apiClient }

export const uploadApi = {
  // 新增文物
  addCollection: (data) => {
    console.log(
      '📡 CollectionAPI: 准备发送 POST /collections 请求, data:',
      data
    )
    return apiClient.post('/collections', data)
  },

  // 更新文物
  updateCollection: (id, data) => {
    console.log(
      '📡 CollectionAPI: 准备发送 PUT /collections/' + id + ' 请求, data:',
      data
    )
    return apiClient.put(`/collections/${id}`, data)
  },

  // 删除文物
  deleteCollection: (id) => {
    console.log(
      '📡 CollectionAPI: 准备发送 DELETE /collections/' + id + ' 请求'
    )
    return apiClient.delete(`/collections/${id}`)
  },
}
