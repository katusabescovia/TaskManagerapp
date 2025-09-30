import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../auth/auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const token = authService.getToken();

  console.log('🔐 Interceptor - Token:', token ? 'Present' : 'Missing');
  console.log('🔐 Interceptor - Request URL:', req.url);

  if (token && req.url.includes('localhost:8080')) {
    console.log('🚀 Adding Authorization header to request');
    const cloned = req.clone({
      headers: req.headers.set('Authorization', `Bearer ${token}`)
    });
    return next(cloned);
  }

  console.log('⚠️ No token found or not localhost request');
  return next(req);
};