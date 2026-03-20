import request from './request'

// OAuth2鉴权
export function oauth2Authorization(data) {
  return request({
    url: '/oauth2/authorization',
    method: 'post',
    params: data
  })
}

// 获取用户信息
export function getUserInfo(params) {
  return request({
    url: '/user/info',
    method: 'get',
    params
  })
}

// 企业业务开通与变更
export function handleEnterpriseBusiness(data) {
  return request({
    url: '/enterprise/business',
    method: 'post',
    data
  })
}

// 带宽包业务
export function handleBandwidthPackage(data) {
  return request({
    url: '/bandwidth/package',
    method: 'post',
    data
  })
}

// 成员业务开通
export function handleMemberBusiness(data) {
  return request({
    url: '/member/business',
    method: 'post',
    data
  })
}

// 成员业务状态变更
export function handleMemberStatusChange(data) {
  return request({
    url: '/member/status/change',
    method: 'post',
    data
  })
}

// 获取企业业务列表
export function getEnterpriseBusinessList(params) {
  return request({
    url: '/enterprise/list',
    method: 'get',
    params
  })
}

// 获取成员业务列表
export function getMemberBusinessList(params) {
  return request({
    url: '/member/list',
    method: 'get',
    params
  })
}

// 获取接口日志列表
export function getInterfaceLogs(params) {
  return request({
    url: '/logs/list',
    method: 'get',
    params
  })
}

// 获取系统配置
export function getConfig() {
  return request({
    url: '/config',
    method: 'get'
  })
}

// 更新系统配置
export function updateConfig(data) {
  return request({
    url: '/config',
    method: 'put',
    data
  })
}
