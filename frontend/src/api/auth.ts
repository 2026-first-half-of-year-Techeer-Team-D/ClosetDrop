import client from './client'
import type { SignupRequest, LoginRequest, TokenResponse, MemberResponse } from '../types/member'

export const authApi = {
  signup: (data: SignupRequest) =>
    client.post<{ data: MemberResponse }>('/auth/signup', data),

  login: (data: LoginRequest) =>
    client.post<{ data: TokenResponse }>('/auth/login', data),
}
