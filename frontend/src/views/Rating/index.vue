<template>
  <div class="rating-container">
    <el-card>
      <div slot="header" class="card-header">
        <span>评分统计</span>
      </div>

      <!-- 筛选 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="电影ID">
          <el-input v-model="searchForm.movieId" placeholder="请输入电影ID" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">查询</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 统计卡片 -->
      <el-row :gutter="20" v-if="stats" style="margin-bottom: 20px;">
        <el-col :span="6">
          <el-card>
            <div class="stat-item">
              <div class="stat-label">平均评分</div>
              <div class="stat-value">{{ stats.avgRating || 0 }}</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card>
            <div class="stat-item">
              <div class="stat-label">评分总数</div>
              <div class="stat-value">{{ stats.totalCount || 0 }}</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card>
            <div class="stat-item">
              <div class="stat-label">5星评分</div>
              <div class="stat-value">{{ stats.rating5 || 0 }}</div>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card>
            <div class="stat-item">
              <div class="stat-label">4星评分</div>
              <div class="stat-value">{{ stats.rating4 || 0 }}</div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 评分分布图表 -->
      <el-card v-if="distribution.length > 0" style="margin-bottom: 20px;">
        <div slot="header">
          <span>评分分布</span>
        </div>
        <div id="ratingChart" style="width: 100%; height: 300px;"></div>
      </el-card>

      <!-- 评分列表 -->
      <el-table
        v-loading="loading"
        :data="ratingList"
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="userId" label="用户ID" width="100" />
        <el-table-column prop="movieId" label="电影ID" width="100" />
        <el-table-column prop="score" label="评分" width="120">
          <template slot-scope="scope">
            <el-rate v-model="scope.row.score" disabled show-score text-color="#ff9900" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="评分时间" width="180" />
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          :current-page="pagination.pageNum"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pagination.pageSize"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script>
import { getRatingStats, getUserRatings } from '@/api/rating'

export default {
  name: 'RatingStats',
  data() {
    return {
      loading: false,
      ratingList: [],
      stats: null,
      distribution: [],
      searchForm: {
        movieId: ''
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      }
    }
  },
  mounted() {
    this.loadStats()
  },
  methods: {
    loadStats() {
      this.loading = true
      const movieId = this.searchForm.movieId ? parseInt(this.searchForm.movieId) : null

      getRatingStats(movieId)
        .then(res => {
          if (res.success) {
            this.stats = res.data || {}
            // 如果有分布数据
            if (res.data.distribution) {
              this.distribution = res.data.distribution
              this.$nextTick(() => {
                this.renderChart()
              })
            }
          }
          this.loading = false
        })
        .catch(() => {
          this.loading = false
        })
    },
    renderChart() {
      // 这里可以使用echarts等图表库
      // 暂时使用简单的展示
      console.log('渲染图表', this.distribution)
    },
    handleSearch() {
      this.pagination.pageNum = 1
      this.loadStats()
    },
    handleReset() {
      this.searchForm = {
        movieId: ''
      }
      this.pagination.pageNum = 1
      this.loadStats()
    },
    handleSizeChange(val) {
      this.pagination.pageSize = val
      // 这里可以加载评分列表
    },
    handlePageChange(val) {
      this.pagination.pageNum = val
      // 这里可以加载评分列表
    }
  }
}
</script>

<style scoped>
.rating-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.stat-item {
  text-align: center;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #303133;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>







