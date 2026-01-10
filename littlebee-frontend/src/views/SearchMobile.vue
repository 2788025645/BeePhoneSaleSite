<template>
  <div class="search-mobile-container">
    <div class="page-header">
      <h2>
        <el-icon><Search /></el-icon>
        查询手机
      </h2>
    </div>

    <!-- 需求 4.1: 搜索输入框 -->
    <div class="search-section">
      <el-input
        v-model="keyword"
        placeholder="请输入手机名称或型号"
        size="large"
        clearable
        @keyup.enter="handleSearch"
        @clear="handleClear"
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
        <template #append>
          <el-button type="primary" :loading="loading" @click="handleSearch">
            搜索
          </el-button>
        </template>
      </el-input>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="5" animated />
    </div>

    <!-- 搜索结果 -->
    <template v-else>
      <!-- 需求 4.1: 搜索结果列表 -->
      <div v-if="searchResults.length > 0" class="results-section">
        <p class="results-count">
          找到 <strong>{{ searchResults.length }}</strong> 个相关产品
        </p>
        <el-row :gutter="20">
          <el-col
            v-for="mobile in searchResults"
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

      <!-- 需求 4.2: 搜索结果为空时显示提示 -->
      <div v-else-if="hasSearched" class="empty-container">
        <el-empty description="未找到匹配的手机产品">
          <el-button type="primary" @click="handleClear">清空搜索</el-button>
        </el-empty>
      </div>

      <!-- 初始状态提示 -->
      <div v-else class="initial-state">
        <el-empty description="请输入关键词搜索手机" :image-size="120" />
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { searchMobiles, getMobileList } from '../api/mobile'
import MobileCard from '../components/MobileCard.vue'

const keyword = ref('')
const loading = ref(false)
const searchResults = ref([])
const hasSearched = ref(false)

// 需求 4.1, 4.3: 搜索手机
async function handleSearch() {
  hasSearched.value = true
  loading.value = true
  
  try {
    // 需求 4.3: 空白搜索条件返回所有手机
    if (!keyword.value.trim()) {
      const res = await getMobileList()
      searchResults.value = res.data || []
    } else {
      // 需求 4.1: 按名称或型号搜索
      const res = await searchMobiles(keyword.value.trim())
      searchResults.value = res.data || []
    }
  } catch (error) {
    console.error('搜索失败:', error)
    searchResults.value = []
  } finally {
    loading.value = false
  }
}

// 清空搜索
function handleClear() {
  keyword.value = ''
  searchResults.value = []
  hasSearched.value = false
}
</script>

<style scoped>
.search-mobile-container {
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

.search-section {
  max-width: 600px;
  margin: 0 auto 30px;
}

.loading-container {
  padding: 40px;
}

.results-section {
  margin-top: 20px;
}

.results-count {
  color: #606266;
  margin-bottom: 20px;
}

.results-section .el-col {
  margin-bottom: 20px;
}

.empty-container,
.initial-state {
  padding: 60px 0;
}
</style>
