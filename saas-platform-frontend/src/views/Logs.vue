<template>
  <div class="logs-page">
    <div class="page-card">
      <div class="card-header">
        <span class="title">接口日志</span>
        <el-button type="primary" @click="loadLogs">
          <el-icon><Refresh /></el-icon>
          刷新
        </el-button>
      </div>

      <el-table :data="logs" border style="width: 100%">
        <el-table-column prop="interfaceCode" label="接口编码" width="120" />
        <el-table-column prop="requestMethod" label="方法" width="80">
          <template #default="{ row }">
            <el-tag :type="row.requestMethod === 'POST' ? 'success' : 'primary'" size="small">
              {{ row.requestMethod }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="httpStatus" label="HTTP状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.httpStatus === 200 ? 'success' : 'danger'" size="small">
              {{ row.httpStatus }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="handleTime" label="耗时(ms)" width="100" />
        <el-table-column prop="createTime" label="请求时间" width="180" />
        <el-table-column prop="errorMsg" label="错误信息" show-overflow-tooltip />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="showDetail(row)">
              详情
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="page"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next"
        style="margin-top: 20px; justify-content: flex-end"
        @size-change="loadLogs"
        @current-change="loadLogs"
      />
    </div>

    <!-- 详情弹窗 -->
    <el-dialog v-model="detailVisible" title="接口详情" width="70%">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="接口编码">{{ currentLog.interfaceCode }}</el-descriptions-item>
        <el-descriptions-item label="请求方法">{{ currentLog.requestMethod }}</el-descriptions-item>
        <el-descriptions-item label="请求地址">{{ currentLog.requestUrl }}</el-descriptions-item>
        <el-descriptions-item label="HTTP状态">{{ currentLog.httpStatus }}</el-descriptions-item>
        <el-descriptions-item label="处理耗时">{{ currentLog.handleTime }}ms</el-descriptions-item>
        <el-descriptions-item label="请求时间">{{ currentLog.createTime }}</el-descriptions-item>
      </el-descriptions>
      <el-divider>请求报文</el-divider>
      <pre class="code-block">{{ currentLog.requestBody || '无' }}</pre>
      <el-divider>响应报文</el-divider>
      <pre class="code-block">{{ currentLog.responseBody || '无' }}</pre>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const logs = ref([])
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const detailVisible = ref(false)
const currentLog = ref({})

const loadLogs = () => {
  // 模拟数据
  logs.value = [
    {
      id: 1,
      interfaceCode: 'SaaS1001',
      requestMethod: 'POST',
      requestUrl: '/restful/services/oauth2/authorization',
      httpStatus: 200,
      handleTime: 156,
      createTime: '2024-01-15 10:30:00',
      requestBody: JSON.stringify({ grant_type: 'authorization_code', client_id: '123456' }, null, 2),
      responseBody: JSON.stringify({ access_token: 'xxx', uid: 1001 }, null, 2),
      errorMsg: ''
    },
    {
      id: 2,
      interfaceCode: 'SaaS2001',
      requestMethod: 'GET',
      requestUrl: '/restful/services/user/info',
      httpStatus: 200,
      handleTime: 89,
      createTime: '2024-01-15 10:31:00',
      requestBody: '',
      responseBody: JSON.stringify({ userid: 1001, username: 'test' }, null, 2),
      errorMsg: ''
    },
    {
      id: 3,
      interfaceCode: 'SaaS0001',
      requestMethod: 'POST',
      requestUrl: '/restful/services/enterprise/business',
      httpStatus: 200,
      handleTime: 234,
      createTime: '2024-01-15 10:35:00',
      requestBody: JSON.stringify({ applyno: 'CIDC-O-xxx', opttype: 0 }, null, 2),
      responseBody: JSON.stringify({ applyno: 'CIDC-O-xxx', authorizecode: 'xxx' }, null, 2),
      errorMsg: ''
    }
  ]
  total.value = 3
}

const showDetail = (row) => {
  currentLog.value = row
  detailVisible.value = true
}

onMounted(() => {
  loadLogs()
})
</script>

<style scoped>
.code-block {
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  max-height: 300px;
  overflow: auto;
  font-family: 'Consolas', monospace;
  font-size: 13px;
  white-space: pre-wrap;
  word-break: break-all;
}
</style>
