# 电影推荐系统API接口清单

## 基础配置
- **服务地址**: http://localhost:10000
- **认证方式**: JWT Token (Bearer)
- **数据格式**: JSON

## 接口分类汇总

### 🟢 用户接口 (/api/users)
| 方法 | 接口地址 | 功能 | 是否需要认证 |
|------|----------|------|-------------|
| POST | `/register` | 用户注册 | 否 |
| POST | `/login` | 用户登录 | 否 |
| GET | `/{id}` | 获取用户信息 | 是 |
| PUT | `/{id}` | 更新用户信息 | 是 |
| POST | `/{id}/change-password` | 修改用户密码 | 是 |
| GET | `/{id}/profile` | 获取个人信息（不包含密码） | 是 |
| PUT | `/{id}/profile` | 更新个人信息 | 是 |
| GET | `/{id}/ratings` | 获取用户的评分历史 | 是 |
| GET | `/{id}/comments` | 获取用户的评论历史 | 是 |
| GET | `/{id}/favorites` | 获取用户的收藏列表 | 是 |

### 🎬 电影接口 (/api/movies)
| 方法 | 接口地址 | 功能 | 是否需要认证 |
|------|----------|------|-------------|
| GET | `/` | 获取电影列表（简单分页） | 否 |
| POST | `/search` | 复杂电影搜索（支持多种筛选和排序） | 否 |
| GET | `/{id}` | 获取电影详情 | 否 |
| POST | `/` | 添加电影 | 是 |
| PUT | `/{id}` | 更新电影 | 是 |
| DELETE | `/{id}` | 删除电影 | 是 |
| GET | `/top-rated` | 获取热门电影 | 否 |
| GET | `/latest` | 获取最新电影 | 否 |

### ⭐ 评分接口 (/api/ratings)
| 方法 | 接口地址 | 功能 | 是否需要认证 |
|------|----------|------|-------------|
| POST | `/` | 电影评分 | 是 |
| GET | `/user/{userId}` | 获取用户评分记录 | 是 |

### ❤️ 收藏接口 (/api/favorites)
| 方法 | 接口地址 | 功能 | 是否需要认证 |
|------|----------|------|-------------|
| POST | `/` | 收藏电影 | 是 |
| GET | `/user/{userId}` | 获取用户收藏列表 | 是 |

### 💬 评论接口 (/api/comments)
| 方法 | 接口地址 | 功能 | 是否需要认证 |
|------|----------|------|-------------|
| POST | `/` | 发布评论 | 是 |
| GET | `/movie/{movieId}` | 获取电影评论 | 否 |

## 快速测试命令

### 1. 用户注册
```powershell
Invoke-WebRequest -Uri "http://localhost:10000/api/users/register" -Method POST -ContentType "application/json" -Body '{"username":"testuser","password":"password123","email":"test@example.com","phone":"13800138000"}' -UseBasicParsing
```

### 2. 用户登录
```powershell
Invoke-WebRequest -Uri "http://localhost:10000/api/users/login" -Method POST -ContentType "application/json" -Body '{"identifier":"testuser","password":"password123"}' -UseBasicParsing
```

### 3. 修改用户密码（需要token）
```powershell
$token = "你的JWT令牌"
$headers = @{
    "Content-Type" = "application/json"
    "Authorization" = "Bearer $token"
}
$body = @{
    "oldPassword" = "password123"
    "newPassword" = "newpassword123"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/change-password" -Method POST -Headers $headers -Body $body -UseBasicParsing
```

### 3. 获取电影列表
```powershell
Invoke-WebRequest -Uri "http://localhost:10000/api/movies" -Method GET -UseBasicParsing
```

### 4. 复杂电影搜索（按评分排序）
```powershell
$body = @{
    "pageNum" = 1
    "pageSize" = 10
    "sortBy" = "rating"
    "sortOrder" = "DESC"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 5. 按年份筛选电影
```powershell
$body = @{
    "startYear" = 2020
    "endYear" = 2024
    "sortBy" = "releaseDate"
    "sortOrder" = "DESC"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 6. 按评分筛选电影
```powershell
$body = @{
    "minRating" = 8.0
    "maxRating" = 10.0
    "sortBy" = "rating"
    "sortOrder" = "DESC"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 7. 组合筛选（按类型和评分）
```powershell
$body = @{
    "genreId" = 1
    "minRating" = 7.5
    "sortBy" = "rating"
    "sortOrder" = "DESC"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 8. 电影名称模糊搜索
```powershell
$body = @{
    "title" = "阿凡达"
    "pageNum" = 1
    "pageSize" = 10
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 9. 导演模糊搜索
```powershell
$body = @{
    "director" = "詹姆斯卡梅隆"
    "pageNum" = 1
    "pageSize" = 10
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 10. 演员模糊搜索
```powershell
$body = @{
    "actor" = "莱昂纳多"
    "pageNum" = 1
    "pageSize" = 10
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 11. 多条件组合搜索
```powershell
$body = @{
    "title" = "复仇者"
    "director" = "罗素兄弟"
    "minRating" = 8.0
    "startYear" = 2015
    "endYear" = 2020
    "sortBy" = "rating"
    "sortOrder" = "DESC"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/movies/search" -Method POST -ContentType "application/json" -Body $body -UseBasicParsing
```

### 12. 电影评分（需要token）
```powershell
$token = "你的JWT令牌"
$headers = @{
    "Content-Type" = "application/json"
    "Authorization" = "Bearer $token"
}
$body = @{
    "movieId" = 1
    "score" = 5
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/ratings" -Method POST -Headers $headers -Body $body -UseBasicParsing
```

### 13. 获取用户评分记录（需要token）
```powershell
$token = "你的JWT令牌"
$headers = @{
    "Authorization" = "Bearer $token"
}

Invoke-WebRequest -Uri "http://localhost:10000/api/ratings/user/1" -Method GET -Headers $headers -UseBasicParsing
```

### 14. 发布评论（需要token）
```powershell
$token = "你的JWT令牌"
$headers = @{
    "Content-Type" = "application/json"
    "Authorization" = "Bearer $token"
}
$body = @{
    "movieId" = 1
    "content" = "这部电影真的很棒！"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/comments" -Method POST -Headers $headers -Body $body -UseBasicParsing
```

### 15. 获取电影评论
```powershell
Invoke-WebRequest -Uri "http://localhost:10000/api/comments/movie/1?pageNum=1&pageSize=10" -Method GET -UseBasicParsing
```

### 16. 获取个人信息（需要 token）
```powershell
$token = "你的 JWT 令牌"
$headers = @{
    "Authorization" = "Bearer $token"
}

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/profile" -Method GET -Headers $headers -UseBasicParsing
```

### 17. 更新个人信息（需要 token）
```powershell
$token = "你的 JWT 令牌"
$headers = @{
    "Content-Type" = "application/json"
    "Authorization" = "Bearer $token"
}
$body = @{
    "email" = "newemail@example.com"
    "phone" = "13900139000"
    "avatar" = "/new-avatar.png"
    "gender" = 1
    "birthday" = "1990-05-20"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/profile" -Method PUT -Headers $headers -Body $body -UseBasicParsing
```

### 18. 获取评分历史（需要 token）
```powershell
$token = "你的 JWT 令牌"
$headers = @{
    "Authorization" = "Bearer $token"
}

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/ratings" -Method GET -Headers $headers -UseBasicParsing
```

### 19. 获取评论历史（需要 token）
```powershell
$token = "你的 JWT 令牌"
$headers = @{
    "Authorization" = "Bearer $token"
}

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/comments" -Method GET -Headers $headers -UseBasicParsing
```

### 20. 获取收藏列表（需要 token）
```powershell
$token = "你的 JWT 令牌"
$headers = @{
    "Authorization" = "Bearer $token"
}

Invoke-WebRequest -Uri "http://localhost:10000/api/users/1/favorites" -Method GET -Headers $headers -UseBasicParsing
```

## 返回结果格式

### 成功响应
```json
{
  "success": true,
  "message": "操作成功描述",
  "data": { /* 具体数据 */ }
}
```

### 分页响应
```json
{
  "success": true,
  "total": 100,
  "pageNum": 1,
  "pageSize": 10,
  "data": [/* 数据列表 */]
}
```

### 错误响应
```json
{
  "success": false,
  "message": "错误描述信息"
}
```

## 状态码说明
- **200**: 请求成功
- **400**: 请求参数错误
- **401**: 未授权（需要登录）
- **404**: 资源不存在
- **500**: 服务器内部错误

## 注意事项
1. 所有需要认证的接口都需要在Header中添加Authorization字段
2. JWT令牌有效期为7天
3. 密码采用BCrypt加密存储
4. 支持用户名、邮箱、手机号三种登录方式
5. 电影评分范围为1-5星