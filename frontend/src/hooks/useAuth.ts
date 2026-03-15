import { useState, useCallback } from 'react'
import { authApi } from '../api/auth'
import type { LoginRequest, SignupRequest } from '../types/member'

export function useAuth() {
  const [isLoading, setIsLoading] = useState(false)

  const login = useCallback(async (data: LoginRequest) => {
    setIsLoading(true)
    try {
      const response = await authApi.login(data)
      const { accessToken, refreshToken } = response.data.data
      localStorage.setItem('accessToken', accessToken)
      localStorage.setItem('refreshToken', refreshToken)
      return response.data.data
    } finally {
      setIsLoading(false)
    }
  }, [])

  const signup = useCallback(async (data: SignupRequest) => {
    setIsLoading(true)
    try {
      const response = await authApi.signup(data)
      return response.data.data
    } finally {
      setIsLoading(false)
    }
  }, [])

  const logout = useCallback(() => {
    localStorage.removeItem('accessToken')
    localStorage.removeItem('refreshToken')
    window.location.href = '/login'
  }, [])

  return { login, signup, logout, isLoading }
}
