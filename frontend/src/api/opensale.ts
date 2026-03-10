import client from './client'
import type { OpenSaleResponse, QueueStatusResponse } from '../types/opensale'

export const openSaleApi = {
  getActive: () =>
    client.get<{ data: OpenSaleResponse[] }>('/open-sales/active'),

  getQueueStatus: (openSaleId: number, memberId: number) =>
    client.get<{ data: QueueStatusResponse }>(`/open-sales/${openSaleId}/queue`, {
      params: { memberId },
    }),
}
