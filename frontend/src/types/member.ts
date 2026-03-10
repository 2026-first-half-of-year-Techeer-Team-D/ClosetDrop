export interface SignupRequest {
  email: string
  password: string
  nickname: string
}

export interface LoginRequest {
  email: string
  password: string
}

export interface MemberResponse {
  id: number
  email: string
  nickname: string
  role: 'USER' | 'INFLUENCER' | 'ADMIN'
}

export interface TokenResponse {
  accessToken: string
  refreshToken: string
}
