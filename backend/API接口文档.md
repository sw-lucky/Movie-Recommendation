# 电影推荐系统API接口文档

## 基础信息
- **基础URL**: `http://localhost:10000`
- **Content-Type**: `application/json`
- **跨域支持**: 已启用

## 认证方式
使用JWT Token进行认证，在请求头中添加：
```
Authorization: Bearer <token>
```

---

## 用户相关接口

### 1. 用户注册
**接口地址**: `POST /api/users/register`

**请求参数**:
```json
{
  "username": "用户名",      // 【必填】不能为空，长度至少 1 位
  "password": "密码",        // 【必填】长度不少于 6 位
  "email": "邮箱",           // 【选填】需符合邮箱格式，不重复
  "phone": "手机号"          // 【选填】需符合手机号格式，不重复
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "注册成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": "13800138000",
    "avatar": "/default.png",
    "gender": 0,
    "status": 1,
    "createTime": "2026-03-01T01:23:00",
    "updateTime": "2026-03-01T01:23:00"
  }
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "错误信息"
}
```
常见错误信息：
- "用户名不能为空"
- "密码长度不能少于6位"
- "用户名已存在"
- "邮箱已被注册"
- "手机号已被注册"

---

### 2. 用户登录
**接口地址**: `POST /api/users/login`

**请求参数**:
```json
{
  "identifier": "登录标识",  // 【必填】可以是用户名、邮箱或手机号
  "password": "密码"         // 【必填】不能为空
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9.xxxxx",  // JWT令牌
    "userId": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": "13800138000",
    "avatar": "/default.png"
  }
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户名或密码错误"
}
```

---

### 3. 获取用户信息
**接口地址**: `GET /api/users/{id}`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": "13800138000",
    "avatar": "/default.png",
    "gender": 0,
    "status": 1,
    "createTime": "2026-03-01T01:23:00",
    "updateTime": "2026-03-01T01:23:00"
  }
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户不存在"
}
```

---

### 4. 更新用户信息
**接口地址**: `PUT /api/users/{id}`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "username": "新用户名",
  "email": "新邮箱",
  "phone": "新手机号",
  "avatar": "头像URL",
  "gender": 1,              // 0未知, 1男, 2女
  "birthday": "1990-01-01"  // 生日格式
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "更新成功",
  "data": {
    "id": 1,
    "username": "updateduser",
    "email": "updated@example.com",
    // ... 其他字段
  }
}
```

### 5. 修改用户密码
**接口地址**: `POST /api/users/{id}/change-password`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "oldPassword": "旧密码",     // 【必填】不能为空
  "newPassword": "新密码"      // 【必填】长度不少于 6 位，不能为空
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "密码修改成功"
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "旧密码错误或用户不存在"
}
```
常见错误信息：
- "旧密码不能为空"
- "新密码不能为空"
- "新密码长度不能少于 6 位"
- "旧密码错误或用户不存在"

---

### 6. 获取个人信息（不包含密码）
**接口地址**: `GET /api/users/{id}/profile`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": "13800138000",
    "avatar": "/default.png",
    "gender": 1,              // 0 未知，1 男，2 女
    "birthday": "1990-01-01",
    "createTime": "2026-03-01T01:23:00"
  }
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户不存在"
}
```

---

### 7. 更新个人信息
**接口地址**: `PUT /api/users/{id}/profile`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "email": "新邮箱",           // 【选填】需符合邮箱格式，不被其他用户使用
  "phone": "新手机号",          // 【选填】需符合手机号格式，不被其他用户使用
  "avatar": "新头像 URL",       // 【选填】头像图片 URL
  "gender": 1,                // 【选填】0 未知，1 男，2 女
  "birthday": "1990-01-01"    // 【选填】生日日期，格式：yyyy-MM-dd
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "更新成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "updated@example.com",
    "phone": "13800138000",
    "avatar": "/new-avatar.png",
    "gender": 1,
    "birthday": "1990-01-01",
    "createTime": "2026-03-01T01:23:00"
  }
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "错误信息"
}
```
常见错误信息：
- "用户不存在"
- "邮箱已被使用"
- "手机号已被使用"

---

### 8. 获取用户的评分历史
**接口地址**: `GET /api/users/{id}/ratings`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "score": 5,              // 1-5 星评分
      "createTime": "2026-03-01T01:23:00",
      "updateTime": "2026-03-01T01:23:00"
    },
    {
      "id": 2,
      "userId": 1,
      "movieId": 2,
      "score": 4,
      "createTime": "2026-03-02T10:30:00",
      "updateTime": "2026-03-02T10:30:00"
    }
  ]
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户不存在"
}
```

---

### 9. 获取用户的评论历史
**接口地址**: `GET /api/users/{id}/comments`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "content": "这是一条测试评论",
      "likeCount": 5,
      "status": 1,             // 1 正常，0 删除
      "createTime": "2026-03-01T01:23:00",
      "updateTime": "2026-03-01T01:23:00"
    },
    {
      "id": 2,
      "userId": 1,
      "movieId": 2,
      "content": "电影很好看",
      "likeCount": 10,
      "status": 1,
      "createTime": "2026-03-02T10:30:00",
      "updateTime": "2026-03-02T10:30:00"
    }
  ]
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户不存在"
}
```

---

### 10. 获取用户的收藏列表
**接口地址**: `GET /api/users/{id}/favorites`

**路径参数**:
- `id`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "createTime": "2026-03-01T01:23:00"
    },
    {
      "id": 2,
      "userId": 1,
      "movieId": 2,
      "createTime": "2026-03-02T10:30:00"
    }
  ]
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "用户不存在"
}
```

---

## 文件上传相关接口

### 1. 上传图片（表单方式）
**接口地址**: `POST /api/upload/image`

**请求参数**: `multipart/form-data`
- `file`: 【必填】图片文件（MultipartFile）
  - 类型：image/jpeg, image/png, image/gif 等
  - 大小：不超过 5MB

**成功响应**:
```json
{
  "success": true,
  "message": "上传成功",
  "data": "http://localhost:10000/api/images/20260308_xxxxxxxx.png"
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "错误信息"
}
```
常见错误信息：
- "上传文件不能为空"
- "只能上传图片文件"
- "图片大小不能超过 5MB"
- "上传失败：xxx"

---

### 2. 上传图片（Base64 方式）
**接口地址**: `POST /api/upload/image/base64`

**Header**:
```
Content-Type: application/json
```

**请求参数**:
```json
{
  "base64": "data:image/png;base64,iVBORw0KGgoAAAANS..."  // 【必填】Base64 编码的图片数据
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "上传成功",
  "data": "http://localhost:10000/api/images/20260308_xxxxxxxx.png"
}
```

**失败响应**:
```json
{
  "success": false,
  "message": "错误信息"
}
```
常见错误信息：
- "Base64 数据不能为空"
- "图片大小不能超过 5MB"
- "Base64 数据格式错误"
- "上传失败：xxx"

---

## 电影相关接口

### 1. 获取电影列表
**接口地址**: `GET /api/movies`

**查询参数**:
- `pageNum`: 页码（默认1）
- `pageSize`: 每页数量（默认10）

**成功响应**:
```json
{
  "success": true,
  "total": 100,
  "pageNum": 1,
  "pageSize": 10,
  "data": [
    {
      "id": 1,
      "title": "电影名称",
      "originalTitle": "Original Title",
      "poster": "海报URL",
      "director": "导演",
      "actors": "演员列表",
      "description": "剧情简介",
      "releaseDate": "2026-01-01",
      "country": "国家",
      "language": "语言",
      "duration": 120,
      "rating": 8.5,
      "ratingCount": 1000
    }
  ]
}
```

### 2. 复杂电影搜索（支持多种筛选和排序）
**接口地址**: `POST /api/movies/search`

**请求参数**:
```json
{
  "pageNum": 1,              // 【选填】页码，默认 1
  "pageSize": 10,            // 【选填】每页数量，默认 10
  "title": "电影名称",        // 【选填】电影名称模糊搜索
  "director": "导演",         // 【选填】导演模糊搜索
  "actor": "演员",            // 【选填】演员模糊搜索
  "genreId": 1,              // 【选填】类型 ID 筛选
  "country": "国家",          // 【选填】国家筛选
  "language": "语言",         // 【选填】语言筛选
  "startYear": 2020,         // 【选填】开始年份
  "endYear": 2024,           // 【选填】结束年份
  "minRating": 7.0,          // 【选填】最低评分
  "maxRating": 10.0,         // 【选填】最高评分
  "sortBy": "rating",         // 【选填】排序字段：createTime, releaseDate, rating, title
  "sortOrder": "DESC"         // 【选填】排序方式：ASC, DESC
}
```

**成功响应**:
```json
{
  "success": true,
  "total": 50,
  "pageNum": 1,
  "pageSize": 10,
  "data": [
    {
      "id": 1,
      "title": "电影名称",
      "director": "导演",
      "actors": "演员列表",
      "description": "剧情简介",
      "releaseDate": "2026-01-01",
      "country": "国家",
      "language": "语言",
      "duration": 120,
      "rating": 8.5,
      "ratingCount": 1000,
      "avgRating": 8.7           // 实时计算的平均评分
    }
  ]
}
```

### 3. 获取电影详情
**接口地址**: `GET /api/movies/{id}`

**路径参数**:
- `id`: 电影ID

**成功响应**:
```json
{
  "success": true,
  "data": {
    "id": 1,
    "title": "电影名称",
    "originalTitle": "Original Title",
    "poster": "海报URL",
    "director": "导演",
    "actors": "演员列表",
    "description": "剧情简介",
    "releaseDate": "2026-01-01",
    "country": "国家",
    "language": "语言",
    "duration": 120,
    "rating": 8.5,
    "ratingCount": 1000
  }
}
```

### 4. 添加电影
**接口地址**: `POST /api/movies`

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "title": "电影名称",           // 【必填】电影名称，不能为空
  "originalTitle": "Original Title",  // 【选填】原名
  "poster": "海报 URL",              // 【选填】海报图片 URL 或 Base64
  "director": "导演",                // 【选填】导演姓名
  "actors": "演员列表",              // 【选填】演员列表，JSON 格式或逗号分隔
  "description": "剧情简介",          // 【选填】电影描述
  "releaseDate": "2026-01-01",      // 【选填】上映日期，格式：yyyy-MM-dd
  "country": "国家",                 // 【选填】国家/地区
  "language": "语言",                // 【选填】语言
  "duration": 120                    // 【选填】片长 (分钟)
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "添加成功",
  "data": {
    "id": 1,
    // ... 电影信息
  }
}
```

### 5. 更新电影
**接口地址**: `PUT /api/movies/{id}`

**路径参数**:
- `id`: 电影ID

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**: 同添加电影接口

**成功响应**: 同添加电影接口

### 6. 删除电影
**接口地址**: `DELETE /api/movies/{id}`

**路径参数**:
- `id`: 电影ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "message": "删除成功"
}
```

### 7. 获取热门电影
**接口地址**: `GET /api/movies/top-rated`

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "电影名称",
      "rating": 9.5,
      "ratingCount": 5000
    }
  ]
}
```

### 8. 获取最新电影
**接口地址**: `GET /api/movies/latest`

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "电影名称",
      "createTime": "2026-03-01T01:23:00"
    }
  ]
}
```

---

## 评分相关接口

### 1. 电影评分
**接口地址**: `POST /api/ratings`

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "movieId": 1,     // 【必填】电影ID，必须存在
  "score": 5        // 【必填】评分 1-5，必须是 1 到 5 的整数
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "评分成功",
  "data": {
    "id": 1,
    "userId": 1,
    "movieId": 1,
    "score": 5
  }
}
```

---

### 2. 获取用户评分记录
**接口地址**: `GET /api/ratings/user/{userId}`

**路径参数**:
- `userId`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "score": 5,
      "createTime": "2026-03-01T01:23:00"
    }
  ]
}
```

---

## 收藏相关接口

### 1. 收藏电影
**接口地址**: `POST /api/favorites`

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "movieId": 1      // 【必填】电影ID，必须存在
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "收藏成功",
  "data": {
    "id": 1,
    "userId": 1,
    "movieId": 1,
    "createTime": "2026-03-01T01:23:00"
  }
}
```

---

### 2. 获取用户收藏列表
**接口地址**: `GET /api/favorites/user/{userId}`

**路径参数**:
- `userId`: 用户ID

**Header**:
```
Authorization: Bearer <token>
```

**成功响应**:
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "createTime": "2026-03-01T01:23:00"
    }
  ]
}
```

---

## 评论相关接口

### 1. 发布评论
**接口地址**: `POST /api/comments`

**Header**:
```
Authorization: Bearer <token>
```

**请求参数**:
```json
{
  "movieId": 1,         // 【必填】电影ID，必须存在
  "content": "评论内容"  // 【必填】评论内容，不能为空
}
```

**成功响应**:
```json
{
  "success": true,
  "message": "评论成功",
  "data": {
    "id": 1,
    "userId": 1,
    "movieId": 1,
    "content": "评论内容",
    "likeCount": 0,
    "status": 1
  }
}
```

---

### 2. 获取电影评论
**接口地址**: `GET /api/comments/movie/{movieId}`

**路径参数**:
- `movieId`: 电影ID

**查询参数**:
- `pageNum`: 页码
- `pageSize`: 每页数量

**成功响应**:
```json
{
  "success": true,
  "total": 50,
  "pageNum": 1,
  "pageSize": 10,
  "data": [
    {
      "id": 1,
      "userId": 1,
      "movieId": 1,
      "content": "评论内容",
      "likeCount": 5,
      "status": 1,
      "createTime": "2026-03-01T01:23:00"
    }
  ]
}
```

---

## 错误响应格式

所有接口的错误响应遵循统一格式：

```json
{
  "success": false,
  "message": "错误描述信息"
}
```

HTTP状态码说明：
- `200`: 请求成功
- `400`: 请求参数错误
- `401`: 未授权（需要登录）
- `404`: 资源不存在
- `500`: 服务器内部错误

---

## 测试示例

### 用户注册示例
```bash
curl -X POST http://localhost:10000/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123",
    "email": "test@example.com",
    "phone": "13800138000"
  }'
```

### 用户登录示例
```bash
curl -X POST http://localhost:10000/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "identifier": "testuser",
    "password": "password123"
  }'
```

### 获取电影列表示例
```bash
curl -X GET "http://localhost:10000/api/movies?pageNum=1&pageSize=10" \
  -H "Content-Type: application/json"
```

### 添加电影示例
```bash
curl -X POST http://localhost:10000/api/movies \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx" \
  -d '{
    "title": "测试电影",
    "director": "测试导演",
    "description": "这是一部测试电影"
  }'
```

---

## 个人中心接口测试示例

### 获取个人信息示例
```bash
curl -X GET http://localhost:10000/api/users/1/profile \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx"
```

### 更新个人信息示例
```bash
curl -X PUT http://localhost:10000/api/users/1/profile \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx" \
  -d '{
    "email": "newemail@example.com",
    "phone": "13900139000",
    "avatar": "/new-avatar.png",
    "gender": 1,
    "birthday": "1990-05-20"
  }'
```

### 获取评分历史示例
```bash
curl -X GET http://localhost:10000/api/users/1/ratings \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx"
```

### 获取评论历史示例
```bash
curl -X GET http://localhost:10000/api/users/1/comments \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx"
```

### 获取收藏列表示例
```bash
curl -X GET http://localhost:10000/api/users/1/favorites \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.xxxxx"
```