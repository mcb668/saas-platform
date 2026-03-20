import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    component: () => import('@/views/Layout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'oauth',
        name: 'OAuth',
        component: () => import('@/views/OAuth.vue'),
        meta: { title: 'OAuth鉴权' }
      },
      {
        path: 'user',
        name: 'User',
        component: () => import('@/views/User.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'enterprise',
        name: 'Enterprise',
        component: () => import('@/views/Enterprise.vue'),
        meta: { title: '企业业务' }
      },
      {
        path: 'bandwidth',
        name: 'Bandwidth',
        component: () => import('@/views/Bandwidth.vue'),
        meta: { title: '带宽包管理' }
      },
      {
        path: 'member',
        name: 'Member',
        component: () => import('@/views/Member.vue'),
        meta: { title: '成员业务' }
      },
      {
        path: 'logs',
        name: 'Logs',
        component: () => import('@/views/Logs.vue'),
        meta: { title: '接口日志' }
      },
      {
        path: 'config',
        name: 'Config',
        component: () => import('@/views/Config.vue'),
        meta: { title: '系统配置' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
