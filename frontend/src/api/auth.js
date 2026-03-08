import request from '@/utils/request'

// 用户注册
export function register(data) {
  return request({
    url: '/users/register',
    method: 'post',
    data
  })
}

// 登录
export function login(data) {
  return request({
    url: '/users/login',
    method: 'post',
    data
  })
}

// 获取用户信息（通过用户ID）
export function getUserInfo(userId) {
  return request({
    url: `/users/${userId}`,
    method: 'get'
  })
}

// 获取用户个人信息（不包含密码）
export function getUserProfile(userId) {
  return request({
    url: `/users/${userId}/profile`,
    method: 'get'
  })
}
