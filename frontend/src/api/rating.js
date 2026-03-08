import request from '@/utils/request'

// 获取评分统计
export function getRatingStats (movieId) {
  return request({
    url: `/ratings/stats${movieId ? `?movieId=${movieId}` : ''}`,
    method: 'get'
  })
}

// 获取用户评分记录
export function getUserRatings (userId) {
  return request({
    url: `/ratings/user/${userId}`,
    method: 'get'
  })
}

// 获取电影评分分布
export function getRatingDistribution (movieId) {
  return request({
    url: `/ratings/distribution/${movieId}`,
    method: 'get'
  })
}

