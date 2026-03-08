<template>
  <div class="movie-form-container">
    <el-card>
      <div slot="header">
        <span>编辑电影</span>
      </div>
      <movie-form :movie-id="movieId" @success="handleSuccess" />
    </el-card>
  </div>
</template>

<script>
import MovieForm from './components/MovieForm.vue'

export default {
  name: 'MovieEdit',
  components: {
    MovieForm
  },
  data () {
    return {
      movieId: null
    }
  },
  created () {
    // 在 created 钩子中设置 movieId，确保在子组件 mounted 之前就设置好
    const id = this.$route.params.id
    console.log('编辑电影 - 路由参数 ID:', id)

    if (id) {
      this.movieId = parseInt(id)
      if (isNaN(this.movieId)) {
        console.error('无效的电影ID:', id)
        this.$message.error('无效的电影ID')
        this.$router.push('/movies')
        this.movieId = null
      } else {
        console.log('电影ID已设置:', this.movieId)
      }
    } else {
      console.error('未找到电影ID参数')
      this.$message.error('未找到电影ID')
      this.$router.push('/movies')
    }
  },
  methods: {
    handleSuccess () {
      this.$router.push('/movies')
    }
  }
}
</script>

<style scoped>
.movie-form-container {
  padding: 20px;
}
</style>


