<template>
  <div class="movie-container">
    <el-card>
      <div slot="header" class="card-header">
        <span>电影管理</span>
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加电影</el-button>
      </div>

      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="电影名称">
          <el-input v-model="searchForm.title" placeholder="请输入电影名称" clearable />
        </el-form-item>
        <el-form-item label="导演">
          <el-input v-model="searchForm.director" placeholder="请输入导演" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 电影列表 -->
      <el-table
        v-loading="loading"
        :data="movieList"
        border
        style="width: 100%"
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column label="海报" width="100">
          <template slot-scope="scope">
            <img
              :src="scope.row.poster || '/default-poster.png'"
              style="width: 60px; height: 80px; object-fit: cover;"
              @error="handleImageError"
            />
          </template>
        </el-table-column>
        <el-table-column prop="title" label="电影名称" min-width="150" />
        <el-table-column prop="director" label="导演" width="120" />
        <el-table-column prop="actors" label="主演" min-width="150" show-overflow-tooltip />
        <el-table-column prop="releaseDate" label="上映日期" width="120" />
        <el-table-column prop="rating" label="评分" width="100">
          <template slot-scope="scope">
            <el-rate v-model="scope.row.rating" disabled show-score text-color="#ff9900" />
          </template>
        </el-table-column>
        <el-table-column prop="ratingCount" label="评分人数" width="100" />
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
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
import { getMovieList, searchMovies, deleteMovie } from '@/api/movie'

export default {
  name: 'MovieList',
  data() {
    return {
      loading: false,
      movieList: [],
      searchForm: {
        title: '',
        director: ''
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      }
    }
  },
  mounted() {
    this.loadMovieList()
  },
  methods: {
    loadMovieList() {
      this.loading = true
      const params = {
        pageNum: this.pagination.pageNum,
        pageSize: this.pagination.pageSize
      }

      // 如果有搜索条件，使用搜索接口
      if (this.searchForm.title || this.searchForm.director) {
        searchMovies({
          ...params,
          ...this.searchForm
        })
          .then(res => {
            if (res.success) {
              this.movieList = res.data || []
              this.pagination.total = res.total || 0
            }
            this.loading = false
          })
          .catch(() => {
            this.loading = false
          })
      } else {
        getMovieList(params)
          .then(res => {
            if (res.success) {
              this.movieList = res.data || []
              this.pagination.total = res.total || 0
            }
            this.loading = false
          })
          .catch(() => {
            this.loading = false
          })
      }
    },
    handleSearch() {
      this.pagination.pageNum = 1
      this.loadMovieList()
    },
    handleReset() {
      this.searchForm = {
        title: '',
        director: ''
      }
      this.pagination.pageNum = 1
      this.loadMovieList()
    },
    handleAdd() {
      this.$router.push('/movies/add')
    },
    handleEdit(row) {
      this.$router.push(`/movies/edit/${row.id}`)
    },
    handleDelete(row) {
      this.$confirm('确定要删除这部电影吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          deleteMovie(row.id)
            .then(res => {
              if (res.success) {
                this.$message.success('删除成功')
                this.loadMovieList()
              }
            })
        })
        .catch(() => {})
    },
    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.loadMovieList()
    },
    handlePageChange(val) {
      this.pagination.pageNum = val
      this.loadMovieList()
    },
    handleImageError(e) {
      e.target.src = '/default-poster.png'
    }
  }
}
</script>

<style scoped>
.movie-container {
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

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>







