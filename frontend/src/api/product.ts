import client from './client'
import type { ProductResponse } from '../types/product'

export const productApi = {
  getByFleaMarket: (fleaMarketId: number) =>
    client.get<{ data: ProductResponse[] }>('/products', { params: { fleaMarketId } }),

  getById: (id: number) =>
    client.get<{ data: ProductResponse }>(`/products/${id}`),
}
