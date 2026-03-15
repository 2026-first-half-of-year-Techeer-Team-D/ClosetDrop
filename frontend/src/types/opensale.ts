export interface OpenSaleResponse {
  id: number
  productId: number
  productName: string
  totalStock: number
  status: 'SCHEDULED' | 'ACTIVE' | 'ENDED' | 'SOLD_OUT'
  openAt: string
  closeAt: string
}

export interface QueueStatusResponse {
  openSaleId: number
  position: number
  canPurchase: boolean
}
