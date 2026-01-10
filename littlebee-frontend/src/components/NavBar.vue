<template>
  <el-menu
    :default-active="activeIndex"
    class="navbar"
    mode="horizontal"
    :ellipsis="false"
    @select="handleSelect"
  >
    <el-menu-item index="/">
      <el-icon><HomeFilled /></el-icon>
      <span>主页</span>
    </el-menu-item>

    <el-menu-item index="/mobile/list">
      <el-icon><Cellphone /></el-icon>
      <span>浏览手机</span>
    </el-menu-item>

    <el-menu-item index="/mobile/search">
      <el-icon><Search /></el-icon>
      <span>查询手机</span>
    </el-menu-item>

    <!-- 需求 8.2: 用户未登录时隐藏购物车和订单相关链接 -->
    <!-- 需求 8.3: 用户已登录时显示购物车和订单链接 -->
    <template v-if="isLoggedIn">
      <el-menu-item index="/cart">
        <el-icon><ShoppingCart /></el-icon>
        <span>购物车</span>
      </el-menu-item>

      <el-menu-item index="/order">
        <el-icon><List /></el-icon>
        <span>订单列表</span>
      </el-menu-item>
    </template>

    <div class="flex-grow"></div>

    <!-- 需求 8.2: 用户未登录时显示注册和登录链接 -->
    <template v-if="!isLoggedIn">
      <el-menu-item index="/register">
        <el-icon><UserFilled /></el-icon>
        <span>注册</span>
      </el-menu-item>

      <el-menu-item index="/login">
        <el-icon><Key /></el-icon>
        <span>登录</span>
      </el-menu-item>
    </template>

    <!-- 需求 8.3: 用户已登录时显示用户名和退出链接 -->
    <template v-else>
      <el-menu-item disabled class="user-info">
        <el-icon><User /></el-icon>
        <span>{{ username }}</span>
      </el-menu-item>

      <el-menu-item index="logout" @click="handleLogout">
        <el-icon><SwitchButton /></el-icon>
        <span>退出</span>
      </el-menu-item>
    </template>
  </el-menu>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  HomeFilled,
  Cellphone,
  Search,
  ShoppingCart,
  List,
  UserFilled,
  Key,
  User,
  SwitchButton
} from '@element-plus/icons-vue'
import { logout } from '../api/user'
import store from '../store'

const router = useRouter()
const route = useRoute()

// 计算当前激活的菜单项
const activeIndex = computed(() => route.path)

// 计算是否已登录
const isLoggedIn = computed(() => store.state.isLoggedIn)

// 计算用户名
const username = computed(() => store.state.user?.logname || '')

// 处理菜单选择
function handleSelect(index) {
  if (index !== 'logout') {
    router.push(index)
  }
}

// 处理退出登录
async function handleLogout() {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await logout()
    store.clearAuth()
    ElMessage.success('退出成功')
    router.push('/')
  } catch (error) {
    if (error !== 'cancel') {
      // 即使API调用失败，也清除本地状态
      store.clearAuth()
      router.push('/')
    }
  }
}
</script>

<style scoped>
.navbar {
  padding: 0 20px;
  border-bottom: 1px solid #e6e6e6;
}

.flex-grow {
  flex-grow: 1;
}

.user-info {
  cursor: default !important;
}

.user-info:hover {
  background-color: transparent !important;
}
</style>
