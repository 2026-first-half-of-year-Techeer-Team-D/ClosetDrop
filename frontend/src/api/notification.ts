import client from './client'
import type { NotificationResponse } from '../types/notification'

export const notificationApi = {
  subscribe: (memberId: number, openSaleId: number) =>
    client.post<{ data: NotificationResponse }>('/notifications/subscribe', { openSaleId }, {
      params: { memberId },
    }),

  getMyNotifications: (memberId: number) =>
    client.get<{ data: NotificationResponse[] }>('/notifications', { params: { memberId } }),
}
