<template>
  <el-card class="cart-item" shadow="never">
    <el-row :gutter="20" align="middle">
      <!-- 商品信息 -->
      <el-col :xs="24" :sm="12" :md="8">
        <div class="item-info">
          <h4 class="item-name" :title="item.goodsName">{{ item.goodsName }}</h4>
          <p class="item-id">商品ID: {{ item.goodsId }}</p>
        </div>
      </el-col>

      <!-- 单价 -->
      <el-col :xs="8" :sm="4" :md="4">
        <div class="item-price">
          <span class="label">单价</span>
          <span class="value">¥{{ formatPrice(item.goodsPrice) }}</span>
        </div>
      </el-col>

      <!-- 需求 5.2: 数量修改 -->
      <el-col :xs="8" :sm="4" :md="4">
        <div class="item-quantity">
          <span class="label">数量</span>
          <el-input-number
            v-model="quantity"
            :min="1"
            :max="99"
            size="small"
            @change="handleQuantityChange"
          />
        </div>
      </el-col>

      <!-- 小计 -->
      <el-col :xs="8" :sm="4" :md="4">
        <div class="item-subtotal">
          <span class="label">小计</span>
          <span class="value">¥{{ formatPrice(subtotal) }}</span>
        </div>
      </el-col>

      <!-- 需求 5.3: 删除按钮 -->
      <el-col :xs="24" :sm="4" :md="4">
        <div class="item-actions">
          <el-button
            type="danger"
            size="small"
            :loading="deleting"
            @click="handleDelete"
          >
            <el-icon><Delete /></el-icon>
            删除
          </el-button>
        </div>
      </el-col>
    </el-row>
  </el-card>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { Delete } from '@element-plus/icons-vue'

const props = defineProps({
  item: {
    type: Object,
    required: true
  },
  updating: {
    type: Boolean,
    default: false
  },
  deleting: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update', 'delete'])

// 本地数量状态
const quantity = ref(props.item.goodsAmount)

// 监听props变化同步本地状态
watch(() => props.item.goodsAmount, (newVal) => {
  quantity.value = newVal
})

// 计算小计
const subtotal = computed(() => {
  return props.item.goodsPrice * quantity.value
})

// 格式化价格
function formatPrice(price) {
  if (price === null || price === undefined) return '0.00'
  return Number(price).toFixed(2)
}

// 需求 5.2: 处理数量变更
function handleQuantityChange(newQuantity) {
  if (newQuantity !== props.item.goodsAmount) {
    emit('update', {
      goodsId: props.item.goodsId,
      goodsAmount: newQuantity
    })
  }
}

// 需求 5.3: 处理删除
function handleDelete() {
  emit('delete', props.item.goodsId)
}
</script>

<style scoped>
.cart-item {
  margin-bottom: 12px;
}

.item-info {
  padding: 10px 0;
}

.item-name {
  margin: 0 0 5px 0;
  font-size: 16px;
  color: #303133;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.item-id {
  margin: 0;
  font-size: 12px;
  color: #909399;
}

.item-price,
.item-quantity,
.item-subtotal {
  text-align: center;
  padding: 10px 0;
}

.label {
  display: block;
  font-size: 12px;
  color: #909399;
  margin-bottom: 5px;
}

.item-price .value {
  color: #606266;
}

.item-subtotal .value {
  color: #f56c6c;
  font-weight: bold;
  font-size: 16px;
}

.item-actions {
  text-align: center;
  padding: 10px 0;
}

@media (max-width: 768px) {
  .item-price,
  .item-quantity,
  .item-subtotal {
    text-align: left;
    display: flex;
    align-items: center;
    gap: 10px;
  }
  
  .label {
    display: inline;
    margin-bottom: 0;
  }
  
  .item-actions {
    text-align: right;
    margin-top: 10px;
  }
}
</style>
