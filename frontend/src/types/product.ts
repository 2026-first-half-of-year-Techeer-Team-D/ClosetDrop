export interface ProductResponse {
  id: number
  fleaMarketId: number
  name: string
  description: string
  price: number
  stockQuantity: number
  imageUrl: string
  status: 'ACTIVE' | 'SOLD_OUT' | 'HIDDEN' | 'DELETED'
}

export interface ProductCreateRequest {
  fleaMarketId: number
  name: string
  description: string
  price: number
  stockQuantity: number
  imageUrl?: string
}
