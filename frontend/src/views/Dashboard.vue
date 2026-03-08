<template>
  <div class="dashboard">
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #409EFF;">
              <i class="el-icon-video-camera"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.movieCount || 0 }}</div>
              <div class="stat-label">电影总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #67C23A;">
              <i class="el-icon-user"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.userCount || 0 }}</div>
              <div class="stat-label">用户总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #E6A23C;">
              <i class="el-icon-chat-line-round"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.commentCount || 0 }}</div>
              <div class="stat-label">评论总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #F56C6C;">
              <i class="el-icon-star-on"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.ratingCount || 0 }}</div>
              <div class="stat-label">评分总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>热门电影 Top 10</span>
          </div>
          <el-table :data="topMovies" style="width: 100%">
            <el-table-column prop="title" label="电影名称" />
            <el-table-column prop="rating" label="评分" width="100">
              <template slot-scope="scope">
                <el-rate v-model="scope.row.rating" disabled show-score text-color="#ff9900" />
              </template>
            </el-table-column>
            <el-table-column prop="ratingCount" label="评分人数" width="120" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>最新电影</span>
          </div>
          <el-table :data="latestMovies" style="width: 100%">
            <el-table-column prop="title" label="电影名称" />
            <el-table-column prop="createTime" label="添加时间" width="180" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getMovieList, getTopRatedMovies, getLatestMovies } from '@/api/movie'
import { getUserList } from '@/api/user'
import { getAllComments } from '@/api/comment'

export default {
  name: 'Dashboard',
  data() {
    return {
      stats: {
        movieCount: 0,
        userCount: 0,
        commentCount: 0,
        ratingCount: 0
      },
      topMovies: [],
      latestMovies: []
    }
  },
  mounted() {
    this.loadStats()
    this.loadTopMovies()
    this.loadLatestMovies()
  },
  methods: {
    async loadStats() {
      try {
        // 获取电影总数
        const movieRes = await getMovieList({ pageNum: 1, pageSize: 1 })
        this.stats.movieCount = movieRes.total || 0

        // 获取用户总数
        const userRes = await getUserList({ pageNum: 1, pageSize: 1 })
        this.stats.userCount = userRes.total || 0

        // 获取评论总数
        const commentRes = await getAllComments({ pageNum: 1, pageSize: 1 })
        this.stats.commentCount = commentRes.total || 0
      } catch (error) {
        console.error('加载统计数据失败:', error)
      }
    },
    async loadTopMovies() {
      try {
        const res = await getTopRatedMovies()
        if (res.success) {
          this.topMovies = res.data.slice(0, 10) || []
        }
      } catch (error) {
        console.error('加载热门电影失败:', error)
      }
    },
    async loadLatestMovies() {
      try {
        const res = await getLatestMovies()
        if (res.success) {
          this.latestMovies = res.data.slice(0, 10) || []
        }
      } catch (error) {
        console.error('加载最新电影失败:', error)
      }
    }
  }
}
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.stats-row {
  margin-bottom: 20px;
}

.stat-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 28px;
  margin-right: 20px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #909399;
}
</style>







