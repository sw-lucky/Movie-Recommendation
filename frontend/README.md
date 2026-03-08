# 电影推荐系统后台管理

基于 Vue.js + Vue Router + Vuex + Axios + Element UI 开发的电影推荐系统后台管理平台。

## 技术栈

- **Vue.js 2.6** - 渐进式JavaScript框架
- **Vue Router 3.5** - 官方路由管理器
- **Vuex 3.6** - 状态管理模式
- **Axios 0.27** - HTTP客户端
- **Element UI 2.15** - 基于Vue的组件库

## 功能模块

- 用户登录/登出
- 电影管理（增删改查）
- 用户管理
- 推荐管理
- 数据统计

## 项目结构

```
moviedev/
├── public/          # 静态资源
├── src/
│   ├── api/         # API接口
│   ├── assets/      # 资源文件
│   ├── components/  # 公共组件
│   ├── router/      # 路由配置
│   ├── store/       # Vuex状态管理
│   ├── utils/       # 工具函数
│   ├── views/       # 页面组件
│   ├── App.vue      # 根组件
│   └── main.js      # 入口文件
├── package.json
└── vue.config.js
```

## 安装依赖

```bash
npm install
```

## 启动开发服务器

```bash
npm run serve
```

## 构建生产版本

```bash
npm run build
```







