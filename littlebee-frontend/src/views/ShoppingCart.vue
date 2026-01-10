<template>
  <div class="shopping-cart-container">
    <div class="page-header">
      <h2>
        <el-icon><ShoppingCart /></el-icon>
        购物车
      </h2>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="5" animated />
    </div>

    <template v-else>
      <!-- 需求 5.4: 购物车商品列表及总价 -->
      <div v-if="cartItems.length > 0" class="cart-content">
        <!-- 购物车项列表 -->
        <div class="cart-items">
          <CartItem
            v-for="item in cartItems"
            :key="item.goodsId"
            :item="item"
            :updating="updatingId === item.goodsId"
            :deleting="deletingId === item.goodsId"
            @update="handleUpdateItem"
            @delete="handleDeleteItem"
          />
        </div>

        <!-- 购物车底部：总价和操作 -->
        <el-card class="cart-footer">
          <el-row :gutter="20" align="middle">
            <el-col :xs="24" :sm="12">
              <div class="cart-summary">
                <span class="item-count">共 {{ cartItems.length }} 件商品</span>
                <span class="total-label">合计：</span>
                <span class="total-price">¥{{ formatPrice(totalPrice) }}</span>
              </div>
            </el-col>
            <el-col :xs="24" :sm="12">
              <div class="cart-actions">
                <el-button @click="handleClearCart" :loading="clearing">
                  清空购物车
                </el-button>
                <el-button type="primary" size="large" :loading="submitting" @click="handleSubmitOrder">
                  提交订单
                </el-button>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </div>

      <!-- 空购物车 -->
      <div v-else class="empty-cart">
        <el-empty description="购物车是空的">
          <el-button type="primary" @click="goShopping">去购物</el-button>
        </el-empty>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'
import { getCartList, updateCartItem, removeFromCart, clearCart } from '../api/cart'
import { createOrder } from '../api/order'
import CartItem from '../components/CartItem.vue'

const router = useRouter()

const loading = ref(false)
const cartItems = ref([])
const updatingId = ref(null)
const deletingId = ref(null)
const clearing = ref(false)
const submitting = ref(false)

// 需求 5.4: 计算购物车总价
const totalPrice = computed(() => {
  return cartItems.value.reduce((sum, item) => {
    return sum + (item.goodsPrice * item.goodsAmount)
  }, 0)
})

// 格式化价格
function formatPrice(price) {
  if (price === null || price === undefined) return '0.00'
  return Number(price).toFixed(2)
}

// 获取购物车列表
async function fetchCartList() {
  loading.value = true
  try {
    const res = await getCartList()
    console.log('购物车响应:', res)
    console.log('购物车数据:', res.data)
    cartItems.value = res.data?.items || []
    console.log('设置后的 cartItems:', cartItems.value)
  } catch (error) {
    console.error('获取购物车失败:', error)
    cartItems.value = []
  } finally {
    loading.value = false
  }
}

// 需求 5.2: 更新购物车商品数量
async function handleUpdateItem(data) {
  updatingId.value = data.goodsId
  try {
    await updateCartItem(data)
    // 更新本地数据
    const item = cartItems.value.find(i => i.goodsId === data.goodsId)
    if (item) {
      item.goodsAmount = data.goodsAmount
    }
    ElMessage.success('数量已更新')
  } catch (error) {
    console.error('更新数量失败:', error)
    // 刷新列表恢复正确数据
    await fetchCartList()
  } finally {
    updatingId.value = null
  }
}

// 需求 5.3: 删除购物车商品
async function handleDeleteItem(goodsId) {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    deletingId.value = goodsId
    await removeFromCart(goodsId)
    cartItems.value = cartItems.value.filter(item => item.goodsId !== goodsId)
    ElMessage.success('商品已删除')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除商品失败:', error)
    }
  } finally {
    deletingId.value = null
  }
}

// 清空购物车
async function handleClearCart() {
  try {
    await ElMessageBox.confirm('确定要清空购物车吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    clearing.value = true
    await clearCart()
    cartItems.value = []
    ElMessage.success('购物车已清空')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('清空购物车失败:', error)
    }
  } finally {
    clearing.value = false
  }
}

// 需求 6.1: 提交订单
async function handleSubmitOrder() {
  if (cartItems.value.length === 0) {
    ElMessage.warning('购物车是空的')
    return
  }

  try {
    await ElMessageBox.confirm(
      `确定要提交订单吗？\n共 ${cartItems.value.length} 件商品，合计 ¥${formatPrice(totalPrice.value)}`,
      '确认订单',
      {
        confirmButtonText: '确定提交',
        cancelButtonText: '取消',
        type: 'info'
      }
    )
    
    submitting.value = true
    const res = await createOrder()
    
    // 需求 6.2: 订单创建成功后清空购物车
    cartItems.value = []
    
    ElMessage.success(`订单创建成功！订单号：${res.data?.orderNumber || ''}`)
    
    // 跳转到订单列表
    router.push('/order')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('提交订单失败:', error)
    }
  } finally {
    submitting.value = false
  }
}

// 去购物
function goShopping() {
  router.push('/mobile/list')
}

onMounted(() => {
  fetchCartList()
})
</script>

<style scoped>
.shopping-cart-container {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h2 {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #303133;
}

.loading-container {
  padding: 40px;
}

.cart-content {
  margin-top: 20px;
}

.cart-items {
  margin-bottom: 20px;
}

.cart-footer {
  position: sticky;
  bottom: 20px;
  background: #fff;
}

.cart-summary {
  display: flex;
  align-items: center;
  gap: 15px;
  flex-wrap: wrap;
}

.item-count {
  color: #909399;
}

.total-label {
  color: #606266;
}

.total-price {
  font-size: 24px;
  font-weight: bold;
  color: #f56c6c;
}

.cart-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  flex-wrap: wrap;
}

.empty-cart {
  padding: 60px 0;
}

@media (max-width: 768px) {
  .cart-summary {
    justify-content: center;
    margin-bottom: 15px;
  }
  
  .cart-actions {
    justify-content: center;
  }
}
</style>
