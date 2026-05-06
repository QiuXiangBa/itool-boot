import api from '@/utils/api'

export function login(data) {
  return api({
    url: '/open/login',
    method: 'post',
    data: data
  })
}

export function logout() {
  return api({
    url: '/logout',
    method: 'get'
  })
}


