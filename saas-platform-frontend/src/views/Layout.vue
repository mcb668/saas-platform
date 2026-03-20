<template>
  <div class="layout-container">
    <!-- 侧边栏 -->
    <div class="sidebar">
      <div class="logo">
        SaaS管理平台
      </div>
      <el-menu
        :default-active="activeMenu"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
        router
      >
        <el-menu-item index="/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/oauth">
          <el-icon><Key /></el-icon>
          <span>OAuth鉴权</span>
        </el-menu-item>
        <el-menu-item index="/user">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>
        <el-menu-item index="/enterprise">
          <el-icon><OfficeBuilding /></el-icon>
          <span>企业业务</span>
        </el-menu-item>
        <el-menu-item index="/bandwidth">
          <el-icon><Connection /></el-icon>
          <span>带宽包管理</span>
        </el-menu-item>
        <el-menu-item index="/member">
          <el-icon><UserFilled /></el-icon>
          <span>成员业务</span>
        </el-menu-item>
        <el-menu-item index="/logs">
          <el-icon><Document /></el-icon>
          <span>接口日志</span>
        </el-menu-item>
        <el-menu-item index="/config">
          <el-icon><Setting /></el-icon>
          <span>系统配置</span>
        </el-menu-item>
      </el-menu>
    </div>

    <!-- 主内容区 -->
    <div class="main-container">
      <div class="header">
        <el-breadcrumb separator="/" class="breadcrumb">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>{{ currentTitle }}</el-breadcrumb-item>
        </el-breadcrumb>
        <div class="user-info">
          <el-icon><User /></el-icon>
          <span>{{ username || '未登录' }}</span>
          <el-button type="text" @click="handleLogout">退出</el-button>
        </div>
      </div>
      <div class="main-content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()

const activeMenu = computed(() => route.path)
const currentTitle = computed(() => route.meta.title || '')
const username = computed(() => localStorage.getItem('username'))

const handleLogout = () => {
  localStorage.removeItem('access_token')
  localStorage.removeItem('username')
  location.reload()
}
</script>
