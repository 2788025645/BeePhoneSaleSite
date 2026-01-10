// API服务层统一导出
// 需求 7.1, 7.2

export * from './user'
export * from './mobile'
export * from './cart'
export * from './order'

import userApi from './user'
import mobileApi from './mobile'
import cartApi from './cart'
import orderApi from './order'

export default {
  user: userApi,
  mobile: mobileApi,
  cart: cartApi,
  order: orderApi
}
