<template>
  <div class="movie-form-container">
    <el-card>
      <div slot="header">
        <span>添加电影</span>
      </div>
      <movie-form @success="handleSuccess" />
    </el-card>
  </div>
</template>

<script>
import MovieForm from './components/MovieForm.vue'

export default {
  name: 'MovieAdd',
  components: {
    MovieForm
  },
  methods: {
    handleSuccess() {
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







