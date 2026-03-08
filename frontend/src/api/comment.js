import request from '@/utils/request'

// 获取电影评论列表
export function getMovieComments (movieId, params) {
  return request({
    url: `/comments/movie/${movieId}`,
    method: 'get',
    params
  })
}

// 获取所有评论（管理用）
export function getAllComments (params) {
  return request({
    url: '/comments',
    method: 'get',
    params
  })
}

// 删除评论
export function deleteComment (id) {
  return request({
    url: `/comments/${id}`,
    method: 'delete'
  })
}

// 获取评论详情
export function getCommentDetail (id) {
  return request({
    url: `/comments/${id}`,
    method: 'get'
  })
}

