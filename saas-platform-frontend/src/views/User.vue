<template>
  <div class="user-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">获取用户基本信息 (SaaS2001)</span>
        <el-tag>GET /restful/services/user/info</el-tag>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px" class="form-container">
        <el-form-item label="访问令牌" prop="access_token">
          <el-input v-model="form.access_token" placeholder="访问令牌">
            <template #append>
              <el-button @click="getToken">从本地获取</el-button>
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="用户ID" prop="userid">
          <el-input v-model="form.userid" placeholder="用户ID" />
        </el-form-item>
        <el-form-item label="扩展字段" prop="expandkeys">
          <el-input v-model="form.expandkeys" placeholder="扩展key，多个用逗号分割（如：headphoto）" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">
            获取用户信息
          </el-button>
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
          用户从SaaS平台单点到应用系统，OAuth2鉴权成功后，调用此接口获取当前登陆用户基本信息
        </el-descriptions-item>
        <el-descriptions-item label="请求方法">GET</el-descriptions-item>
        <el-descriptions-item label="请求地址">~/restful/services/user/info</el-descriptions-item>
        <el-descriptions-item label="错误编码">
          <el-tag type="danger">501-access_token值错误</el-tag>
          <el-tag type="danger">502-access_token已失效</el-tag>
          <el-tag type="danger">503-未能找到用户</el-tag>
          <el-tag type="danger">504-token关联用户不匹配</el-tag>
        </el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { getUserInfo } from '@/api/saas'
import { ElMessage } from 'element-plus'

const formRef = ref()
const loading = ref(false)
const result = ref('')
const resultClass = ref('')

const form = ref({
  access_token: '',
  userid: '',
  expandkeys: ''
})

const rules = {
  access_token: [{ required: true, message: '请输入访问令牌', trigger: 'blur' }],
  userid: [{ required: true, message: '请输入用户ID', trigger: 'blur' }]
}

const getToken = () => {
  const token = localStorage.getItem('access_token')
  const uid = localStorage.getItem('uid')
  if (token) {
    form.value.access_token = token
    form.value.userid = uid || ''
  } else {
    ElMessage.warning('本地没有保存的token')
  }
}

const handleSubmit = async () => {
  await formRef.value.validate()
  
  loading.value = true
  result.value = ''
  
  try {
    const res = await getUserInfo(form.value)
    result.value = JSON.stringify(res, null, 2)
    resultClass.value = 'success'
  } catch (error) {
    result.value = JSON.stringify(error.response?.data || { error: error.message }, null, 2)
    resultClass.value = 'error'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.panel-title {
  font-weight: bold;
  margin-bottom: 10px;
}
</style>
