<template>
  <div class="login-container">
    <el-card class="login-card">
      <template #header>
        <div class="card-header">
          <el-icon><Key /></el-icon>
          <span>用户登录</span>
        </div>
      </template>

      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="80px"
        @submit.prevent="handleSubmit"
      >
        <!-- 需求 2.1: 用户名 -->
        <el-form-item label="用户名" prop="logname">
          <el-input
            v-model="form.logname"
            placeholder="请输入用户名"
            :prefix-icon="User"
            clearable
            @keyup.enter="handleSubmit"
          />
        </el-form-item>

        <!-- 需求 2.1: 密码 -->
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="请输入密码"
            :prefix-icon="Lock"
            show-password
            clearable
            @keyup.enter="handleSubmit"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" :loading="loading" @click="handleSubmit" style="width: 100%">
            登录
          </el-button>
        </el-form-item>
      </el-form>

      <div class="register-link">
        还没有账号？
        <router-link to="/register">立即注册</router-link>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Key, User, Lock } from '@element-plus/icons-vue'
import { login } from '../api/user'
import store from '../store'

const router = useRouter()
const route = useRoute()
const formRef = ref(null)
const loading = ref(false)

// 表单数据
const form = reactive({
  logname: '',
  password: ''
})

// 表单验证规则
const rules = {
  logname: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

// 提交登录
async function handleSubmit() {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    loading.value = true
    
    // 需求 2.1: 验证用户名和密码
    const res = await login({
      logname: form.logname,
      password: form.password
    })
    
    // 需求 2.1: 登录成功，保存用户信息
    store.setUser(res.data)
    ElMessage.success('登录成功')
    
    // 登录成功后跳转
    // 如果有重定向地址则跳转到该地址，否则跳转到主页
    const redirect = route.query.redirect || '/'
    router.push(redirect)
  } catch (error) {
    // 需求 2.2: 用户名或密码错误时提示
    // 错误信息由API拦截器处理
    console.error('登录失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 120px);
  padding: 20px;
}

.login-card {
  width: 100%;
  max-width: 400px;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: bold;
}

.register-link {
  text-align: center;
  margin-top: 20px;
  color: #909399;
}

.register-link a {
  color: #409eff;
  text-decoration: none;
}

.register-link a:hover {
  text-decoration: underline;
}
</style>
