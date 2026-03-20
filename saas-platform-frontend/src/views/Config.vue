<template>
  <div class="config-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">系统配置</span>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="150px" class="form-container">
        <el-divider>OAuth2配置</el-divider>
        <el-form-item label="客户端ID" prop="clientId">
          <el-input v-model="form.clientId" placeholder="消费方公钥（SaaS平台提供）" />
        </el-form-item>
        <el-form-item label="客户端密钥" prop="clientKey">
          <el-input v-model="form.clientKey" placeholder="消费方私钥（SaaS平台提供）" show-password />
        </el-form-item>
        <el-form-item label="授权回调地址" prop="redirectUri">
          <el-input v-model="form.redirectUri" placeholder="授权回调地址" />
        </el-form-item>

        <el-divider>加密配置</el-divider>
        <el-form-item label="AES密钥" prop="secret">
          <el-input v-model="form.secret" placeholder="AES加密秘钥（32位十六进制）" />
        </el-form-item>
        <el-form-item label="AES偏移量" prop="iv">
          <el-input v-model="form.iv" placeholder="AES偏移量（16位）" />
        </el-form-item>

        <el-divider>令牌配置</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="Token有效期">
              <el-input-number v-model="form.tokenExpire" :min="1" :max="24" />
              <span style="margin-left: 10px">小时</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="刷新Token有效期">
              <el-input-number v-model="form.refreshTokenExpire" :min="1" :max="365" />
              <span style="margin-left: 10px">天</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider>重试配置</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="重试次数">
              <el-input-number v-model="form.retryTimes" :min="1" :max="10" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重试间隔">
              <el-input-number v-model="form.retryInterval" :min="10" :max="300" />
              <span style="margin-left: 10px">秒</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="handleSave" :loading="loading">
            保存配置
          </el-button>
          <el-button @click="loadConfig">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="page-card">
      <div class="card-header">
        <span class="title">签名测试</span>
      </div>
      <el-form label-width="120px">
        <el-form-item label="客户端ID">
          <el-input v-model="signTest.clientId" />
        </el-form-item>
        <el-form-item label="客户端密钥">
          <el-input v-model="signTest.clientKey" />
        </el-form-item>
        <el-form-item label="时间戳">
          <el-input v-model="signTest.timestamp">
            <template #append>
              <el-button @click="signTest.timestamp = Date.now()">生成</el-button>
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="签名结果">
          <el-input v-model="signResult" readonly />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="generateSign">生成签名</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const formRef = ref()
const loading = ref(false)

const form = ref({
  clientId: '',
  clientKey: '',
  secret: '',
  iv: '',
  redirectUri: '',
  tokenExpire: 6,
  refreshTokenExpire: 90,
  retryTimes: 3,
  retryInterval: 60
})

const rules = {
  clientId: [{ required: true, message: '请输入客户端ID', trigger: 'blur' }],
  clientKey: [{ required: true, message: '请输入客户端密钥', trigger: 'blur' }]
}

const signTest = ref({
  clientId: '',
  clientKey: '',
  timestamp: ''
})

const signResult = ref('')

const loadConfig = () => {
  // 模拟加载配置
  form.value = {
    clientId: '123456',
    clientKey: '72ff7f4e-9b2e-4b33-8232-07cb0d08bbf3',
    secret: '1234567890abcdef1234567890abcdef',
    iv: '1234567890abcdef',
    redirectUri: 'https://your-app.com/saas/auth/callback',
    tokenExpire: 6,
    refreshTokenExpire: 90,
    retryTimes: 3,
    retryInterval: 60
  }
  
  signTest.value = {
    clientId: form.value.clientId,
    clientKey: form.value.clientKey,
    timestamp: ''
  }
}

const handleSave = async () => {
  await formRef.value.validate()
  loading.value = true
  
  try {
    // 模拟保存
    await new Promise(resolve => setTimeout(resolve, 1000))
    ElMessage.success('配置保存成功')
  } finally {
    loading.value = false
  }
}

// 简单的MD5签名生成（前端模拟）
const generateSign = () => {
  // 这里只是前端模拟，实际签名应该在后端进行
  const raw = `client_id=${signTest.value.clientId}client_key=${signTest.value.clientKey}timestamp=${signTest.value.timestamp}`
  // 模拟签名结果
  signResult.value = `SIGN_${Date.now().toString(16).toUpperCase()}`
  ElMessage.info('实际签名应通过MD5加密生成，此处仅为演示')
}

onMounted(() => {
  loadConfig()
})
</script>

<style scoped>
.form-container {
  max-width: 800px;
}
</style>
