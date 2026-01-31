import request from '@/utils/request'

// 查询民宿列表
export function listHomestay(query) {
  return request({
    url: '/qi/homestay/list',
    method: 'get',
    params: query
  })
}

// 查询民宿详细
export function getHomestay(homestayId) {
  return request({
    url: '/qi/homestay/' + homestayId,
    method: 'get'
  })
}

// 新增民宿
export function addHomestay(data) {
  return request({
    url: '/qi/homestay',
    method: 'post',
    data: data
  })
}

// 修改民宿
export function updateHomestay(data) {
  return request({
    url: '/qi/homestay',
    method: 'put',
    data: data
  })
}

// 删除民宿
export function delHomestay(homestayId) {
  return request({
    url: '/qi/homestay/' + homestayId,
    method: 'delete'
  })
}

// 查询景点ID查询附近民宿列表
export function selectHomestayBySpotsId(spotsId) {
  return request({
    url: '/qi/homestay/selectHomestayBySpotsId/' + spotsId,
    method: 'get'
  })
}

// 查询民宿列表和民宿标签
export function selectHomestayOrTagsList() {
  return request({
    url: '/qi/homestay/selectHomestayOrTagsList',
    method: 'get'
  })
}

// 账户充值
export function updateUserAmount(amount) {
  return request({
    url: '/qi/homestay/updateUserAmount/' + amount,
    method: 'put'
  })
}

