<template>
  <div class="genre-container">
    <el-card>
      <div slot="header" class="card-header">
        <span>类型管理</span>
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加类型</el-button>
      </div>

      <!-- 类型列表 -->
      <el-table
        v-loading="loading"
        :data="genreList"
        border
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="类型名称" />
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
      @close="handleDialogClose"
    >
      <el-form
        ref="genreForm"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="类型名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入类型名称" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getGenreList, addGenre, updateGenre, deleteGenre } from '@/api/genre'

export default {
  name: 'GenreList',
  data () {
    return {
      loading: false,
      genreList: [],
      dialogVisible: false,
      dialogTitle: '添加类型',
      submitting: false,
      form: {
        id: null,
        name: ''
      },
      rules: {
        name: [{ required: true, message: '请输入类型名称', trigger: 'blur' }]
      }
    }
  },
  mounted () {
    this.loadGenreList()
  },
  methods: {
    loadGenreList () {
      this.loading = true
      getGenreList()
        .then(res => {
          console.log('获取类型列表响应:', res)

          // 处理不同的响应格式
          if (res && res.success) {
            this.genreList = res.data || []
            console.log('类型列表加载成功:', this.genreList.length, '个类型')
          } else if (Array.isArray(res)) {
            // 如果直接返回数组
            this.genreList = res
          } else if (res && res.data && Array.isArray(res.data)) {
            // 如果响应格式为 { data: [...] }
            this.genreList = res.data
          } else {
            console.warn('类型列表响应格式异常:', res)
            this.genreList = []
          }
          this.loading = false
        })
        .catch(error => {
          console.error('获取类型列表失败:', error)
          this.$message.error('获取类型列表失败，请刷新重试')
          this.loading = false
          this.genreList = []
        })
    },
    handleAdd () {
      this.dialogTitle = '添加类型'
      this.form = {
        id: null,
        name: ''
      }
      this.dialogVisible = true
    },
    handleEdit (row) {
      this.dialogTitle = '编辑类型'
      this.form = {
        id: row.id,
        name: row.name || ''
      }
      this.dialogVisible = true
    },
    handleDelete (row) {
      this.$confirm('确定要删除该类型吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          deleteGenre(row.id)
            .then(res => {
              if (res.success) {
                this.$message.success(res.message || '删除成功')
                this.loadGenreList()
              } else {
                this.$message.error(res.message || '删除失败')
              }
            })
            .catch(error => {
              console.error('删除类型失败:', error)
              const errorMsg = error.response?.data?.message || error.message || '删除失败，请重试'
              this.$message.error(errorMsg)
            })
        })
        .catch(() => {
          // 用户取消删除
        })
    },
    handleSubmit () {
      this.$refs.genreForm.validate(valid => {
        if (valid) {
          // 验证类型名称不能为空
          if (!this.form.name || !this.form.name.trim()) {
            this.$message.error('类型名称不能为空')
            return
          }

          this.submitting = true

          // 根据 API 文档，只发送 name 字段
          const submitData = {
            name: this.form.name.trim()
          }

          console.log('提交数据:', submitData)
          console.log('操作类型:', this.form.id ? '更新' : '添加')

          const submitFn = this.form.id
            ? updateGenre(this.form.id, submitData)
            : addGenre(submitData)

          submitFn
            .then(res => {
              console.log('提交响应:', res)
              console.log('响应状态:', res.success ? '成功' : '失败')

              if (res.success) {
                this.$message.success(res.message || (this.form.id ? '更新成功' : '添加成功'))
                this.dialogVisible = false
                this.loadGenreList()
              } else {
                // 显示后端返回的错误消息
                const errorMsg = res.message || '操作失败'
                console.error('操作失败:', errorMsg)
                this.$message.error(errorMsg)
              }
              this.submitting = false
            })
            .catch(error => {
              console.error('提交失败 - 完整错误信息:', error)
              console.error('错误详情:', {
                status: error.response?.status,
                statusText: error.response?.statusText,
                data: error.response?.data,
                message: error.message,
                config: {
                  url: error.config?.url,
                  method: error.config?.method,
                  headers: error.config?.headers
                }
              })

              // 处理不同的错误情况
              let errorMsg = '操作失败，请重试'

              if (error.response) {
                // 服务器返回了响应
                const status = error.response.status
                const data = error.response.data

                if (status === 401) {
                  errorMsg = '未授权，请重新登录'
                } else if (status === 403) {
                  errorMsg = '权限不足，需要管理员权限'
                } else if (status === 400) {
                  errorMsg = data?.message || '请求参数错误'
                } else if (status === 500) {
                  errorMsg = data?.message || '服务器错误，请稍后重试'
                } else {
                  errorMsg = data?.message || error.response.statusText || `请求失败 (${status})`
                }
              } else if (error.request) {
                // 请求已发出，但没有收到响应
                errorMsg = '网络连接失败，请检查网络'
              } else {
                // 发送请求时出错
                errorMsg = error.message || '请求失败'
              }

              this.$message.error(errorMsg)
              this.submitting = false
            })
        }
      })
    },
    handleDialogClose () {
      this.$refs.genreForm && this.$refs.genreForm.resetFields()
    }
  }
}
</script>

<style scoped>
.genre-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
