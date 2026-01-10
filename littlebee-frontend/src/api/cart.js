import request from './request'

// 购物车相关API
// 需求 5.1, 5.2, 5.3, 5.4, 5.5

/**
 * 获取购物车列表
 */
export function getCartList() {
  return request({
    url: '/cart/list',
    method: 'get'
  })
}

/**
 * 添加商品到购物车
 * @param {Object} data - 商品信息
 * @param {string} data.goodsId - 商品ID
 * @param {string} data.goodsName - 商品名称
 * @param {number} data.goodsPrice - 商品单价
 * @param {number} data.goodsAmount - 购买数量
 */
export function addToCart(data) {
  return request({
    url: '/cart/add',
    method: 'post',
    data
  })
}

/**
 * 更新购物车商品数量
 * @param {Object} data - 更新信息
 * @param {string} data.goodsId - 商品ID
 * @param {number} data.goodsAmount - 新数量
 */
export function updateCartItem(data) {
  return request({
    url: '/cart/update',
    method: 'put',
    data
  })
}

/**
 * 删除购物车商品
 * @param {string} goodsId - 商品ID
 */
export function removeFromCart(goodsId) {
  return request({
    url: `/cart/delete/${goodsId}`,
    method: 'delete'
  })
}

/**
 * 清空购物车
 */
export function clearCart() {
  return request({
    url: '/cart/clear',
    method: 'delete'
  })
}

export default {
  getCartList,
  addToCart,
  updateCartItem,
  removeFromCart,
  clearCart
}
