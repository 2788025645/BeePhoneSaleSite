<template>
  <el-card class="mobile-card" shadow="hover" @click="handleClick">
    <div class="mobile-image">
      <el-image
        :src="imageUrl"
        fit="contain"
        :alt="mobile.mobileName"
      >
        <template #error>
          <div class="image-placeholder">
            <el-icon><Picture /></el-icon>
          </div>
        </template>
      </el-image>
    </div>
    <div class="mobile-info">
      <h3 class="mobile-name" :title="mobile.mobileName">{{ mobile.mobileName }}</h3>
      <p class="mobile-version">型号: {{ mobile.mobileVersion }}</p>
      <p class="mobile-made">厂家: {{ mobile.mobileMade }}</p>
      <p class="mobile-price">
        <span class="price-symbol">¥</span>
        <span class="price-value">{{ formatPrice(mobile.mobilePrice) }}</span>
      </p>
    </div>
  </el-card>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { Picture } from '@element-plus/icons-vue'

const props = defineProps({
  mobile: {
    type: Object,
    required: true
  }
})

const router = useRouter()

// 计算图片URL
const imageUrl = computed(() => {
  if (props.mobile.mobilePic) {
    // 如果是完整URL则直接使用，否则拼接基础路径
    if (props.mobile.mobilePic.startsWith('http')) {
      return props.mobile.mobilePic
    }
    return `/api/images/${props.mobile.mobilePic}`
  }
  return ''
})

// 格式化价格
function formatPrice(price) {
  if (price === null || price === undefined) return '0.00'
  return Number(price).toFixed(2)
}

// 需求 3.3: 点击手机产品显示详细配置信息
function handleClick() {
  router.push(`/mobile/${props.mobile.mobileVersion}`)
}
</script>

<style scoped>
.mobile-card {
  cursor: pointer;
  transition: transform 0.3s;
  height: 100%;
}

.mobile-card:hover {
  transform: translateY(-5px);
}

.mobile-image {
  height: 180px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 12px;
}

.mobile-image .el-image {
  width: 100%;
  height: 100%;
}

.image-placeholder {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 100%;
  color: #c0c4cc;
  font-size: 48px;
}

.mobile-info {
  text-align: left;
}

.mobile-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
  margin: 0 0 8px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.mobile-version,
.mobile-made {
  font-size: 13px;
  color: #909399;
  margin: 4px 0;
}

.mobile-price {
  margin-top: 10px;
  color: #f56c6c;
}

.price-symbol {
  font-size: 14px;
}

.price-value {
  font-size: 20px;
  font-weight: bold;
}
</style>
