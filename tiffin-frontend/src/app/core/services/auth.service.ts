import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { API_BASE_URL } from './api.config';

export interface LoginRequest {
  email: string;
  password: string;
}

export interface LoginResponse {
  accessToken: string;
  tokenType: string;
  expiresIn: number;
}

export interface RegisterRequest {
  name: string;
  email: string;
  phone: string;
  password: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private readonly loginUrl = `${API_BASE_URL}/auth/login`;
  private readonly registerUrl = `${API_BASE_URL}/customers/register`;

  constructor(private http: HttpClient) {}

  login(request: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(this.loginUrl, request).pipe(
      tap(response => {
        localStorage.setItem('token', response.accessToken);
      })
    );
  }

  register(request: RegisterRequest): Observable<any> {
    return this.http.post<any>(this.registerUrl, request);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  logout(): void {
    localStorage.removeItem('token');
  }

  isLoggedIn(): boolean {
    const token = this.getToken();
    if (!token) {
      return false;
    }

    const payload = this.decodePayload(token);
    if (!payload) {
      this.logout();
      return false;
    }

    if (typeof payload.exp === 'number' && payload.exp * 1000 <= Date.now()) {
      this.logout();
      return false;
    }

    return true;
  }

  getRole(): string | null {
    const token = this.getToken();
    if (!token) {
      return null;
    }

    const payload = this.decodePayload(token);
    return payload?.role || null;
  }

  private decodePayload(token: string): any | null {
    try {
      const parts = token.split('.');
      if (parts.length !== 3) {
        return null;
      }

      return JSON.parse(
        atob(parts[1].replace(/-/g, '+').replace(/_/g, '/'))
      );
    } catch (error) {
      console.error('Unable to decode JWT:', error);
      return null;
    }
  }

  isAdmin(): boolean {
    return this.getRole() === 'ADMIN';
  }
}