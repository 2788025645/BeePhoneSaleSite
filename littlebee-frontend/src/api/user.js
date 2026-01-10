import request from './request'

// 用户相关API
// 需求 1.1, 1.2, 1.3, 2.1, 2.2, 2.3

/**
 * 用户注册
 * @param {Object} data - 注册信息
 * @param {string} data.logname - 用户名
 * @param {string} data.password - 密码
 * @param {string} data.phone - 电话
 * @param {string} data.address - 地址
 * @param {string} data.realname - 真实姓名
 */
export function register(data) {
  return request({
    url: '/user/register',
    method: 'post',
    data
  })
}

/**
 * 用户登录
 * @param {Object} data - 登录信息
 * @param {string} data.logname - 用户名
 * @param {string} data.password - 密码
 */
export function login(data) {
  return request({
    url: '/user/login',
    method: 'post',
    data
  })
}

/**
 * 用户退出
 */
export function logout() {
  return request({
    url: '/user/logout',
    method: 'post'
  })
}

/**
 * 获取当前用户信息
 */
export function getUserInfo() {
  return request({
    url: '/user/info',
    method: 'get'
  })
}

export default {
  register,
  login,
  logout,
  getUserInfo
}
