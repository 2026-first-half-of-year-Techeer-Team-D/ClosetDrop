import client from './client'
import type { OrderCreateRequest, OrderResponse } from '../types/order'

export const orderApi = {
  create: (memberId: number, data: OrderCreateRequest) =>
    client.post<{ data: OrderResponse }>('/orders', data, { params: { memberId } }),

  getMyOrders: (memberId: number) =>
    client.get<{ data: OrderResponse[] }>('/orders', { params: { memberId } }),

  getById: (id: number) =>
    client.get<{ data: OrderResponse }>(`/orders/${id}`),
}
