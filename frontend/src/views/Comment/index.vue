<template>
  <div class="comment-container">
    <el-card>
      <div slot="header" class="card-header">
        <span>评论管理</span>
      </div>

      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="电影ID">
          <el-input v-model="searchForm.movieId" placeholder="请输入电影ID" clearable />
        </el-form-item>
        <el-form-item label="用户ID">
          <el-input v-model="searchForm.userId" placeholder="请输入用户ID" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 评论列表 -->
      <el-table
        v-loading="loading"
        :data="commentList"
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="userId" label="用户ID" width="100" />
        <el-table-column prop="movieId" label="电影ID" width="100" />
        <el-table-column prop="content" label="评论内容" min-width="300" show-overflow-tooltip />
        <el-table-column prop="likeCount" label="点赞数" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '正常' : '已删除' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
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
import { getAllComments, deleteComment } from '@/api/comment'

export default {
  name: 'CommentList',
  data() {
    return {
      loading: false,
      commentList: [],
      searchForm: {
        movieId: '',
        userId: ''
      },
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      }
    }
  },
  mounted() {
    this.loadCommentList()
  },
  methods: {
    loadCommentList() {
      this.loading = true
      const params = {
        pageNum: this.pagination.pageNum,
        pageSize: this.pagination.pageSize,
        ...this.searchForm
      }

      getAllComments(params)
        .then(res => {
          if (res.success) {
            this.commentList = res.data || []
            this.pagination.total = res.total || 0
          }
          this.loading = false
        })
        .catch(() => {
          this.loading = false
        })
    },
    handleSearch() {
      this.pagination.pageNum = 1
      this.loadCommentList()
    },
    handleReset() {
      this.searchForm = {
        movieId: '',
        userId: ''
      }
      this.pagination.pageNum = 1
      this.loadCommentList()
    },
    handleDelete(row) {
      this.$confirm('确定要删除该评论吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          deleteComment(row.id)
            .then(res => {
              if (res.success) {
                this.$message.success('删除成功')
                this.loadCommentList()
              }
            })
        })
        .catch(() => {})
    },
    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.loadCommentList()
    },
    handlePageChange(val) {
      this.pagination.pageNum = val
      this.loadCommentList()
    }
  }
}
</script>

<style scoped>
.comment-container {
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







