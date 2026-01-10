import request from './request'

// 手机相关API
// 需求 3.1, 3.2, 3.3, 4.1, 4.2, 4.3

/**
 * 获取所有手机分类
 */
export function getClassifyList() {
  return request({
    url: '/classify/list',
    method: 'get'
  })
}

/**
 * 获取指定分类
 * @param {number} id - 分类ID
 */
export function getClassifyById(id) {
  return request({
    url: `/classify/${id}`,
    method: 'get'
  })
}

/**
 * 获取所有手机列表
 */
export function getMobileList() {
  return request({
    url: '/mobile/list',
    method: 'get'
  })
}

/**
 * 按分类获取手机列表
 * @param {number} classifyId - 分类ID
 */
export function getMobilesByClassify(classifyId) {
  return request({
    url: `/mobile/list/${classifyId}`,
    method: 'get'
  })
}

/**
 * 获取手机详情
 * @param {string} version - 手机版本/型号
 */
export function getMobileDetail(version) {
  return request({
    url: `/mobile/${version}`,
    method: 'get'
  })
}

/**
 * 搜索手机
 * @param {string} keyword - 搜索关键词
 */
export function searchMobiles(keyword) {
  return request({
    url: '/mobile/search',
    method: 'get',
    params: { keyword }
  })
}

export default {
  getClassifyList,
  getClassifyById,
  getMobileList,
  getMobilesByClassify,
  getMobileDetail,
  searchMobiles
}
