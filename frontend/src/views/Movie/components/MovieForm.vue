<template>
  <el-form
    ref="movieForm"
    :model="form"
    :rules="rules"
    label-width="120px"
    style="max-width: 800px;"
  >
    <el-form-item label="电影名称" prop="title">
      <el-input v-model="form.title" placeholder="请输入电影名称" />
    </el-form-item>

    <el-form-item label="原始名称" prop="originalTitle">
      <el-input v-model="form.originalTitle" placeholder="请输入原始名称" />
    </el-form-item>

    <el-form-item label="海报" prop="poster">
      <el-upload
        class="poster-uploader"
        action="#"
        :show-file-list="false"
        :before-upload="beforeUpload"
        :http-request="handleUpload"
        :disabled="uploading"
      >
        <img v-if="form.poster" :src="form.poster" class="poster" />
        <div v-else-if="uploading" class="uploading">
          <i class="el-icon-loading"></i>
          <div>上传中...</div>
        </div>
        <i v-else class="el-icon-plus poster-uploader-icon"></i>
      </el-upload>
      <div class="upload-tip">支持jpg/png格式，建议尺寸300x400</div>
    </el-form-item>

    <el-form-item label="导演" prop="director">
      <el-input v-model="form.director" placeholder="请输入导演" />
    </el-form-item>

    <el-form-item label="主演" prop="actors">
      <el-input v-model="form.actors" placeholder="请输入主演，多个用逗号分隔" />
    </el-form-item>

    <el-form-item label="类型" prop="genreIds">
      <el-select
        v-model="form.genreIds"
        multiple
        placeholder="请选择类型"
        style="width: 100%;"
      >
        <el-option
          v-for="genre in genreList"
          :key="genre.id"
          :label="genre.name"
          :value="genre.id"
        />
      </el-select>
    </el-form-item>

    <el-form-item label="剧情简介" prop="description">
      <el-input
        v-model="form.description"
        type="textarea"
        :rows="4"
        placeholder="请输入剧情简介"
      />
    </el-form-item>

    <el-form-item label="上映日期" prop="releaseDate">
      <el-date-picker
        v-model="form.releaseDate"
        type="date"
        placeholder="选择日期"
        value-format="yyyy-MM-dd"
        style="width: 100%;"
      />
    </el-form-item>

    <el-form-item label="国家" prop="country">
      <el-input v-model="form.country" placeholder="请输入国家" />
    </el-form-item>

    <el-form-item label="语言" prop="language">
      <el-input v-model="form.language" placeholder="请输入语言" />
    </el-form-item>

    <el-form-item label="时长(分钟)" prop="duration">
      <el-input-number v-model="form.duration" :min="1" :max="999" />
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="handleSubmit" :loading="loading">保存</el-button>
      <el-button @click="handleCancel">取消</el-button>
    </el-form-item>
  </el-form>
</template>

<script>
import { getMovieDetail, addMovie, updateMovie, uploadImage } from '@/api/movie'
import { getGenreList } from '@/api/genre'

export default {
  name: 'MovieForm',
  props: {
    movieId: {
      type: Number,
      default: null
    }
  },
  data () {
    return {
      loading: false,
      uploading: false,
      form: {
        title: '',
        originalTitle: '',
        poster: '',
        director: '',
        actors: '',
        genreIds: [],
        description: '',
        releaseDate: '',
        country: '',
        language: '',
        duration: 120
      },
      rules: {
        title: [{ required: true, message: '请输入电影名称', trigger: 'blur' }]
      },
      genreList: []
    }
  },
  mounted () {
    this.loadGenreList()
    if (this.movieId) {
      console.log('编辑模式 - 电影ID:', this.movieId)
      this.loadMovieDetail()
    } else {
      console.log('添加模式 - 无需加载电影详情')
    }
  },
  watch: {
    // 监听 movieId 的变化，如果后续发生变化也能响应
    movieId: {
      handler (newVal, oldVal) {
        if (newVal && newVal !== oldVal) {
          console.log('movieId 变化，重新加载电影详情:', newVal)
          this.loadMovieDetail()
        }
      },
      immediate: false
    }
  },
  methods: {
    loadGenreList () {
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
            console.log('类型列表加载成功（数组格式）:', this.genreList.length, '个类型')
          } else if (res && res.data && Array.isArray(res.data)) {
            // 如果响应格式为 { data: [...] }
            this.genreList = res.data
            console.log('类型列表加载成功（data格式）:', this.genreList.length, '个类型')
          } else {
            console.warn('类型列表响应格式异常:', res)
            this.genreList = []
          }
        })
        .catch(error => {
          console.error('获取类型列表失败:', error)
          console.error('错误详情:', {
            status: error.response?.status,
            statusText: error.response?.statusText,
            data: error.response?.data,
            message: error.message
          })
          this.$message.error('获取类型列表失败，请刷新重试')
          this.genreList = []
        })
    },
    loadMovieDetail () {
      if (!this.movieId) {
        console.warn('loadMovieDetail: movieId 为空')
        return
      }

      this.loading = true
      console.log('开始加载电影详情, ID:', this.movieId)

      getMovieDetail(this.movieId)
        .then(res => {
          console.log('获取电影详情响应:', res)

          if (res && res.success && res.data) {
            const data = res.data
            console.log('电影详情数据:', data)

            // 处理 genreIds - 确保是数组格式
            let genreIds = []
            if (data.genreIds) {
              genreIds = Array.isArray(data.genreIds) ? data.genreIds : [data.genreIds]
            } else if (data.genres && Array.isArray(data.genres)) {
              // 如果后端返回的是 genres 数组，提取 id
              genreIds = data.genres.map(g => g.id || g)
            }

            this.form = {
              title: data.title || '',
              originalTitle: data.originalTitle || '',
              poster: data.poster || '',
              director: data.director || '',
              actors: data.actors || '',
              genreIds: genreIds,
              description: data.description || '',
              releaseDate: data.releaseDate || '',
              country: data.country || '',
              language: data.language || '',
              duration: data.duration || 120
            }

            console.log('表单数据已填充:', this.form)
            this.$message.success('电影信息加载成功')
          } else {
            console.warn('电影详情响应格式异常:', res)
            this.$message.error('获取电影信息失败：数据格式错误')
          }
          this.loading = false
        })
        .catch(error => {
          console.error('获取电影详情失败:', error)
          console.error('错误详情:', {
            status: error.response?.status,
            statusText: error.response?.statusText,
            data: error.response?.data,
            message: error.message
          })

          let errorMsg = '获取电影信息失败，请重试'
          if (error.response) {
            const status = error.response.status
            if (status === 404) {
              errorMsg = '电影不存在'
            } else if (status === 401) {
              errorMsg = '未授权，请重新登录'
            } else {
              errorMsg = error.response.data?.message || `获取失败 (${status})`
            }
          } else if (error.request) {
            errorMsg = '网络连接失败，请检查网络'
          }

          this.$message.error(errorMsg)
          this.loading = false
        })
    },
    beforeUpload (file) {
      const isImage = file.type.startsWith('image/')
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isImage) {
        this.$message.error('只能上传图片文件!')
        return false
      }
      if (!isLt2M) {
        this.$message.error('图片大小不能超过 2MB!')
        return false
      }
      return true
    },
    handleUpload (options) {
      const file = options.file

      // 验证文件对象
      if (!file) {
        this.$message.error('文件对象不存在')
        return
      }

      if (!(file instanceof File)) {
        this.$message.error('无效的文件对象')
        return
      }

      this.uploading = true

      console.log('开始上传文件:', {
        文件名: file.name,
        文件大小: file.size,
        文件类型: file.type,
        是否为File对象: file instanceof File
      })

      uploadImage(file)
        .then(res => {
          console.log('上传响应:', res)

          // 处理不同的响应格式
          if (typeof res === 'string') {
            // 如果响应是字符串（直接返回URL）
            this.form.poster = res
            this.$message.success('上传成功')
          } else if (res && res.success) {
            // 标准格式: { success: true, data: { url: '...' } } 或 { success: true, data: '...' }
            if (res.data) {
              this.form.poster = typeof res.data === 'string' ? res.data : (res.data.url || res.data)
              this.$message.success('上传成功')
            } else {
              this.$message.error(res.message || '上传失败：未返回图片地址')
            }
          } else if (res && res.url) {
            // 直接返回 { url: '...' }
            this.form.poster = res.url
            this.$message.success('上传成功')
          } else {
            // 其他格式，尝试直接使用 res
            this.form.poster = res || ''
            this.$message.success('上传成功')
          }
          this.uploading = false
        })
        .catch(error => {
          console.error('上传失败:', error)
          const errorMsg = error.response?.data?.message || error.message || '上传失败，请重试'
          this.$message.error(errorMsg)
          this.uploading = false
        })
    },
    handleSubmit () {
      this.$refs.movieForm.validate(valid => {
        if (valid) {
          this.loading = true
          const submitData = { ...this.form }

          const submitFn = this.movieId
            ? updateMovie(this.movieId, submitData)
            : addMovie(submitData)

          submitFn
            .then(res => {
              if (res.success) {
                this.$message.success(this.movieId ? '更新成功' : '添加成功')
                this.$emit('success')
              }
              this.loading = false
            })
            .catch(() => {
              this.loading = false
            })
        }
      })
    },
    handleCancel () {
      this.$router.go(-1)
    }
  }
}
</script>

<style scoped>
.poster-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 150px;
  height: 200px;
}

.poster-uploader:hover {
  border-color: #409EFF;
}

.poster-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 150px;
  height: 200px;
  line-height: 200px;
  text-align: center;
}

.poster {
  width: 150px;
  height: 200px;
  display: block;
  object-fit: cover;
}

.upload-tip {
  font-size: 12px;
  color: #909399;
  margin-top: 5px;
}

.uploading {
  width: 150px;
  height: 200px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #409EFF;
}

.uploading i {
  font-size: 32px;
  margin-bottom: 10px;
}

.uploading div {
  font-size: 14px;
}
</style>
