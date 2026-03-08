import { login, getUserInfo } from '@/api/auth'
import { getToken, setToken, removeToken } from '@/utils/auth'

const state = {
  token: getToken(),
  userId: localStorage.getItem('userId') || '',
  name: '',
  avatar: '',
  roles: []
}

const mutations = {
  SET_TOKEN: (state, token) => {
    state.token = token
  },
  SET_USER_ID: (state, userId) => {
    state.userId = userId
    localStorage.setItem('userId', userId)
  },
  SET_NAME: (state, name) => {
    state.name = name
  },
  SET_AVATAR: (state, avatar) => {
    state.avatar = avatar
  },
  SET_ROLES: (state, roles) => {
    state.roles = roles
  }
}

const actions = {
  // 登录
  login ({ commit }, userInfo) {
    const { identifier, password } = userInfo
    return new Promise((resolve, reject) => {
      login({ identifier: identifier.trim(), password: password })
        .then(response => {
          const { data } = response
          commit('SET_TOKEN', data.token)
          commit('SET_USER_ID', data.userId)
          commit('SET_NAME', data.username || '')
          commit('SET_AVATAR', data.avatar || '')
          setToken(data.token)
          localStorage.setItem('userId', data.userId)
          resolve(data)
        })
        .catch(error => {
          reject(error)
        })
    })
  },

  // 获取用户信息
  getInfo ({ commit, state }) {
    return new Promise((resolve, reject) => {
      // 从token中解析userId，或使用存储的userId
      const userId = state.userId || localStorage.getItem('userId')
      if (!userId) {
        reject(new Error('未找到用户ID'))
        return
      }

      getUserInfo(userId)
        .then(response => {
          const { data } = response

          if (!data) {
            reject(new Error('验证失败，请重新登录'))
            return
          }

          // 默认管理员角色
          const roles = ['admin']
          const name = data.username || ''
          const avatar = data.avatar || ''

          commit('SET_ROLES', roles)
          commit('SET_NAME', name)
          commit('SET_AVATAR', avatar)
          commit('SET_USER_ID', userId)
          resolve(data)
        })
        .catch(error => {
          reject(error)
        })
    })
  },

  // 登出
  logout ({ commit }) {
    return new Promise((resolve) => {
      commit('SET_TOKEN', '')
      commit('SET_USER_ID', '')
      commit('SET_ROLES', [])
      commit('SET_NAME', '')
      commit('SET_AVATAR', '')
      removeToken()
      localStorage.removeItem('userId')
      resolve()
    })
  },

  // 重置token
  resetToken ({ commit }) {
    return new Promise(resolve => {
      commit('SET_TOKEN', '')
      commit('SET_USER_ID', '')
      commit('SET_ROLES', [])
      commit('SET_NAME', '')
      commit('SET_AVATAR', '')
      removeToken()
      localStorage.removeItem('userId')
      resolve()
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
