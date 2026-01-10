<template>
  <div class="home">
    <div class="hero-section">
      <h1 class="title">🐝 欢迎来到小蜜蜂手机销售网</h1>
      <p class="subtitle">您的一站式手机购物平台</p>
    </div>

    <div class="features">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="feature-card" shadow="hover" @click="navigateTo('/mobile/list')">
            <el-icon class="feature-icon"><Cellphone /></el-icon>
            <h3>浏览手机</h3>
            <p>查看所有手机产品，按分类筛选</p>
          </el-card>
        </el-col>

        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="feature-card" shadow="hover" @click="navigateTo('/mobile/search')">
            <el-icon class="feature-icon"><Search /></el-icon>
            <h3>查询手机</h3>
            <p>快速搜索您想要的手机</p>
          </el-card>
        </el-col>

        <el-col :xs="24" :sm="12" :md="6">
          <el-card 
            class="feature-card" 
            shadow="hover" 
            @click="navigateTo('/cart')"
            :class="{ 'disabled-card': !isLoggedIn }"
          >
            <el-icon class="feature-icon"><ShoppingCart /></el-icon>
            <h3>购物车</h3>
            <p>{{ isLoggedIn ? '管理您的购物车' : '请先登录' }}</p>
          </el-card>
        </el-col>

        <el-col :xs="24" :sm="12" :md="6">
          <el-card 
            class="feature-card" 
            shadow="hover" 
            @click="navigateTo('/order')"
            :class="{ 'disabled-card': !isLoggedIn }"
          >
            <el-icon class="feature-icon"><List /></el-icon>
            <h3>订单列表</h3>
            <p>{{ isLoggedIn ? '查看您的订单' : '请先登录' }}</p>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 未登录用户提示 -->
    <div v-if="!isLoggedIn" class="auth-prompt">
      <el-divider />
      <p>还没有账号？</p>
      <el-space>
        <el-button type="primary" @click="navigateTo('/register')">
          <el-icon><UserFilled /></el-icon>
          立即注册
        </el-button>
        <el-button @click="navigateTo('/login')">
          <el-icon><Key /></el-icon>
          登录
        </el-button>
      </el-space>
    </div>

    <!-- 已登录用户欢迎信息 -->
    <div v-else class="welcome-user">
      <el-divider />
      <p>
        <el-icon><User /></el-icon>
        欢迎回来，{{ username }}！
      </p>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  Cellphone,
  Search,
  ShoppingCart,
  List,
  UserFilled,
  Key,
  User
} from '@element-plus/icons-vue'
import store from '../store'

const router = useRouter()

// 计算是否已登录
const isLoggedIn = computed(() => store.state.isLoggedIn)

// 计算用户名
const username = computed(() => store.state.user?.logname || '')

// 导航到指定页面
function navigateTo(path) {
  // 需求 5.5: 未登录用户尝试访问购物车时提示先登录
  if ((path === '/cart' || path === '/order') && !isLoggedIn.value) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  router.push(path)
}
</script>

<style scoped>
.home {
  padding: 40px 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.hero-section {
  text-align: center;
  margin-bottom: 40px;
}

.title {
  font-size: 2.5rem;
  color: #303133;
  margin-bottom: 10px;
}

.subtitle {
  font-size: 1.2rem;
  color: #909399;
}

.features {
  margin-bottom: 40px;
}

.feature-card {
  text-align: center;
  cursor: pointer;
  transition: transform 0.3s;
  margin-bottom: 20px;
}

.feature-card:hover {
  transform: translateY(-5px);
}

.feature-card.disabled-card {
  opacity: 0.6;
}

.feature-icon {
  font-size: 48px;
  color: #409eff;
  margin-bottom: 15px;
}

.feature-card h3 {
  margin: 10px 0;
  color: #303133;
}

.feature-card p {
  color: #909399;
  font-size: 14px;
}

.auth-prompt {
  text-align: center;
}

.auth-prompt p {
  color: #606266;
  margin-bottom: 15px;
}

.welcome-user {
  text-align: center;
}

.welcome-user p {
  color: #67c23a;
  font-size: 1.1rem;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}
</style>
