import Vue from 'vue'
import VueRouter from 'vue-router'
import store from '@/store'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页', icon: 'el-icon-s-home' }
      },
      {
        path: 'movies',
        name: 'Movies',
        component: () => import('@/views/Movie/index.vue'),
        meta: { title: '电影管理', icon: 'el-icon-video-camera' }
      },
      {
        path: 'movies/add',
        name: 'MovieAdd',
        component: () => import('@/views/Movie/Add.vue'),
        meta: { title: '添加电影', hidden: true }
      },
      {
        path: 'movies/edit/:id',
        name: 'MovieEdit',
        component: () => import('@/views/Movie/Edit.vue'),
        meta: { title: '编辑电影', hidden: true }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('@/views/User/index.vue'),
        meta: { title: '用户管理', icon: 'el-icon-user' }
      },
      {
        path: 'genres',
        name: 'Genres',
        component: () => import('@/views/Genre/index.vue'),
        meta: { title: '类型管理', icon: 'el-icon-collection-tag' }
      },
      {
        path: 'comments',
        name: 'Comments',
        component: () => import('@/views/Comment/index.vue'),
        meta: { title: '评论管理', icon: 'el-icon-chat-line-round' }
      },
      {
        path: 'ratings',
        name: 'Ratings',
        component: () => import('@/views/Rating/index.vue'),
        meta: { title: '评分统计', icon: 'el-icon-data-analysis' }
      }
    ]
  },
  {
    path: '*',
    redirect: '/404'
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 电影推荐系统` : '电影推荐系统'

  const token = store.state.user.token

  if (to.path === '/login' || to.path === '/register') {
    // 如果已登录，跳转到首页
    if (token) {
      next({ path: '/' })
    } else {
      next()
    }
  } else {
    // 需要登录的页面
    if (token) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router
