<template>
  <div class="order-list-container">
    <div class="page-header">
      <h2>
        <el-icon><List /></el-icon>
        订单列表
      </h2>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="5" animated />
    </div>

    <template v-else>
      <!-- 需求 6.3: 订单列表 -->
      <div v-if="orders.length > 0" class="order-content">
        <el-collapse v-model="activeOrders" accordion>
          <el-collapse-item
            v-for="order in orders"
            :key="order.orderNumber"
            :name="order.orderNumber"
          >
            <template #title>
              <div class="order-header">
                <span class="order-number">
                  <el-icon><Tickets /></el-icon>
                  订单号：{{ order.orderNumber }}
                </span>
                <el-tag type="success" size="small">已完成</el-tag>
              </div>
            </template>

            <!-- 需求 6.4: 订单详情 -->
            <div class="order-detail">
              <el-descriptions :column="1" border size="small">
                <el-descriptions-item label="订单流水号">
                  {{ order.orderNumber }}
                </el-descriptions-item>
                <el-descriptions-item label="下单用户">
                  {{ order.logname }}
                </el-descriptions-item>
              </el-descriptions>

              <div class="order-items">
                <h4>订单商品</h4>
                <div class="order-mess">
                  <pre>{{ order.mess || '暂无详情' }}</pre>
                </div>
              </div>
            </div>
          </el-collapse-item>
        </el-collapse>
      </div>

      <!-- 空订单列表 -->
      <div v-else class="empty-orders">
        <el-empty description="暂无订单记录">
          <el-button type="primary" @click="goShopping">去购物</el-button>
        </el-empty>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { List, Tickets } from '@element-plus/icons-vue'
import { getOrderList } from '../api/order'

const router = useRouter()

const loading = ref(false)
const orders = ref([])
const activeOrders = ref(null)

// 需求 6.3: 获取订单列表
async function fetchOrderList() {
  loading.value = true
  try {
    const res = await getOrderList()
    orders.value = res.data || []
    // 默认展开第一个订单
    if (orders.value.length > 0) {
      activeOrders.value = orders.value[0].orderNumber
    }
  } catch (error) {
    console.error('获取订单列表失败:', error)
    orders.value = []
  } finally {
    loading.value = false
  }
}

// 去购物
function goShopping() {
  router.push('/mobile/list')
}

onMounted(() => {
  fetchOrderList()
})
</script>

<style scoped>
.order-list-container {
  max-width: 900px;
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

.order-content {
  margin-top: 20px;
}

.order-header {
  display: flex;
  align-items: center;
  gap: 15px;
  width: 100%;
}

.order-number {
  display: flex;
  align-items: center;
  gap: 5px;
  font-weight: bold;
  color: #303133;
}

.order-detail {
  padding: 15px;
}

.order-items {
  margin-top: 20px;
}

.order-items h4 {
  margin: 0 0 10px 0;
  color: #606266;
}

.order-mess {
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
}

.order-mess pre {
  margin: 0;
  white-space: pre-wrap;
  word-wrap: break-word;
  font-family: inherit;
  line-height: 1.6;
  color: #606266;
}

.empty-orders {
  padding: 60px 0;
}
</style>
