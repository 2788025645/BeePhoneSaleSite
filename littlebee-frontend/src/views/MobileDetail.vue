<template>
  <div class="mobile-detail-container">
    <div class="back-button">
      <el-button @click="goBack">
        <el-icon><ArrowLeft /></el-icon>
        返回列表
      </el-button>
    </div>

    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="10" animated />
    </div>

    <template v-else-if="mobile">
      <el-card class="detail-card">
        <el-row :gutter="40">
          <el-col :xs="24" :md="10">
            <div class="mobile-image">
              <el-image :src="imageUrl" fit="contain" :alt="mobile.mobileName">
                <template #error>
                  <div class="image-placeholder">
                    <el-icon><Picture /></el-icon>
                    <span>暂无图片</span>
                  </div>
                </template>
              </el-image>
            </div>
          </el-col>

          <el-col :xs="24" :md="14">
            <div class="mobile-info">
              <h1 class="mobile-name">{{ mobile.mobileName }}</h1>
              
              <el-descriptions :column="1" border>
                <el-descriptions-item label="型号">{{ mobile.mobileVersion }}</el-descriptions-item>
                <el-descriptions-item label="生产厂家">{{ mobile.mobileMade }}</el-descriptions-item>
                <el-descriptions-item label="所属分类">{{ mobile.classify?.name || '未分类' }}</el-descriptions-item>
              </el-descriptions>

              <div class="price-section">
                <span class="price-label">价格：</span>
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ formatPrice(mobile.mobilePrice) }}</span>
              </div>

              <div class="action-buttons">
                <el-button type="primary" size="large" :loading="addingToCart" @click="handleAddToCart">
                  <el-icon><ShoppingCart /></el-icon>
                  加入购物车
                </el-button>
              </div>
            </div>
          </el-col>
        </el-row>

        <el-divider />
        <div class="detail-section">
          <h3><el-icon><Document /></el-icon>详细配置</h3>
          <div class="detail-content">
            <pre v-if="mobile.mobileMess">{{ mobile.mobileMess }}</pre>
            <el-empty v-else description="暂无详细配置信息" />
          </div>
        </div>
      </el-card>
    </template>

    <div v-else class="not-found">
      <el-empty description="未找到该手机产品">
        <el-button type="primary" @click="goBack">返回列表</el-button>
      </el-empty>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft, Picture, ShoppingCart, Document } from '@element-plus/icons-vue'
import { getMobileDetail } from '../api/mobile'
import { addToCart } from '../api/cart'
import store from '../store'

const router = useRouter()
const route = useRoute()
const loading = ref(false)
const addingToCart = ref(false)
const mobile = ref(null)

const imageUrl = computed(() => {
  if (mobile.value?.mobilePic) {
    if (mobile.value.mobilePic.startsWith('http')) {
      return mobile.value.mobilePic
    }
    return `/api/images/${mobile.value.mobilePic}`
  }
  return ''
})

function formatPrice(price) {
  if (price === null || price === undefined) return '0.00'
  return Number(price).toFixed(2)
}

async function fetchMobileDetail() {
  const version = route.params.version
  if (!version) return
  loading.value = true
  try {
    const res = await getMobileDetail(version)
    mobile.value = res.data
  } catch (error) {
    console.error('获取手机详情失败:', error)
    mobile.value = null
  } finally {
    loading.value = false
  }
}

async function handleAddToCart() {
  if (!store.isAuthenticated()) {
    ElMessage.warning('请先登录')
    router.push({ name: 'Login', query: { redirect: route.fullPath } })
    return
  }
  if (!mobile.value) return
  addingToCart.value = true
  try {
    await addToCart({
      goodsId: mobile.value.mobileVersion,
      goodsName: mobile.value.mobileName,
      goodsPrice: mobile.value.mobilePrice,
      goodsAmount: 1
    })
    ElMessage.success('已添加到购物车')
  } catch (error) {
    console.error('添加到购物车失败:', error)
  } finally {
    addingToCart.value = false
  }
}

function goBack() {
  router.push('/mobile/list')
}

onMounted(() => {
  fetchMobileDetail()
})
</script>

<style scoped>
.mobile-detail-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}
.back-button { margin-bottom: 20px; }
.loading-container { padding: 40px; }
.detail-card { padding: 20px; }
.mobile-image {
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  border-radius: 8px;
}
.mobile-image .el-image { width: 100%; height: 100%; }
.image-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #c0c4cc;
  font-size: 64px;
}
.image-placeholder span { font-size: 14px; margin-top: 10px; }
.mobile-info { padding: 20px 0; }
.mobile-name { font-size: 24px; color: #303133; margin: 0 0 20px 0; }
.price-section {
  margin: 24px 0;
  padding: 16px;
  background-color: #fef0f0;
  border-radius: 8px;
}
.price-label { font-size: 14px; color: #606266; }
.price-symbol { font-size: 16px; color: #f56c6c; }
.price-value { font-size: 32px; font-weight: bold; color: #f56c6c; }
.action-buttons { margin-top: 24px; }
.detail-section { margin-top: 20px; }
.detail-section h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #303133;
  margin-bottom: 16px;
}
.detail-content {
  padding: 20px;
  background-color: #f5f7fa;
  border-radius: 8px;
}
.detail-content pre {
  margin: 0;
  white-space: pre-wrap;
  word-wrap: break-word;
  font-family: inherit;
  line-height: 1.8;
  color: #606266;
}
.not-found { padding: 60px 0; }
@media (max-width: 768px) {
  .mobile-image { height: 300px; margin-bottom: 20px; }
}
</style>
