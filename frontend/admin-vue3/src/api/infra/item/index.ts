import request from '@/config/axios'

/** 物品信息 */
export interface Item {
  id?: number // 物品编号
  name?: string // 名称
  category?: string // 分类
  price?: number // 单价，单位：分
  stock?: number // 库存
  imageUrl?: string // 图片地址
  description?: string // 描述
  status?: number // 状态：0下架，1上架
}

// 物品 API
export const ItemApi = {
  // 查询物品分页
  getItemPage: async (params: any) => {
    return await request.get({ url: `/infra/item/page`, params })
  },

  // 查询物品详情
  getItem: async (id: number) => {
    return await request.get({ url: `/infra/item/get?id=` + id })
  },

  // 新增物品
  createItem: async (data: Item) => {
    return await request.post({ url: `/infra/item/create`, data })
  },

  // 修改物品
  updateItem: async (data: Item) => {
    return await request.put({ url: `/infra/item/update`, data })
  },

  // 删除物品
  deleteItem: async (id: number) => {
    return await request.delete({ url: `/infra/item/delete?id=` + id })
  },

  /** 批量删除物品 */
  deleteItemList: async (ids: number[]) => {
    return await request.delete({ url: `/infra/item/delete-list?ids=${ids.join(',')}` })
  },

  // 导出物品 Excel
  exportItem: async (params: any) => {
    return await request.download({ url: `/infra/item/export-excel`, params })
  }
}
