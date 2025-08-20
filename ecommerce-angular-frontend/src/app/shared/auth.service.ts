import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private tokenKey = 'token';
  constructor(private http: HttpClient, private router: Router) {}

  login(email: string, password: string) {
    return this.http.post<{token:string}>(`${environment.api}/auth/login`, { email, password });
  }
  register(email: string, password: string, role?: string) {
    return this.http.post(`${environment.api}/auth/register`, { email, password, role });
  }
  setToken(token: string) { localStorage.setItem(this.tokenKey, token); }
  getToken(): string | null { return localStorage.getItem(this.tokenKey); }
  isLoggedIn(): boolean { return !!this.getToken(); }
  logout() { localStorage.removeItem(this.tokenKey); this.router.navigateByUrl('/login'); }
}
