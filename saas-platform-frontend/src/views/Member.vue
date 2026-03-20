<template>
  <div class="member-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">成员业务开通 (SaaS0003)</span>
        <el-tag>POST /restful/services/member/business</el-tag>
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
        </el-row>

        <el-divider>成员列表</el-divider>

        <el-table :data="form.members" border style="width: 100%">
          <el-table-column prop="userid" label="用户ID" width="120">
            <template #default="{ row }">
              <el-input v-model.number="row.userid" size="small" />
            </template>
          </el-table-column>
          <el-table-column prop="username" label="用户名" width="150">
            <template #default="{ row }">
              <el-input v-model="row.username" size="small" />
            </template>
          </el-table-column>
          <el-table-column prop="begintime" label="开始时间" width="180">
            <template #default="{ row }">
              <el-date-picker
                v-model="row.begintime"
                type="datetime"
                size="small"
                value-format="x"
              />
            </template>
          </el-table-column>
          <el-table-column prop="endtime" label="结束时间" width="180">
            <template #default="{ row }">
              <el-date-picker
                v-model="row.endtime"
                type="datetime"
                size="small"
                value-format="x"
              />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100">
            <template #default="{ $index }">
              <el-button type="danger" size="small" @click="removeMember($index)">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <el-button type="primary" plain style="margin-top: 10px" @click="addMember">
          + 添加成员
        </el-button>

        <el-form-item style="margin-top: 20px">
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
import { handleMemberBusiness } from '@/api/saas'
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
  members: []
})

const rules = {
  applyno: [{ required: true, message: '请输入申请单号', trigger: 'blur' }],
  custid: [{ required: true, message: '请输入企业ID', trigger: 'blur' }],
  custcode: [{ required: true, message: '请输入企业编码', trigger: 'blur' }],
  productcode: [{ required: true, message: '请输入产品编码', trigger: 'blur' }]
}

const generateApplyNo = () => {
  form.value.applyno = 'CIDC-MB-' + Date.now() + '-' + Math.random().toString(36).substr(2, 8)
}

const addMember = () => {
  form.value.members.push({
    userid: null,
    username: '',
    begintime: Date.now(),
    endtime: Date.now() + 180 * 24 * 60 * 60 * 1000,
    services: []
  })
}

const removeMember = (index) => {
  form.value.members.splice(index, 1)
}

const handleSubmit = async () => {
  await formRef.value.validate()
  
  if (form.value.members.length === 0) {
    ElMessage.warning('请添加至少一个成员')
    return
  }
  
  loading.value = true
  result.value = ''
  
  try {
    const res = await handleMemberBusiness(form.value)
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
  form.value.members = []
  result.value = ''
}
</script>

<style scoped>
.panel-title {
  font-weight: bold;
  margin-bottom: 10px;
}
</style>
