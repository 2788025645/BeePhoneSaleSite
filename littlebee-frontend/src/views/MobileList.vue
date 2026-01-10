<template>
  <div class="mobile-list-container">
    <div class="page-header">
      <h2>
        <el-icon><Cellphone /></el-icon>
        浏览手机
      </h2>
    </div>

    <!-- 需求 3.2: 分类筛选 -->
    <div class="filter-section">
      <el-radio-group v-model="selectedClassify" @change="handleClassifyChange">
        <el-radio-button :value="0">全部</el-radio-button>
        <el-radio-button
          v-for="classify in classifyList"
          :key="classify.id"
          :value="classify.id"
        >
          {{ classify.name }}
        </el-radio-button>
      </el-radio-group>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="5" animated />
    </div>

    <!-- 需求 3.1: 手机产品列表 -->
    <div v-else-if="mobileList.length > 0" class="mobile-grid">
      <el-row :gutter="20">
        <el-col
          v-for="mobile in mobileList"
          :key="mobile.mobileVersion"
          :xs="24"
          :sm="12"
          :md="8"
          :lg="6"
        >
          <MobileCard :mobile="mobile" />
        </el-col>
      </el-row>
    </div>

    <!-- 空状态 -->
    <div v-else class="empty-container">
      <el-empty description="暂无手机产品" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Cellphone } from '@element-plus/icons-vue'
import { getClassifyList, getMobileList, getMobilesByClassify } from '../api/mobile'
import MobileCard from '../components/MobileCard.vue'

const loading = ref(false)
const classifyList = ref([])
const mobileList = ref([])
const selectedClassify = ref(0)

// 获取分类列表
async function fetchClassifyList() {
  try {
    const res = await getClassifyList()
    classifyList.value = res.data || []
  } catch (error) {
    console.error('获取分类列表失败:', error)
  }
}

// 需求 3.1: 获取所有手机列表
async function fetchMobileList() {
  loading.value = true
  try {
    const res = await getMobileList()
    mobileList.value = res.data || []
  } catch (error) {
    console.error('获取手机列表失败:', error)
    mobileList.value = []
  } finally {
    loading.value = false
  }
}

// 需求 3.2: 按分类获取手机列表
async function fetchMobilesByClassify(classifyId) {
  loading.value = true
  try {
    const res = await getMobilesByClassify(classifyId)
    mobileList.value = res.data || []
  } catch (error) {
    console.error('获取分类手机列表失败:', error)
    mobileList.value = []
  } finally {
    loading.value = false
  }
}

// 处理分类切换
function handleClassifyChange(classifyId) {
  if (classifyId === 0) {
    fetchMobileList()
  } else {
    fetchMobilesByClassify(classifyId)
  }
}

onMounted(() => {
  fetchClassifyList()
  fetchMobileList()
})
</script>

<style scoped>
.mobile-list-container {
  max-width: 1400px;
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

.filter-section {
  margin-bottom: 24px;
  padding: 16px;
  background-color: #f5f7fa;
  border-radius: 8px;
}

.loading-container {
  padding: 40px;
}

.mobile-grid {
  margin-top: 20px;
}

.mobile-grid .el-col {
  margin-bottom: 20px;
}

.empty-container {
  padding: 60px 0;
}
</style>
