import Vue from 'vue'
import Vuex from 'vuex'
import user from './modules/user'

Vue.use(Vuex)

const store = new Vuex.Store({
  modules: {
    user
  },
  getters: {
    name: state => state.user.name,
    avatar: state => state.user.avatar,
    roles: state => state.user.roles,
    token: state => state.user.token
  }
})

export default store
