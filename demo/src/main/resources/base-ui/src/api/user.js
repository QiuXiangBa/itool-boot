import api from '@/utils/api'

export function userInfo() {
  return api({
    url: '/api/userInfo/current',
    method: 'get'
  })
}

