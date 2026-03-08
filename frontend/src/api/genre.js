import request from '@/utils/request'

// 获取类型列表
export function getGenreList () {
  return request({
    url: '/genres',
    method: 'get'
  })
}

// 获取类型详情
export function getGenreDetail (id) {
  return request({
    url: `/genres/${id}`,
    method: 'get'
  })
}

// 添加类型
export function addGenre (data) {
  return request({
    url: '/genres',
    method: 'post',
    data
  })
}

// 更新类型
export function updateGenre (id, data) {
  return request({
    url: `/genres/${id}`,
    method: 'put',
    data
  })
}

// 删除类型
export function deleteGenre (id) {
  return request({
    url: `/genres/${id}`,
    method: 'delete'
  })
}

