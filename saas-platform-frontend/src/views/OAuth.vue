<template>
  <div class="oauth-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">OAuth2单点鉴权 (SaaS1001)</span>
        <el-tag>POST /restful/services/oauth2/authorization</el-tag>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px" class="form-container">
        <el-form-item label="鉴权类型" prop="grant_type">
          <el-input v-model="form.grant_type" placeholder="authorization_code" />
        </el-form-item>
        <el-form-item label="客户端ID" prop="client_id">
          <el-input v-model="form.client_id" placeholder="消费方公钥" />
        </el-form-item>
        <el-form-item label="作用域" prop="scope">
          <el-input v-model="form.scope" placeholder="保留参数（可选）" />
        </el-form-item>
        <el-form-item label="回调地址" prop="redirect_uri">
          <el-input v-model="form.redirect_uri" placeholder="授权回调地址（可选）" />
        </el-form-item>
        <el-form-item label="授权码" prop="code">
          <el-input v-model="form.code" placeholder="用户授权码">
            <template #append>
              <el-button @click="generateCode">生成</el-button>
            </template>
          </el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">
            发起鉴权请求
          </el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>

      <div class="api-test-panel" v-if="result">
        <div class="panel-title">响应结果</div>
        <div class="api-result" :class="resultClass">
          <pre>{{ result }}</pre>
        </div>
      </div>
    </div>

    <div class="page-card">
      <div class="card-header">
        <span class="title">接口说明</span>
      </div>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="接口功能">
          用户在SaaS平台登陆后，根据用户的应用授权管理关系，用户可以直接单点使用应用
        </el-descriptions-item>
        <el-descriptions-item label="请求方法">POST</el-descriptions-item>
        <el-descriptions-item label="请求地址">~/restful/services/oauth2/authorization</el-descriptions-item>
        <el-descriptions-item label="错误编码">
          <el-tag>500-服务方未定义异常</el-tag>
          <el-tag type="danger">501-grant_type值错误</el-tag>
          <el-tag type="danger">502-client_id值错误</el-tag>
          <el-tag type="danger">505-code值错误</el-tag>
          <el-tag type="danger">506-code已失效</el-tag>
        </el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { oauth2Authorization } from '@/api/saas'
import { ElMessage } from 'element-plus'

const formRef = ref()
const loading = ref(false)
const result = ref('')
const resultClass = ref('')

const form = ref({
  grant_type: 'authorization_code',
  client_id: '123456',
  scope: '',
  redirect_uri: '',
  code: ''
})

const rules = {
  grant_type: [{ required: true, message: '请输入鉴权类型', trigger: 'blur' }],
  client_id: [{ required: true, message: '请输入客户端ID', trigger: 'blur' }],
  code: [{ required: true, message: '请输入授权码', trigger: 'blur' }]
}

const generateCode = () => {
  form.value.code = 'code_' + Date.now() + '_' + Math.random().toString(36).substr(2, 9)
}

const handleSubmit = async () => {
  await formRef.value.validate()
  
  loading.value = true
  result.value = ''
  
  try {
    const res = await oauth2Authorization(form.value)
    result.value = JSON.stringify(res, null, 2)
    resultClass.value = 'success'
    
    // 保存token到localStorage
    if (res.data) {
      localStorage.setItem('access_token', res.data.access_token || '')
      localStorage.setItem('refresh_token', res.data.refresh_token || '')
      localStorage.setItem('username', res.data.username || '')
      localStorage.setItem('uid', res.data.uid || '')
      ElMessage.success('鉴权成功，Token已保存')
    }
  } catch (error) {
    result.value = JSON.stringify(error.response?.data || { error: error.message }, null, 2)
    resultClass.value = 'error'
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  formRef.value.resetFields()
  result.value = ''
}
</script>

<style scoped>
.panel-title {
  font-weight: bold;
  margin-bottom: 10px;
}
</style>
