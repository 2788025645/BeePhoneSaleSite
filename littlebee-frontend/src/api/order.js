import request from './request'

// 订单相关API
// 需求 6.1, 6.2, 6.3, 6.4

/**
 * 创建订单
 */
export function createOrder() {
  return request({
    url: '/order/create',
    method: 'post',
    data: {}
  })
}

/**
 * 获取订单列表
 */
export function getOrderList() {
  return request({
    url: '/order/list',
    method: 'get'
  })
}

/**
 * 获取订单详情
 * @param {number} orderNumber - 订单流水号
 */
export function getOrderDetail(orderNumber) {
  return request({
    url: `/order/${orderNumber}`,
    method: 'get'
  })
}

export default {
  createOrder,
  getOrderList,
  getOrderDetail
}
