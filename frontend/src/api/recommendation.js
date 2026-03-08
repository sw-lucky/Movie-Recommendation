import request from '@/utils/request'

// 获取推荐列表
export function getRecommendationList (params) {
  return request({
    url: '/recommendations',
    method: 'get',
    params
  })
}

// 获取推荐详情
export function getRecommendationDetail (id) {
  return request({
    url: `/recommendations/${id}`,
    method: 'get'
  })
}

// 创建推荐
export function createRecommendation (data) {
  return request({
    url: '/recommendations',
    method: 'post',
    data
  })
}

// 更新推荐
export function updateRecommendation (id, data) {
  return request({
    url: `/recommendations/${id}`,
    method: 'put',
    data
  })
}

// 删除推荐
export function deleteRecommendation (id) {
  return request({
    url: `/recommendations/${id}`,
    method: 'delete'
  })
}

// 获取推荐统计
export function getRecommendationStats () {
  return request({
    url: '/recommendations/stats',
    method: 'get'
  })
}

