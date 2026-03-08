import request from '@/utils/request'

// 获取电影列表
export function getMovieList (params) {
  return request({
    url: '/movies',
    method: 'get',
    params
  })
}

// 获取电影详情
export function getMovieDetail (id) {
  return request({
    url: `/movies/${id}`,
    method: 'get'
  })
}

// 添加电影
export function addMovie (data) {
  return request({
    url: '/movies',
    method: 'post',
    data
  })
}

// 更新电影
export function updateMovie (id, data) {
  return request({
    url: `/movies/${id}`,
    method: 'put',
    data
  })
}

// 删除电影
export function deleteMovie (id) {
  return request({
    url: `/movies/${id}`,
    method: 'delete'
  })
}

// 搜索电影（复杂搜索）
export function searchMovies (data) {
  return request({
    url: '/movies/search',
    method: 'post',
    data
  })
}

// 获取热门电影
export function getTopRatedMovies () {
  return request({
    url: '/movies/top-rated',
    method: 'get'
  })
}

// 获取最新电影
export function getLatestMovies () {
  return request({
    url: '/movies/latest',
    method: 'get'
  })
}

// 上传图片
export function uploadImage (file) {
  const formData = new FormData()
  
  // 处理文件名：去除前后空格，如果为空则生成默认文件名
  let fileName = file.name ? file.name.trim() : ''
  if (!fileName) {
    const extension = file.type?.split('/')[1] || 'png'
    fileName = `image_${Date.now()}.${extension}`
  }
  
  // 确保参数名为 'file'（后端要求）
  // 如果原文件名有空格或为空，创建新的 File 对象
  let fileToUpload = file
  if (!file.name || file.name.trim() !== file.name || fileName !== file.name) {
    fileToUpload = new File([file], fileName, { type: file.type || 'image/png' })
    console.log('文件名已处理:', { 原始: file.name, 处理后: fileName })
  }
  
  // 使用 'file' 作为参数名（与后端 FileUploadController 匹配）
  formData.append('file', fileToUpload)
  
  console.log('FormData 参数:', {
    参数名: 'file',
    文件名: fileToUpload.name,
    文件大小: fileToUpload.size,
    文件类型: fileToUpload.type
  })
  
  return request({
    url: '/upload/image',
    method: 'post',
    data: formData
    // 注意：不要手动设置 Content-Type，让浏览器自动设置 multipart/form-data 和 boundary
    // axios 会自动处理 FormData 的 Content-Type
  })
}
