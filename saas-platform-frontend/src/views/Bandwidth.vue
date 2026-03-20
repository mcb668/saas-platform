<template>
  <div class="bandwidth-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">带宽包业务 (SaaS0002)</span>
        <el-tag>POST /restful/services/bandwidth/package</el-tag>
      </div>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="申请单号" prop="applyno">
              <el-input v-model="form.applyno" placeholder="申请单号">
                <template #append>
                  <el-button @click="generateApplyNo">生成</el-button>
                </template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单编码" prop="ecordercode">
              <el-input v-model="form.ecordercode" placeholder="企业应用订单编码" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="操作类型" prop="opttype">
              <el-select v-model="form.opttype" placeholder="操作类型">
                <el-option label="开通" :value="0" />
                <el-option label="变更" :value="1" />
                <el-option label="注销" :value="2" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="企业ID" prop="custid">
              <el-input v-model.number="form.custid" placeholder="企业ID" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="企业编码" prop="custcode">
              <el-input v-model="form.custcode" placeholder="企业编码" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="产品编码" prop="productcode">
              <el-input v-model="form.productcode" placeholder="产品编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生效时间">
              <el-date-picker
                v-model="form.effecttime"
                type="datetime"
                placeholder="选择生效时间"
                value-format="x"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">
            提交业务请求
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
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { handleBandwidthPackage } from '@/api/saas'
import { ElMessage } from 'element-plus'

const formRef = ref()
const loading = ref(false)
const result = ref('')
const resultClass = ref('')

const form = ref({
  applyno: '',
  ecordercode: '',
  opttype: 0,
  custid: null,
  custcode: '',
  productcode: '',
  operatime: Date.now(),
  effecttime: Date.now()
})

const rules = {
  applyno: [{ required: true, message: '请输入申请单号', trigger: 'blur' }],
  custid: [{ required: true, message: '请输入企业ID', trigger: 'blur' }],
  custcode: [{ required: true, message: '请输入企业编码', trigger: 'blur' }],
  productcode: [{ required: true, message: '请输入产品编码', trigger: 'blur' }]
}

const generateApplyNo = () => {
  form.value.applyno = 'CIDC-BW-' + Date.now() + '-' + Math.random().toString(36).substr(2, 8)
}

const handleSubmit = async () => {
  await formRef.value.validate()
  
  loading.value = true
  result.value = ''
  
  try {
    const data = {
      ...form.value,
      operatime: Date.now()
    }
    const res = await handleBandwidthPackage(data)
    result.value = JSON.stringify(res, null, 2)
    resultClass.value = 'success'
    ElMessage.success('业务处理成功')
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
