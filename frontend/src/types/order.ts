export interface OrderCreateRequest {
  productId: number
  quantity: number
}

export interface OrderResponse {
  id: number
  memberId: number
  productId: number
  productName: string
  quantity: number
  totalPrice: number
  status: 'PENDING' | 'CONFIRMED' | 'CANCELLED' | 'FAILED' | 'REFUNDED'
  createdAt: string
}
