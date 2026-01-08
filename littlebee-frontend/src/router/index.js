import { createRouter, createWebHistory } from 'vue-router'
import store from '../store'

// 路由配置
// 需求 8.1: 导航菜单包含注册、登录、浏览手机、查询手机、查看购物车、查看订单、退出、主页等链接
const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: { title: '主页' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue'),
    meta: { title: '用户注册', guestOnly: true }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { title: '用户登录', guestOnly: true }
  },
  {
    path: '/mobile/list',
    name: 'MobileList',
    component: () => import('../views/MobileList.vue'),
    meta: { title: '浏览手机' }
  },
  {
    path: '/mobile/search',
    name: 'SearchMobile',
    component: () => import('../views/SearchMobile.vue'),
    meta: { title: '查询手机' }
  },
  {
    path: '/mobile/:version',
    name: 'MobileDetail',
    component: () => import('../views/MobileDetail.vue'),
    meta: { title: '手机详情' }
  },
  {
    path: '/cart',
    name: 'ShoppingCart',
    component: () => import('../views/ShoppingCart.vue'),
    meta: { title: '购物车', requiresAuth: true }
  },
  {
    path: '/order',
    name: 'OrderList',
    component: () => import('../views/OrderList.vue'),
    meta: { title: '订单列表', requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：处理未登录访问受保护页面
// 需求 8.2: 用户未登录时隐藏购物车和订单相关链接
// 需求 8.3: 用户已登录时隐藏注册和登录链接
router.beforeEach((to, from, next) => {
  const isLoggedIn = store.isAuthenticated()
  
  // 需要认证的页面，未登录则跳转到登录页
  if (to.meta.requiresAuth && !isLoggedIn) {
    next({ 
      name: 'Login', 
      query: { redirect: to.fullPath } 
    })
    return
  }
  
  // 仅游客可访问的页面（登录、注册），已登录则跳转到主页
  if (to.meta.guestOnly && isLoggedIn) {
    next({ name: 'Home' })
    return
  }
  
  next()
})

// 路由后置守卫：更新页面标题
router.afterEach((to) => {
  document.title = to.meta.title ? `${to.meta.title} - 小蜜蜂手机销售网` : '小蜜蜂手机销售网'
})

export default router
