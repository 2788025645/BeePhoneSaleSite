import { reactive, readonly } from 'vue'

// 响应式状态管理
// 需求 8.2, 8.3: 管理用户登录状态，控制导航菜单显示
const state = reactive({
  user: null,
  isLoggedIn: false
})

// 初始化：从localStorage恢复登录状态
function initStore() {
  const isLoggedIn = localStorage.getItem('isLoggedIn') === 'true'
  const userStr = localStorage.getItem('user')
  
  if (isLoggedIn && userStr) {
    try {
      state.user = JSON.parse(userStr)
      state.isLoggedIn = true
    } catch (e) {
      clearAuth()
    }
  }
}

// 设置用户登录状态
function setUser(user) {
  state.user = user
  state.isLoggedIn = true
  localStorage.setItem('isLoggedIn', 'true')
  localStorage.setItem('user', JSON.stringify(user))
}

// 清除认证状态
function clearAuth() {
  state.user = null
  state.isLoggedIn = false
  localStorage.removeItem('isLoggedIn')
  localStorage.removeItem('user')
}

// 获取当前用户
function getUser() {
  return state.user
}

// 检查是否已登录
function isAuthenticated() {
  return state.isLoggedIn
}

// 导出只读状态供组件使用
const readonlyState = readonly(state)

export default {
  state: readonlyState,
  initStore,
  setUser,
  clearAuth,
  getUser,
  isAuthenticated
}
