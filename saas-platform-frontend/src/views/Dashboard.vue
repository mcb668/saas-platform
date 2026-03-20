<template>
  <div class="dashboard">
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-value">{{ stats.totalBusiness }}</div>
        <div class="stat-label">企业业务总数</div>
      </div>
      <div class="stat-card success">
        <div class="stat-value">{{ stats.successBusiness }}</div>
        <div class="stat-label">成功业务数</div>
      </div>
      <div class="stat-card warning">
        <div class="stat-value">{{ stats.totalMember }}</div>
        <div class="stat-label">成员业务数</div>
      </div>
      <div class="stat-card info">
        <div class="stat-value">{{ stats.totalLogs }}</div>
        <div class="stat-label">接口调用次数</div>
      </div>
    </div>

    <div class="page-card">
      <div class="card-header">
        <span class="title">快速操作</span>
      </div>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card shadow="hover" class="action-card" @click="$router.push('/oauth')">
            <el-icon :size="40" color="#409EFF"><Key /></el-icon>
            <div class="action-title">OAuth鉴权</div>
            <div class="action-desc">单点登录鉴权测试</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="action-card" @click="$router.push('/enterprise')">
            <el-icon :size="40" color="#67C23A"><OfficeBuilding /></el-icon>
            <div class="action-title">企业业务</div>
            <div class="action-desc">开通与变更管理</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="action-card" @click="$router.push('/member')">
            <el-icon :size="40" color="#E6A23C"><UserFilled /></el-icon>
            <div class="action-title">成员业务</div>
            <div class="action-desc">成员开通管理</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="action-card" @click="$router.push('/logs')">
            <el-icon :size="40" color="#909399"><Document /></el-icon>
            <div class="action-title">接口日志</div>
            <div class="action-desc">查看调用记录</div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <div class="page-card">
      <div class="card-header">
        <span class="title">系统信息</span>
      </div>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="系统名称">SaaS应用管理平台对接系统</el-descriptions-item>
        <el-descriptions-item label="版本号">v1.0.0</el-descriptions-item>
        <el-descriptions-item label="技术栈">
          <el-tag>Vue 3</el-tag>
          <el-tag type="success">Element Plus</el-tag>
          <el-tag type="warning">Spring Boot 3</el-tag>
          <el-tag type="info">MyBatis Plus</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="接口支持">
          <el-tag>SaaS1001</el-tag>
          <el-tag>SaaS2001</el-tag>
          <el-tag>SaaS0001</el-tag>
          <el-tag>SaaS0002</el-tag>
          <el-tag>SaaS0003</el-tag>
          <el-tag>SaaS0004</el-tag>
        </el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const stats = ref({
  totalBusiness: 0,
  successBusiness: 0,
  totalMember: 0,
  totalLogs: 0
})

onMounted(() => {
  // 模拟数据
  stats.value = {
    totalBusiness: 156,
    successBusiness: 142,
    totalMember: 89,
    totalLogs: 1024
  }
})
</script>

<style scoped>
.action-card {
  text-align: center;
  padding: 20px;
  cursor: pointer;
  transition: transform 0.3s;
}

.action-card:hover {
  transform: translateY(-5px);
}

.action-title {
  font-size: 16px;
  font-weight: bold;
  margin-top: 15px;
  color: #333;
}

.action-desc {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}
</style>
